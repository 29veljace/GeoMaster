package controller;

import javafx.scene.control.Button;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import model.FactsGameModel;
import model.GameMode;
import util.ScoreManager;
import util.SceneManager;
import util.SettingsManager;

public class FactsGameController {
    private final FactsGameModel model;
    private int lives;
    private int counter;

    public FactsGameController(FactsGameModel model) {
        this.model = model;
        lives = 4;
        counter = 0;
        initEvents();
    }

    private void initEvents() {
        for (Button btn : model.getButtons()) {
            btn.setOnAction(_ -> handle(btn));
        }
        model.getView().getSubmitBtn().setOnAction(_ -> submit());
        model.getView().getGridPane().addEventFilter(MouseEvent.MOUSE_CLICKED, event -> {
            if (event.getButton() == MouseButton.SECONDARY) {
                for (Button btn : model.getButtons()) {
                    model.getView().unmark(btn);
                    model.reset();
                }
            }
        });
    }

    private void handle(Button btn) {
        model.toggle(btn);
        if (model.isSelected(btn)) {
            model.getView().markSelected(btn);
        } else {
            model.getView().unmark(btn);
        }
        model.getView().getSubmitBtn().setDisable(!model.canSubmit());
    }

    private void submit() {
        if (!model.canSubmit()) {
            return;
        }
        FactsGameModel.SubmitResult result = model.submit();

        if (result.correct()) {
            for (Button b : model.getSelectedButtons()) {
                b.setVisible(false);
            }
            model.reset();
            model.getView().getSubmitBtn().setDisable(true);

            if (SettingsManager.getLanguage().equals("en")) {
                model.getView().getStatus().setText("Everything correct!");
            } else {
                model.getView().getStatus().setText("Alles richtig!");
            }

            counter++;
            if (counter == 4) {
                ScoreManager.recordFactsWin();
                SceneManager.switchView(GameMode.FACTS_GAME_STREAK);
            }
            return;
        }

        lives--;
        for (Button b : model.getSelectedButtons()) {
            model.getView().unmark(b);
        }
        model.reset();
        model.getView().getSubmitBtn().setDisable(true);
        model.getView().getStatus().setText(errorMessage(result.mistakes(), lives));

        if (lives == 0) {
            ScoreManager.recordFactsLoss();
            SceneManager.switchView(GameMode.FACTS_GAME_STREAK);
        }
    }

    private String errorMessage(int mistakes, int livesLeft) {
        if (SettingsManager.getLanguage().equals("en")) {
            return mistakes + (mistakes == 1 ? " mistake" : " mistakes") + " – you have "
                    + livesLeft + (livesLeft == 1 ? " life" : " lives") + " left";
        }
        return mistakes + (" Fehler") + " – du hast noch "
                + livesLeft + " Leben übrig";
    }

    public FactsGameModel getModel() {
        return model;
    }
}