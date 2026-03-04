package controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testklasse für die Klasse HistoryManager.
 */
public class HistoryManagerTest {

    /**
     * Instanz der Klasse HistoryManager.
     */
    private HistoryManager<String> historyManager;

    /**
     * Initialisiert die Instanz der Klasse HistoryManager für jeden Testfall.
     */
    @BeforeEach
    public void setUp() {
        historyManager = new HistoryManager<>();
    }

    /**
     * Testet das Speichern und Abrufen alter Versionen.
     * Stellt sicher, dass die alten Versionen korrekt gespeichert und abgerufen werden.
     */
    @Test
    public void testSaveAndGetOldVersion() {
        List<String> version1 = Arrays.asList("a", "b", "c");
        historyManager.save("test", version1);

        // Überprüft, ob die erste Version korrekt gespeichert und abgerufen wird
        List<String> oldVersion = historyManager.getOldVersion("test");
        assertEquals(version1, oldVersion);

        List<String> version2 = Arrays.asList("d", "e", "f");
        historyManager.save("test", version2);

        // Überprüft, ob die zweite Version korrekt gespeichert und abgerufen wird
        oldVersion = historyManager.getOldVersion("test");
        assertEquals(version2, oldVersion);
    }

    /**
     * Testet die Undo-Funktionalität.
     * Stellt sicher, dass das Rückgängigmachen einer Änderung zur vorherigen Version zurückkehrt und dass ein Redo möglich ist.
     */
    @Test
    public void testUndo() {
        List<String> version1 = Arrays.asList("a", "b", "c");
        List<String> version2 = Arrays.asList("d", "e", "f");
        historyManager.save("test", version1);
        historyManager.save("test", version2);

        // Macht die letzte Änderung rückgängig und überprüft, ob die vorherige Version wiederhergestellt wird
        List<String> undoVersion = historyManager.undo();
        assertEquals(version1, undoVersion);
        assertTrue(historyManager.canRedo());

        // Nochmals rückgängig machen und überprüfen, ob die Liste leer ist
        List<String> emptyUndo = historyManager.undo();
        assertTrue(emptyUndo.isEmpty());
    }

    /**
     * Testet die Redo-Funktionalität.
     * Stellt sicher, dass das Wiederherstellen einer Änderung die zuletzt rückgängig gemachte Version wiederherstellt.
     */
    @Test
    public void testRedo() {
        List<String> version1 = Arrays.asList("a", "b", "c");
        List<String> version2 = Arrays.asList("d", "e", "f");
        historyManager.save("test", version1);
        historyManager.save("test", version2);

        // Macht die Änderung rückgängig und dann wiederholen, Überprüfung, ob die Version korrekt wiederhergestellt wird
        historyManager.undo();
        List<String> redoVersion = historyManager.redo();
        assertEquals(version2, redoVersion);
    }

    /**
     * Testet die canUndo-Funktionalität.
     * Stellt sicher, dass canUndo den korrekten Wert basierend auf dem Verlaufstatus zurückgibt.
     */
    @Test
    public void testCanUndo() {
        assertFalse(historyManager.canUndo());

        List<String> version1 = Arrays.asList("a", "b", "c");
        historyManager.save("test", version1);

        // Überprüft, ob canUndo wahr ist, nachdem eine Version gespeichert wurde
        assertTrue(historyManager.canUndo());
    }

    /**
     * Testet die Redo-Funktionalität ohne eine Undo-Operation.
     * Stellt sicher, dass Redo keine Version wiederherstellt, wenn kein Undo durchgeführt wurde.
     */
    @Test
    public void testRedoWithoutUndo() {
        List<String> version1 = Arrays.asList("a", "b", "c");
        historyManager.save("test", version1);

        // Überprüft, ob Redo eine leere Liste zurückgibt, wenn kein Undo durchgeführt wurde
        List<String> redoVersion = historyManager.redo();
        assertTrue(redoVersion.isEmpty());
    }

    /**
     * Testet die Undo-Funktionalität ohne gespeicherte Versionen.
     * Stellt sicher, dass Undo eine leere Liste zurückgibt, wenn kein Verlauf vorhanden ist.
     */
    @Test
    public void testUndoWithoutSave() {
        // Überprüft, ob Undo eine leere Liste zurückgibt, wenn keine Version gespeichert wurde
        List<String> undoVersion = historyManager.undo();
        assertTrue(undoVersion.isEmpty());
    }

    /**
     * Testet das Speichern einer Version, wenn die aktuelle Version mit der obersten Version des Undo-Stacks identisch ist.
     */
    @Test
    public void testSaveWhenCurrentVersionIsSameAsUndoStackTop() {
        List<String> version1 = Arrays.asList("a", "b", "c");
        historyManager.save("test", version1);
        historyManager.save("test", version1); // Speichert die gleiche Version erneut

        // Undo sollte die Version trotzdem korrekt zurückgeben
        List<String> undoVersion = historyManager.undo();
        assertNotEquals(version1, undoVersion);
    }
}
