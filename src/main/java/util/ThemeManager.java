package util;

import javafx.scene.Scene;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class ThemeManager {

    public static final String DEFAULT_THEME_NAME = "Default";

    private static final Path THEMES_DIRECTORY =
            Paths.get(System.getProperty("user.home"), ".geomaster", "themes");
    private static final String THEME_EXTENSION = ".css";

    private static final List<Scene> registeredScenes = new ArrayList<>();
    private static String currentThemeName = DEFAULT_THEME_NAME;
    private static String currentThemeUrl = null;

    private ThemeManager() {
    }

    public static Path getThemesDirectory() {
        ensureThemesDirectory();
        return THEMES_DIRECTORY;
    }

    public static List<String> getAvailableThemes() {
        List<String> themeNames = new ArrayList<>();
        if (!ensureThemesDirectory()) {
            return themeNames;
        }
        try (Stream<Path> files = Files.list(THEMES_DIRECTORY)) {
            files.filter(Files::isRegularFile)
                    .map(path -> path.getFileName().toString())
                    .filter(fileName -> fileName.toLowerCase().endsWith(THEME_EXTENSION))
                    .map(fileName -> fileName.substring(0, fileName.length() - THEME_EXTENSION.length()))
                    .map(ThemeManager::formatThemeName)
                    .filter(themeName -> !themeName.equalsIgnoreCase(DEFAULT_THEME_NAME))
                    .forEach(themeNames::add);
        } catch (IOException exception) {
            ErrorDialog.show("Could not read themes directory", exception);
        }
        Collections.sort(themeNames, String.CASE_INSENSITIVE_ORDER);
        return themeNames;
    }

    public static String getCurrentThemeName() {
        return currentThemeName;
    }

    public static void registerScene(Scene scene) {
        if (scene == null || registeredScenes.contains(scene)) {
            return;
        }
        registeredScenes.add(scene);
        if (currentThemeUrl != null) {
            scene.getStylesheets().add(currentThemeUrl);
        }
    }

    public static void unregisterScene(Scene scene) {
        registeredScenes.remove(scene);
    }

    public static boolean applyTheme(String themeName) {
        if (themeName == null) {
            ErrorDialog.show("Could not apply theme", new IllegalArgumentException("Theme name must not be null"));
            return false;
        }

        String formattedName = formatThemeName(themeName);

        if (DEFAULT_THEME_NAME.equals(formattedName)) {
            removeCurrentThemeFromScenes();
            currentThemeName = DEFAULT_THEME_NAME;
            currentThemeUrl = null;
            SettingsManager.setSelectedTheme(DEFAULT_THEME_NAME);
            return true;
        }

        Optional<Path> themeFile = findThemeFile(formattedName);
        if (themeFile.isEmpty()) {
            ErrorDialog.show("Could not apply theme: " + formattedName,
                    new IOException("Theme file not found in " + THEMES_DIRECTORY));
            return false;
        }

        String newThemeUrl = themeFile.get().toUri().toString();

        removeCurrentThemeFromScenes();
        currentThemeName = formattedName;
        currentThemeUrl = newThemeUrl;

        for (Scene scene : registeredScenes) {
            if (!scene.getStylesheets().contains(newThemeUrl)) {
                scene.getStylesheets().add(newThemeUrl);
            }
        }

        SettingsManager.setSelectedTheme(formattedName);
        return true;
    }

    private static String formatThemeName(String rawName) {
        if (rawName == null || rawName.isEmpty()) {
            return rawName;
        }
        return Character.toUpperCase(rawName.charAt(0)) + rawName.substring(1);
    }

    private static Optional<Path> findThemeFile(String formattedThemeName) {
        if (!ensureThemesDirectory()) {
            return Optional.empty();
        }
        try (Stream<Path> files = Files.list(THEMES_DIRECTORY)) {
            return files.filter(Files::isRegularFile)
                    .filter(path -> {
                        String fileName = path.getFileName().toString();
                        if (!fileName.toLowerCase().endsWith(THEME_EXTENSION)) {
                            return false;
                        }
                        String baseName = fileName.substring(0, fileName.length() - THEME_EXTENSION.length());
                        return formatThemeName(baseName).equals(formattedThemeName);
                    })
                    .findFirst();
        } catch (IOException exception) {
            ErrorDialog.show("Could not read themes directory", exception);
            return Optional.empty();
        }
    }

    private static boolean ensureThemesDirectory() {
        if (Files.isDirectory(THEMES_DIRECTORY)) {
            return true;
        }
        try {
            Files.createDirectories(THEMES_DIRECTORY);
            return true;
        } catch (IOException exception) {
            ErrorDialog.show("Could not create themes directory", exception);
            return false;
        }
    }

    private static void removeCurrentThemeFromScenes() {
        if (currentThemeUrl == null) {
            return;
        }
        for (Scene scene : registeredScenes) {
            scene.getStylesheets().remove(currentThemeUrl);
        }
    }
    public static void loadSavedTheme() {
        String savedThemeName = formatThemeName(SettingsManager.getSelectedTheme());

        boolean isMissingThemeFile = !DEFAULT_THEME_NAME.equals(savedThemeName)
                && findThemeFile(savedThemeName).isEmpty();

        if (isMissingThemeFile) {
            SettingsManager.setSelectedTheme(DEFAULT_THEME_NAME);
            return;
        }

        applyTheme(savedThemeName);
    }
}