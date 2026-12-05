package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import util.ThemeManager;

import java.util.ArrayList;
import java.util.List;

public class ThemeSelectionView extends VBox {

    private final ComboBox<String> themeComboBox = new ComboBox<>();
    private boolean refreshing = false;

    public ThemeSelectionView(Runnable onBack) {
        Label titleLabel = new Label("Theme");
        titleLabel.getStyleClass().add("theme-title-label");

        Label hintLabel = new Label("Place .css files in:\n" + ThemeManager.getThemesDirectory());
        hintLabel.setWrapText(true);
        hintLabel.getStyleClass().add("theme-hint-label");

        themeComboBox.setPrefWidth(260);
        themeComboBox.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (refreshing || newValue == null) {
                return;
            }
            if (!ThemeManager.applyTheme(newValue)) {
                refreshThemes();
            }
        });

        Button refreshButton = new Button("Refresh");
        refreshButton.setOnAction(event -> refreshThemes());

        Button backButton = new Button("Back");
        backButton.setOnAction(event -> onBack.run());

        HBox buttonBox = new HBox(10, refreshButton, backButton);
        buttonBox.setAlignment(Pos.CENTER);

        setSpacing(15);
        setPadding(new Insets(30));
        setAlignment(Pos.CENTER);
        getChildren().addAll(titleLabel, themeComboBox, buttonBox, hintLabel);

        refreshThemes();
        getStyleClass().add("theme-selection-view");
    }

    private void refreshThemes() {
        refreshing = true;
        List<String> themeNames = new ArrayList<>();
        themeNames.add(ThemeManager.DEFAULT_THEME_NAME);
        themeNames.addAll(ThemeManager.getAvailableThemes());

        String currentThemeName = ThemeManager.getCurrentThemeName();
        themeComboBox.getItems().setAll(themeNames);
        if (themeNames.contains(currentThemeName)) {
            themeComboBox.setValue(currentThemeName);
        } else {
            themeComboBox.setValue(ThemeManager.DEFAULT_THEME_NAME);
            ThemeManager.applyTheme(ThemeManager.DEFAULT_THEME_NAME);
        }
        refreshing = false;
    }
}