package model.algorithm;

import controller.SystemApplication;

/**
 * Diese Klasse enthält Algorithmen zur Datenverarbeitung.
 */
public class DataProcessingAlgorithms {

    /**
     * Der Paar-Ersteller, der für das Erstellen von Paaren verwendet wird.
     */
    private final PairBuilder pairBuilder;
    /**
     * Der Gruppen-Ersteller, der für das Erstellen von Gruppen verwendet wird.
     */
    private final GroupBuilder groupBuilder;

    /**
     * Konstruiert eine neue Instanz von DataProcessingAlgorithms.
     * Initialisiert die Systemanwendung, den Paar-Ersteller und den Gruppen-Ersteller.
     *
     * @param system die Systemanwendung, die für die Datenverarbeitung verwendet wird
     */
    public DataProcessingAlgorithms(SystemApplication system) {
        pairBuilder = new PairBuilder(system);
        groupBuilder = new GroupBuilder(system);
    }

    /**
     * Gibt die PairBuilder-Instanz zurück, die für das Erstellen von Paaren verwendet wird.
     *
     * @return die PairBuilder-Instanz
     */
    public PairBuilder getPairBuilder() {
        return pairBuilder;
    }

    /**
     * Gibt die GroupBuilder-Instanz zurück, die für das Erstellen von Gruppen verwendet wird.
     *
     * @return die GroupBuilder-Instanz
     */
    public GroupBuilder getGroupBuilder() {
        return groupBuilder;
    }
}
