package model;

/**
 * Eine Aufzählung der verschiedenen Kriterien für die Paarbildung, die Gruppenbildung
 * und die Bestimmung von Nachfolgern.
 * Jedes Kriterium repräsentiert eine spezifische Strategie oder Bedingung.
 */
public enum Criteria {

    /**
     * Minimiert den Altersunterschied zwischen den Individuen.
     */
    MINIMIZE_AGE_DIFFERENCE,

    /**
     * Minimiert die Geschlechterdiversität unter den Individuen.
     */
    MINIMIZE_SEX_DIVERSITY,

    /**
     * Minimiert die Abweichung von den angegebenen Präferenzen der Individuen.
     */
    MINIMIZE_PREFERENCE_DEVIATION,

    /**
     * Erstellt zufällige Paare aus den restlichen nichtgepaarten Individuen (Nachfolger).
     */
    ZERO_SUCCESSORS,

    /**
     * Gibt die restlichen Individuen zurück (Nachfolger).
     */
    REST_SUCCESSORS
}
