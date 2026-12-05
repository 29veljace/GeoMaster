package util;

import java.io.*;
import java.nio.file.*;
import java.util.Properties;

public class SettingsManager {

    private static final Path CONFIG_DIR = Paths.get(System.getProperty("user.home"), ".geomaster");

    private static final Path SETTINGS_FILE = CONFIG_DIR.resolve("settings.properties");

    private static final Path THEMES_DIR = CONFIG_DIR.resolve("themes");

    private static final String LANGUAGE_KEY = "language";

    private static final String THEME_KEY = "selectedTheme";

    private static final String DEFAULT_LANGUAGE = "en";

    private static final String DEFAULT_THEME = "default";

    public static String getLanguage() {
        Properties props = load();
        return props.getProperty(LANGUAGE_KEY, DEFAULT_LANGUAGE);
    }

    public static void setLanguage(String langCode) {
        Properties props = load();
        props.setProperty(LANGUAGE_KEY, langCode);
        save(props);
    }

    public static String getSelectedTheme() {
        Properties props = load();
        return props.getProperty(THEME_KEY, DEFAULT_THEME);
    }

    public static void setSelectedTheme(String themeName) {
        Properties props = load();
        props.setProperty(THEME_KEY, themeName);
        save(props);
    }

    public static Path getThemesDir() {
        return THEMES_DIR;
    }

    public static Path getSelectedThemePath() {
        String themeName = getSelectedTheme();
        if (DEFAULT_THEME.equals(themeName)) {
            return null;
        }
        Path themePath = THEMES_DIR.resolve(themeName + ".css");
        return Files.exists(themePath) ? themePath : null;
    }

    private static void ensureSettingsFileExists() {
        if (Files.exists(SETTINGS_FILE)) {
            return;
        }

        try {
            Files.createDirectories(CONFIG_DIR);

            try (InputStream in =
                         SettingsManager.class.getResourceAsStream(
                                 "/settings.properties")) {

                if (in == null) {
                    throw new FileNotFoundException(
                            "settings.properties not found in classpath."
                    );
                }
                Files.copy(in, SETTINGS_FILE);
            }

        } catch (IOException e) {
            ErrorDialog.show("IOException in SettingsManager.ensureSettingsFileExists()", e);
            throw new RuntimeException(
                    "Error creating settings", e
            );
        }
    }

    private static Properties load() {
        ensureSettingsFileExists();

        Properties props = new Properties();

        try (InputStream in = Files.newInputStream(SETTINGS_FILE)) {
            props.load(in);
        }
        catch (IOException e) {
            ErrorDialog.show("Error loading settings", e);
            throw new RuntimeException(
                    "Error loading settings", e
            );
        }

        return props;
    }

    private static void save(Properties props) {
        try {
            Files.createDirectories(CONFIG_DIR);

            try (OutputStream out = Files.newOutputStream(SETTINGS_FILE)) {
                props.store(out, null);
            }
        } catch (IOException e) {
            ErrorDialog.show("Error saving settings", e);
            throw new RuntimeException(
                    "Error saving settings", e
            );
        }
    }
}