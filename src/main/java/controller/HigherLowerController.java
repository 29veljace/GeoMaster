package controller;

import model.Country;
import model.GameMode;
import model.GameModel;
import model.HigherLowerCategory;
import util.GameSession;
import util.LanguageManager;
import util.ScoreManager;
import util.SceneManager;
import view.HigherLowerView;

import java.util.Random;

public class HigherLowerController {
    private final GameModel gameModel;
    private final HigherLowerView higherLowerView;
    private int score;
    private final Random random = new Random();

    public HigherLowerController(HigherLowerView view, GameModel model){
        gameModel = model;
        higherLowerView = view;
        buildQuestion();
    }
    public void buildQuestion() {
        Country c1 = gameModel.getCountry();
        Country c2 = gameModel.getCountry();

        while (c1.getId() == c2.getId()) {
            c2 = gameModel.getCountry();
        }

        HigherLowerCategory category =
                HigherLowerCategory.values()[random.nextInt(
                        HigherLowerCategory.values().length
                )];

        higherLowerView.getLabel().setText(category.getQuestion());

        higherLowerView.getImageView1().setImage(c1.getFlag());
        higherLowerView.getImageView2().setImage(c2.getFlag());

        higherLowerView.getButton1().setText(getCountryName(c1));
        higherLowerView.getButton2().setText(getCountryName(c2));

        long value1 = category.getValue(c1);
        long value2 = category.getValue(c2);

        higherLowerView.getButton1().setOnAction(
                _ -> checkAnswer(value1, value2)
        );

        higherLowerView.getButton2().setOnAction(
                _ -> checkAnswer(value2, value1)
        );
    }
    public void correctAnswer(){
        score++;
        higherLowerView.getScoreNumber().setText(Integer.toString(score));
        buildQuestion();
    }

    public void wrongAnswer(){
        GameSession.setCurrentGame(GameMode.HIGHER_LOWER, score);
        saveHighScore();
        SceneManager.switchView(GameMode.GAME_OVER);
    }

    private void saveHighScore() {
        ScoreManager.saveHLHighScore(score);
        score = 0;
    }

    private String getCountryName(Country country) {
        return LanguageManager.getLanguage().equals("en")
                ? country.getName_EN()
                : country.getName_DE();
    }

    private void checkAnswer(long selectedValue, long otherValue) {
        if (selectedValue >= otherValue) {
            correctAnswer();
        } else {
            wrongAnswer();
        }
    }
}
