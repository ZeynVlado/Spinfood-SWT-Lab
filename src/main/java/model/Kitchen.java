package model;
/**
 * Repräsentiert eine Küche mit Stockwerken und Koordinaten.
 * @param story Anzahl der Stockwerke der Küche (double).
 * @param longitude Längengradkoordinate der Küche (double).
 * @param latitude Breitengradkoordinate der Küche (double).
 */
public record Kitchen(double story, double longitude, double latitude) {
}
