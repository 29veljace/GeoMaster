package view;

import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import util.SettingsManager;

public class FactsGameView {
    private final Button btn1;
    private final Button btn2;
    private final Button btn3;
    private final Button btn4;
    private final Button btn5;
    private final Button btn6;
    private final Button btn7;
    private final Button btn8;
    private final Button btn9;
    private final Button btn10;
    private final Button btn11;
    private final Button btn12;
    private final Button btn13;
    private final Button btn14;
    private final Button btn15;
    private final Button btn16;
    private final Button submitBtn;
    private final Label status;
    private final VBox vBox;
    private final HBox hBox;
    private final GridPane gridPane;

    public FactsGameView() {
        btn1 = new Button();
        btn2 = new Button();
        btn3 = new Button();
        btn4 = new Button();
        btn5 = new Button();
        btn6 = new Button();
        btn7 = new Button();
        btn8 = new Button();
        btn9 = new Button();
        btn10 = new Button();
        btn11 = new Button();
        btn12 = new Button();
        btn13 = new Button();
        btn14 = new Button();
        btn15 = new Button();
        btn16 = new Button();
        if (SettingsManager.getLanguage().equals("en")){
            status = new Label("Select the related facts");
        }
        else{
            status = new Label("Wähle die zusammengehörigen Fakten aus");
        }
        status.setId("factsGameStatus");
        submitBtn = new Button(SettingsManager.getLanguage().equals("en") ? "Submit" : "Einreichen");
        submitBtn.setId("factsGameSubmit");
        submitBtn.setDisable(true);
        gridPane = new GridPane();
        gridPane.add(btn1,0,0);
        gridPane.add(btn2,1,0);
        gridPane.add(btn3,2,0);
        gridPane.add(btn4,3,0);
        gridPane.add(btn5,0,1);
        gridPane.add(btn6,1,1);
        gridPane.add(btn7,2,1);
        gridPane.add(btn8,3,1);
        gridPane.add(btn9,0,2);
        gridPane.add(btn10,1,2);
        gridPane.add(btn11,2,2);
        gridPane.add(btn12,3,2);
        gridPane.add(btn13,0,3);
        gridPane.add(btn14,1,3);
        gridPane.add(btn15,2,3);
        gridPane.add(btn16,3,3);
        gridPane.setVgap(10);
        gridPane.setHgap(10);
        vBox = new VBox(status, gridPane, submitBtn);
        vBox.setSpacing(50);
        vBox.setAlignment(Pos.CENTER);
        hBox = new HBox(vBox);
        hBox.setAlignment(Pos.CENTER);
        hBox.getStyleClass().add("game-pane");
        hBox.setId("factsGamePane");

        Image globe = new Image(getClass().getResourceAsStream("/img/globe-wht.png"));


        Region texture = new Region();
        texture.setBackground(new Background(new BackgroundImage(
                globe,
                BackgroundRepeat.REPEAT,
                BackgroundRepeat.REPEAT,
                BackgroundPosition.DEFAULT,
                new BackgroundSize(120, 120, false, false, false, false) // Kachelgröße in px
        )));
        texture.setOpacity(0.08);
        texture.setMouseTransparent(true);
        texture.setManaged(false);

        hBox.widthProperty().addListener((o, a, w) ->
                texture.resize(w.doubleValue(), hBox.getHeight()));
        hBox.heightProperty().addListener((o, a, h) ->
                texture.resize(hBox.getWidth(), h.doubleValue()));
        hBox.getChildren().addFirst(texture);
    }

    public void mark(Button btn) {
        btn.getStyleClass().remove("facts-selected");
        btn.getStyleClass().add("facts-marked");
    }

    public void resetButtons() {
        unmark(btn1);
        unmark(btn2);
        unmark(btn3);
        unmark(btn4);
        unmark(btn5);
        unmark(btn6);
        unmark(btn7);
        unmark(btn8);
        unmark(btn9);
        unmark(btn10);
        unmark(btn11);
        unmark(btn12);
        unmark(btn13);
        unmark(btn14);
        unmark(btn15);
        unmark(btn16);
    }

    public Button getBtn1() {
        return btn1;
    }

    public Button getBtn2() {
        return btn2;
    }

    public Button getBtn3() {
        return btn3;
    }

    public Button getBtn4() {
        return btn4;
    }

    public Button getBtn5() {
        return btn5;
    }

    public Button getBtn6() {
        return btn6;
    }

    public Button getBtn7() {
        return btn7;
    }

    public Button getBtn8() {
        return btn8;
    }

    public Button getBtn9() {
        return btn9;
    }

    public Button getBtn10() {
        return btn10;
    }

    public Button getBtn11() {
        return btn11;
    }

    public Button getBtn12() {
        return btn12;
    }

    public Button getBtn13() {
        return btn13;
    }

    public Button getBtn14() {
        return btn14;
    }

    public Button getBtn15() {
        return btn15;
    }

    public Button getBtn16() {
        return btn16;
    }

    public Label getStatus() {
        return status;
    }

    public VBox getvBox() {
        return vBox;
    }

    public HBox gethBox() {
        return hBox;
    }

    public GridPane getGridPane() {
        return gridPane;
    }

    public void markSelected(Button btn) {
        btn.getStyleClass().remove("facts-marked");
        btn.getStyleClass().add("facts-selected");
    }

    public void unmark(Button btn) {
        btn.getStyleClass().removeAll("facts-marked", "facts-selected");
    }

    public Button getSubmitBtn() {
        return submitBtn;
    }
}
