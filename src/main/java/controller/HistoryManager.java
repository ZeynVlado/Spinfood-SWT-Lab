package controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

/**
 * Klasse HistoryManager speichert den Zustand eines Objekts und ermöglicht das Rückgängig machen und Wiederherstellen von Aktionen.
 * @param <T> der Typ des Objekts
 */
public class HistoryManager<T> {

    private final Map<String, List<T>> history; // Map zum Speichern des Zustands eines Objekts
    private final Stack<List<T>> undoStack; // Stack zum Speichern der Undo-Historie
    private final Stack<List<T>> redoStack; // Stack zum Speichern der Redo-Historie

    /**
     * Konstruktor der Klasse HistoryManager.
     */
    public HistoryManager() {
        this.history = new HashMap<>();
        undoStack = new Stack<>();
        redoStack = new Stack<>();
    }

    /**
     * Speichert den aktuellen Zustand vor Änderungen.
     * @param key der Name des Objekts
     * @param currentVersion der aktuelle Zustand des Objekts
     */
    public void save(String key, List<T> currentVersion) {
        history.putIfAbsent(key, new ArrayList<>()); // Erstellt eine neue Liste, wenn der Name des Objekts noch nicht in der Map vorhanden ist
        history.get(key).clear(); // Löscht den alten Zustand des Objekts
        history.get(key).addAll(currentVersion); // Speichert den aktuellen Zustand des Objekts

        if (undoStack.isEmpty() || !undoStack.peek().equals(currentVersion)) { // Überprüft, ob der aktuelle Zustand bereits in der Undo-Historie vorhanden ist
            undoStack.push(new ArrayList<>(currentVersion)); // Speichert den aktuellen Zustand in der Undo-Historie
        }
        redoStack.clear(); // Löscht die Redo-Historie
    }

    /**
     * Gibt den alten Zustand des Objekts zurück.
     * @param key der Name des Objekts
     * @return der alte Zustand des Objekts
     */
    public List<T> getOldVersion(String key) {
        return history.getOrDefault(key, new ArrayList<>());
    }

    /**
     * Macht die letzte Aktion rückgängig.
     * @return der vorherige Zustand des Objekts
     */
    public List<T> undo() {
        if (!undoStack.isEmpty()) {
            redoStack.push(new ArrayList<>(undoStack.pop()));
            if (!undoStack.isEmpty()) {
                return new ArrayList<>(undoStack.peek());
            }
        }
        return new ArrayList<>();
    }

    /**
     * Stellt die letzte rückgängig gemachte Aktion wieder her.
     * @return der nächste Zustand des Objekts
     */
    public List<T> redo() {
        if (!redoStack.isEmpty()) {
            List<T> state = redoStack.pop();
            undoStack.push(new ArrayList<>(state));
            return state;
        }
        return new ArrayList<>();
    }

    /**
     * Überprüft, ob ein Rückgängig machen möglich ist.
     * @return true, wenn Rückgängig machen möglich ist, sonst false
     */
    public boolean canUndo() {
        return !undoStack.isEmpty();
    }

    /**
     * Überprüft, ob eine Wiederherstellung möglich ist.
     * @return true, wenn eine Wiederherstellung möglich ist, sonst false
     */
    public boolean canRedo() {
        return !redoStack.isEmpty();
    }
}
