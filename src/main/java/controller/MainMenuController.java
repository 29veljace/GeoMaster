package controller;

import javafx.application.Platform;
import javafx.geometry.Side;

import util.DatabaseManager;
import view.MainMenuView;
import model.GameMode;
import util.SceneManager;
import util.SettingsManager;



public class MainMenuController {
    private final MainMenuView mainMenuView;

    public MainMenuController(MainMenuView menuView) {
        mainMenuView = menuView;
        initEvents();
    }
    private void initEvents(){
        mainMenuView.getExit().setOnMouseClicked(_ -> {
            DatabaseManager.close();
            Platform.exit();
            System.exit(0);
        });
        mainMenuView.getStatsIcon().setOnMouseClicked(_ -> SceneManager.switchView(GameMode.STAT_BOARD));
        mainMenuView.getFlagGuessing().setOnAction(_ -> SceneManager.switchView(GameMode.FLAG_GAME));
        mainMenuView.getOutlineGuessing().setOnAction(_ -> SceneManager.switchView(GameMode.OUTLINE_GAME));
        mainMenuView.getFactsGame().setOnAction(_ -> SceneManager.switchView(GameMode.FACTS_GAME));
        mainMenuView.getCapitalGame().setOnAction(_ -> SceneManager.switchView(GameMode.CAPITAL_GAME));
        mainMenuView.getHigherLower().setOnAction(_ -> SceneManager.switchView(GameMode.HIGHER_LOWER));
        mainMenuView.getLanguageIcon().setOnMouseClicked(_ ->
                mainMenuView.getLanguageMenu().show(mainMenuView.getLanguageIcon(), Side.BOTTOM, 0, 0));
        mainMenuView.getEnglishItem().setOnAction(_ -> changeLanguage("en"));
        mainMenuView.getGermanItem().setOnAction(_ -> changeLanguage("de"));
        mainMenuView.getSettingsIcon().setOnMouseClicked(_ -> SceneManager.switchView(GameMode.SETTINGS));
    }

    private void changeLanguage(String langCode) {
        SettingsManager.setLanguage(langCode);
        mainMenuView.reload();
    }
}