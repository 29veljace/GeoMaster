package app;

import controller.*;
import javafx.scene.image.Image;
import model.GameMode;
import view.*;
import util.*;
import javafx.application.Application;
import javafx.stage.Stage;

import java.util.Objects;

public class GeoTriviaApp extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        SceneManager.init(stage);
        MainMenuView mainMenuView = new MainMenuView();
        new MainMenuController(mainMenuView);
        SceneManager.getScene().getStylesheets().add(
                Objects.requireNonNull(getClass().getResource("/css/style.css")).toExternalForm()
        );
        ThemeManager.loadSavedTheme();
        SceneManager.switchView(GameMode.MAIN_MENU);
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.setTitle("GeoMaster");
        stage.getIcons().add(
                new Image(getClass().getResourceAsStream("/img/icon.png"))
        );
        ErrorDialog.install();
        stage.show();
    }
}