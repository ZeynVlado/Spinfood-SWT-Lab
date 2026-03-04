package model;

/**
 * Repräsentiert das Geschlecht eines Teilnehmers-Objekts.
 */
public enum SexVariability {

    /**
     * Männlich.
     */
    MALE("male"),

    /**
     * Weiblich.
     */
    FEMALE("female"),

    /**
     * Anderes Geschlecht.
     */
    OTHER("other");

    /**
     * Der Wert des Geschlechts.
     */
    private final String value;

    /**
     * Konstruktor für die SexVariability-Enumeration.
     *
     * @param value Der Wert des Geschlechts.
     */
    SexVariability(String value) {
        this.value = value;
    }

    /**
     * Gibt den Wert des Geschlechts zurück.
     *
     * @return Wert des Geschlechts.
     */
    public String getValue() {
        return value;
    }

    /**
     * Definiert das Geschlecht basierend auf dem übergebenen Wert.
     *
     * @param sex Der Wert des Geschlechts.
     * @return Das entsprechende SexVariability-Objekt.
     * @throws IllegalArgumentException wenn der angegebene Wert ungültig ist.
     */
    public static SexVariability defineSex(String sex) {
        return switch (sex.toLowerCase()) {
            case "male" -> SexVariability.MALE;
            case "female" -> SexVariability.FEMALE;
            case "other" -> SexVariability.OTHER;
            default -> throw new IllegalArgumentException("Ungültiger Geschlechtswert: " + sex);
        };
    }
}
