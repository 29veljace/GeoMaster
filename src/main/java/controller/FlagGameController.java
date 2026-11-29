
package controller;

import model.Country;
import model.GameMode;
import model.GameModel;
import util.*;
import view.FlagGameView;

import javafx.scene.control.Button;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FlagGameController {
    private final FlagGameView flagGameView;
    private final GameModel gameModel;

    private int score;

    public FlagGameController(FlagGameView view, GameModel model) {
        this.flagGameView = view;
        this.gameModel = model;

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

        flagGameView.getImageView().setImage(correctCountry.getFlag());

        Button[] buttons = {
                flagGameView.getButton1(),
                flagGameView.getButton2(),
                flagGameView.getButton3(),
                flagGameView.getButton4()
        };

        for (Button button : buttons) {
            button.setOnAction(_ -> {});
        }

        for (int i = 0; i < buttons.length; i++) {
            Country country = answers.get(i);

            String name = LanguageManager.getLanguage().equals("en")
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

    private String getCountryName(Country country) {
        return LanguageManager.getLanguage().equals("en")
                ? country.getName_EN()
                : country.getName_DE();
    }

    public void correctAnswer() {
        score++;
        flagGameView.getScoreNumber().setText(String.valueOf(score));

        buildQuestion();
    }

    public void wrongAnswer() {
        GameSession.setCurrentGame(GameMode.FLAG_GAME, score);

        saveHighScore();

        SceneManager.switchView(GameMode.GAME_OVER);
    }

    private void saveHighScore() {
        ScoreManager.saveFlagHighScore(score);
    }
}
