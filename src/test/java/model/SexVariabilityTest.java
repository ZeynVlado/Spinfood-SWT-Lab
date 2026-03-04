package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testet die Methode defineSex der Klasse SexVariability.
 */
class SexVariabilityTest {
    /**
     * Testet, ob die Methode defineSex das Geschlecht korrekt zurückgibt.
     */
    @Test
    void defineSex() {
        assertEquals(SexVariability.MALE, SexVariability.defineSex("male"));
        assertEquals(SexVariability.FEMALE, SexVariability.defineSex("female"));
        assertEquals(SexVariability.OTHER, SexVariability.defineSex("other"));
        assertThrows(IllegalArgumentException.class, () -> SexVariability.defineSex("invalid"));
    }
}
