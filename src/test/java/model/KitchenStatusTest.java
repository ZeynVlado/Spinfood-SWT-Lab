package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testet die Methode defineKitchenStatus der Klasse KitchenStatus.
 */
class KitchenStatusTest {
    /**
     * Testet, ob die Methode defineKitchenStatus den richtigen KitchenStatus zurückgibt.
     */
    @Test
    void defineKitchenStatus() {
        assertEquals(KitchenStatus.YES, KitchenStatus.defineKitchenStatus("yes"));
        assertEquals(KitchenStatus.NO, KitchenStatus.defineKitchenStatus("no"));
        assertEquals(KitchenStatus.MAYBE, KitchenStatus.defineKitchenStatus("maybe"));
        assertThrows(IllegalArgumentException.class, () -> KitchenStatus.defineKitchenStatus("invalid"));
    }
}
