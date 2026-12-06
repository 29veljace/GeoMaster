package model;

import javafx.scene.image.Image;
import util.DatabaseManager;
import util.ErrorDialog;

import java.io.InputStream;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class GameModel {
    private final Random random = new Random();
    private final List<Country> countries = new ArrayList<>();
    private final List<Integer> deck = new ArrayList<>();

    public GameModel() {
        loadAllCountries();
    }

    private void loadAllCountries() {
        String sql = "SELECT * FROM country ORDER BY id";
        try (PreparedStatement ps = DatabaseManager.getConnection().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String flagPath = requireResource(rs.getString("path1"), id);
                String outlinePath = requireResource(rs.getString("path2"), id);
                countries.add(new Country(
                        id,
                        rs.getString("name_EN"),
                        rs.getString("name_DE"),
                        rs.getString("code"),
                        rs.getString("capital_EN"),
                        rs.getString("capital_DE"),
                        rs.getLong("population"),
                        rs.getLong("area"),
                        rs.getInt("avgHeight"),
                        rs.getLong("gdp"),
                        rs.getInt("avgTemperature"),
                        rs.getInt("gdpc"),
                        rs.getInt("passportStrength"),
                        flagPath,
                        outlinePath,
                        rs.getInt("populationDensity"),
                        rs.getDouble("medianAge")
                ));
            }
        } catch (SQLException e) {
            ErrorDialog.show("Failed to load country data from database", e);
            throw new RuntimeException(e);
        }
    }

    private String requireResource(String path, int id) {
        if (path == null || getClass().getResource("/" + path) == null) {
            throw new IllegalStateException("Image missing: id=" + id + ", path=" + path);
        }
        return path;
    }

    public Country getCountry(int countryId) {
        return countries.get(countryId);
    }

    public Country getCountry() {
        return countries.get(random.nextInt(countries.size()));
    }

    private int nextQuestionId() {
        if (deck.isEmpty()) {
            for (int i = 0; i < countries.size(); i++) {
                deck.add(i);
            }
            Collections.shuffle(deck, random);
        }
        return deck.removeLast();
    }

    public Country getNextQuestionCountry() {
        return getCountry(nextQuestionId());
    }

    public List<Country> getAnswerOptions(Country correctCountry, int optionCount) {
        List<Country> pool = new ArrayList<>(countries);
        pool.removeIf(country -> country.getId() == correctCountry.getId());
        Collections.shuffle(pool, random);

        List<Country> options = new ArrayList<>(pool.subList(0, optionCount - 1));
        options.add(correctCountry);
        Collections.shuffle(options, random);
        return options;
    }
}