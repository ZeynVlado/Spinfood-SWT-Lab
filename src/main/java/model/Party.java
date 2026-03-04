package model;
/**
 * Repräsentiert die Location der Party anhand der Längen- und Breitengrade.
 * @param partyLongitude Längengrad der Party
 * @param partyLatitude Breitengrad der Party
 */
public record Party(double partyLongitude, double partyLatitude) {
}
