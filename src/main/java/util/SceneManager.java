package util;

import controller.*;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import model.*;
import view.*;

public class SceneManager {
    private static Stage stage;
    private static StackPane root;
    private static Scene scene;

    public static void init(Stage primaryStage) {
        stage = primaryStage;
        root = new StackPane();
        scene = new Scene(root);
        ThemeManager.registerScene(scene);
        stage.setScene(scene);
    }

    public static void switchView(GameMode mode) {
        switch (mode) {
            case MAIN_MENU -> {
                MainMenuView view = new MainMenuView();
                new MainMenuController(view);
                root.getChildren().setAll(view.getBorderPane());
            }
            case FLAG_GAME -> {
                FlagGameView view = new FlagGameView();
                new FlagGameController(view, new GameModel());
                root.getChildren().setAll(view.getBorderPane());
            }
            case FACTS_GAME -> {
                FactsGameModel model = new FactsGameModel();
                FactsGameController factsGameController = new FactsGameController(model);
                root.getChildren().setAll(factsGameController.getModel().getView().gethBox());
            }
            case HIGHER_LOWER -> {
                HigherLowerView view = new HigherLowerView();
                new HigherLowerController(view, new GameModel());
                root.getChildren().setAll(view.getBorderPane());
            }
            case OUTLINE_GAME -> {
                OutlineGameView view = new OutlineGameView();
                new OutlineGameController(view, new GameModel());
                root.getChildren().setAll(view.getBorderPane());
            }
            case CAPITAL_GAME -> {
                CapitalGameView view = new CapitalGameView();
                new CapitalGameController(view,new GameModel());
                root.getChildren().setAll(view.getBorderPane());
            }
            case GAME_OVER -> {
                GameOverView view = new GameOverView(stage);
                new GameOverController(view);
                root.getChildren().setAll(view.getBorderPane());
            }
            case FACTS_GAME_STREAK -> {
                FactsGameStreakView view = new FactsGameStreakView();
                new FactsGameStreakController(view);
                root.getChildren().setAll(view.gethBox());
            }
            case STAT_BOARD -> {
                StatsBoardView view = new StatsBoardView();
                new StatBoardController(view);
                root.getChildren().setAll(view.getRoot());
            }
            case SETTINGS -> {
                root.getChildren().setAll(new ThemeSelectionView(() -> switchView(GameMode.MAIN_MENU)));
            }
        }
    }

    public static Scene getScene() {
        return scene;
    }
}