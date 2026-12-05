package view;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import util.ScoreManager;
import util.SettingsManager;

public class FactsGameStreakView {
    private final Label label;
    private final Button button;
    private final HBox hBox;

    public FactsGameStreakView() {
        int wins = ScoreManager.getFactsWinCount();
        int currentStreak = ScoreManager.getFactsCurrentStreak();
        int longestStreak = ScoreManager.getFactsLongestStreak();

        if (SettingsManager.getLanguage().equals("en")) {
            label = new Label("You won this mode "
                    + wins
                    + " times!" +
                    "\nCurrent streak: "
                    + currentStreak
                    + "\nLongest Streak: " + longestStreak);
            button = new Button("Back to Main Menu");
        } else {
            label = new Label("Du hast diesen Modus "
                    + wins
                    + " Mal gewonnen!" +
                    "\nAktuelle Serie: "
                    + currentStreak
                    + "\nLängste Serie: "
                    + longestStreak);
            button = new Button("Zurück zum Hauptmenü");
        }
        label.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);
        label.setId("score");
        label.setTextFill(Color.WHITESMOKE);


        button.setId("gameOverButton");
        VBox vBox = new VBox(label, button);
        vBox.setSpacing(25);
        vBox.setAlignment(Pos.CENTER);
        hBox = new HBox(vBox);
        hBox.setAlignment(Pos.CENTER);
        hBox.getStyleClass().add("facts-game-streak-pane");
    }

    public HBox gethBox() {
        return hBox;
    }

    public Button getButton() {
        return button;
    }
}
