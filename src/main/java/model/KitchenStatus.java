package model;

/**
 * Repräsentiert die möglichen Statuswerte einer Küche.
 */
public enum KitchenStatus {

    /**
     * Ja: Küche vorhanden.
     */
    YES("yes"),

    /**
     * Nein: keine Küche vorhanden.
     */
    NO("no"),

    /**
     * Vielleicht: Küche vorhanden, soll aber nur genutzt werden, wenn es absolut gar nicht anders geht (Notfall-Küche).
     */
    MAYBE("maybe");

    /**
     * Der Wert des Küchenstatus.
     */
    private final String value;

    /**
     * Erstellt einen neuen Küchenstatus mit dem angegebenen Wert.
     *
     * @param value Der Wert des Küchenstatus.
     */
    KitchenStatus(String value) {
        this.value = value;
    }

    /**
     * Gibt den Wert des Küchenstatus zurück.
     *
     * @return Der Wert des Küchenstatus.
     */
    public String getValue() {
        return value;
    }

    /**
     * Definiert den Küchenstatus basierend auf dem angegebenen Wert.
     *
     * @param kitchenStatus Der Wert des Küchenstatus als String.
     * @return Der entsprechende Küchenstatus.
     * @throws IllegalArgumentException Wird geworfen, wenn der angegebene Küchenstatus ungültig ist.
     */
    public static KitchenStatus defineKitchenStatus(String kitchenStatus) {
        return switch (kitchenStatus.toLowerCase()) {
            case "yes" -> KitchenStatus.YES;
            case "no" -> KitchenStatus.NO;
            case "maybe" -> KitchenStatus.MAYBE;
            default -> throw new IllegalArgumentException("Ungültiger Küchenstatus: " + kitchenStatus);
        };
    }
}
