package model;

import util.LanguageManager;

public enum HigherLowerCategory {

    POPULATION(
            "Which country has a larger population?",
            "Welches Land hat die größere Bevölkerung?"
    ),

    AREA(
            "Which country is larger?",
            "Welches Land ist größer?"
    ),

    AVG_HEIGHT(
            "Which country has taller people?",
            "In welchem Land sind die Menschen größer?"
    ),

    GDP(
            "Which country has a larger GDP?",
            "Welches Land hat das größere BIP?"
    ),

    AVG_TEMPERATURE(
            "Which country has the higher average temperature?",
            "Welches Land hat die höhere Durchschnittstemperatur?"
    ),

    GDPC(
            "Which country has a larger GDP per capita?",
            "Welches Land hat das größere BIP pro Kopf?"
    ),

    PASSPORT_STRENGTH(
            "Which country has the stronger passport?",
            "Welches Land hat den stärkeren Reisepass?"
    ),

    MEDIAN_AGE(
            "Which country has a higher median age?",
            "Welches Land hat das höhere Medianalter?"
    );

    private final String questionEN;
    private final String questionDE;

    HigherLowerCategory(String questionEN, String questionDE) {
        this.questionEN = questionEN;
        this.questionDE = questionDE;
    }

    public String getQuestion() {
        return  LanguageManager.getLanguage().equals("en")
                ? questionEN
                : questionDE;
    }

    public long getValue(Country country) {
        return (long) switch (this) {
            case POPULATION -> country.getPopulation();
            case AREA -> country.getArea();
            case AVG_HEIGHT -> country.getAvgHeight();
            case GDP -> country.getGdp();
            case AVG_TEMPERATURE -> country.getAvgTemperature();
            case GDPC -> country.getGdpc();
            case PASSPORT_STRENGTH -> country.getPassportStrength();
            case MEDIAN_AGE -> Math.round(country.getMedianAge() * 100);
        };
    }
}