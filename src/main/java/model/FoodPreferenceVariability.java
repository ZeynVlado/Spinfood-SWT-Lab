package model;

/**
 * Eine Aufzählung der verschiedenen Essenspräferenzen.
 */
public enum FoodPreferenceVariability {

    /**
     * Keine spezielle Essenspräferenz.
     */
    NONE(0),
    /**
     * Fleischhaltige Essenspräferenz.
     */
    MEAT(0),
    /**
     * Vegetarische Essenspräferenz.
     */
    VEGGIE(1),
    /**
     * Vegane Essenspräferenz.
     */
    VEGAN(2);

    /**
     * Der numerische Wert der Essenspräferenz.
     */
    private final int value;

    /**
     * Dieser Konstruktor initialisiert eine neue Instanz von FoodPreferenceVariability mit dem angegebenen numerischen Wert.
     *
     * @param value Der numerische Wert der Essenspräferenz.
     */
    FoodPreferenceVariability(int value) {
        this.value = value;
    }

    /**
     * Gibt den numerischen Wert der Essenspräferenz zurück.
     *
     * @return Der numerische Wert der Essenspräferenz.
     */
    public int getValue() {
        return value;
    }

    /**
     * Bestimmt die Essenspräferenz anhand des angegebenen Strings.
     * Diese Methode akzeptiert einen String, der die Essenspräferenz darstellt,
     * und gibt das entsprechende Enum-Element zurück.
     *
     * @param foodPreference Der String, der die Essenspräferenz darstellt.
     * @return Das entsprechende Enum-Element für die Essenspräferenz.
     */
    public static FoodPreferenceVariability definePreferenceParticipant(String foodPreference) {
        return switch (foodPreference) {
            case "meat" -> FoodPreferenceVariability.MEAT;
            case "veggie" -> FoodPreferenceVariability.VEGGIE;
            case "vegan" -> FoodPreferenceVariability.VEGAN;
            default -> FoodPreferenceVariability.NONE;
        };
    }
}
