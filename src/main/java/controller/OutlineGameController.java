package controller;

import javafx.scene.control.Button;
import model.*;
import util.GameSession;
import util.ScoreManager;
import util.SettingsManager;
import util.SceneManager;
import view.OutlineGameView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OutlineGameController {
    private final OutlineGameView outlineGameView;
    private final GameModel gameModel;
    private int score;

    public OutlineGameController(OutlineGameView view, GameModel model) {
        outlineGameView = view;
        gameModel = model;
        buildQuestion();
    }

    public void buildQuestion() {
        Country correctCountry = gameModel.getNextQuestionCountry();

        List<Country> answers = new ArrayList<>();
        answers.add(correctCountry);

        while (answers.size() < 4) {
            Country country = gameModel.getCountry();

            if (!answers.contains(country)) {
                answers.add(country);
            }
        }

        Collections.shuffle(answers);

        outlineGameView.getImageView().setImage(correctCountry.getOutline());

        Button[] buttons = {
                outlineGameView.getButton1(),
                outlineGameView.getButton2(),
                outlineGameView.getButton3(),
                outlineGameView.getButton4()
        };

        for (Button button : buttons) {
            button.setOnAction(_ -> {});
        }

        for (int i = 0; i < buttons.length; i++) {
            Country country = answers.get(i);

            String name = SettingsManager.getLanguage().equals("en")
                    ? country.getName_EN()
                    : country.getName_DE();

            buttons[i].setText(name);

            if (country.getId() == correctCountry.getId()) {
                buttons[i].setOnAction(_ -> correctAnswer());
            } else {
                buttons[i].setOnAction(_ -> wrongAnswer());
            }
        }
    }

    public void correctAnswer() {
        score++;
        outlineGameView.getScoreNumber().setText(Integer.toString(score));
        buildQuestion();
    }

    public void wrongAnswer() {
        GameSession.setCurrentGame(GameMode.OUTLINE_GAME, score);
        saveHighScore();
        SceneManager.switchView(GameMode.GAME_OVER);
    }

    private void saveHighScore() {
        ScoreManager.saveOutlineHighScore(score);
        score = 0;
    }
}
