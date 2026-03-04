package controller;

import model.algorithm.CriteriaChecker;
import model.algorithm.DataProcessingAlgorithms;
import io.CSVReader;
import model.*;
import javax.swing.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Diese Klasse repräsentiert die Hauptanwendung für das System.
 * Sie verwaltet die Teilnehmer, Paare, Gruppen und Nachfolger sowie die Kriterien für die Paarbildung.
 */
public class SystemApplication {

    // Instanzvariablen für die Anwendung und verschiedene Listen und Eigenschaften für die Verwaltung der Daten
    //--------------------------------------------------------------------------------------------------------------
    private boolean buildMode; // Gibt an, ob die Anwendung im Build-Modus ist, d.h. ob sie für die Erstellung von Paaren und Gruppen verwendet wird
    private final List<Participant> participants; // Liste der Teilnehmer für die Veranstaltung
    private final List<Pair> pairsConstant; // Liste der Paare, die konstant bleiben
    private List<Pair> pairs; // Liste der Paare
    private final List<Group> groups; // Liste der Gruppen
    private List<Participant> successors; // Liste der Nachfolger
    private final List<Pair> successorPairs; // Liste der Nachfolger-Paare
    private final List<Pair> successorPairsGroup; // Liste der Nachfolger-Paare für die Gruppen
    private String filePathParticipants; // Dateipfad für die Teilnehmerdaten
    private String filePathLocation; // Dateipfad für die Veranstaltungsort daten
    private Criteria firstCriteria; // Das erste Kriterium für die Paarbildung
    private Criteria secondCriteria; // Das zweite Kriterium für die Paarbildung
    private Criteria thirdCriteria; // Das dritte Kriterium für die Paarbildung
    private Criteria successorCriteria; // Das Kriterium für die Bestimmung von Nachfolgern
    private final DataProcessingAlgorithms dataProcessingAlgorithms; // Instanz der Klasse DataProcessingAlgorithms für die Verarbeitung der Daten
    private final CSVReader csvHandler; // Instanz der Klasse CSVReader für das Lesen der CSV-Dateien
    private Party party; // Instanz der Klasse Party für die Veranstaltung
    private final List<Group> groupRound1; // Liste der Gruppen für die erste Runde
    private final List<Group> groupRound2; // Liste der Gruppen für die zweite Runde
    private final List<Group> groupRound3; // Liste der Gruppen für die dritte Runde
    private List<Pair> groupPairs; // Liste der Paare für die Gruppen
    private final List<Pair> meatOrNoneGroupPairs; // Liste der Paare für die Gruppen, die Fleisch essen oder keine spezielle Präferenz haben
    private final List<Pair> veggieGroupPairs; // Liste der Paare für die Gruppen, die vegetarisch essen
    private final List<Pair> veganGroupPairs; // Liste der Paare für die Gruppen, die vegan essen
    private final HistoryManager<Pair> pairHistoryManager; // Instanz der Klasse HistoryManager für die Verwaltung der Paar historie
    private final HistoryManager<Participant> successorHistoryManager; // Instanz der Klasse HistoryManager für die Verwaltung der Nachfolger historie
    private final HistoryManager<Group> groupHistoryManager; // Instanz der Klasse HistoryManager für die Verwaltung der Gruppenhistorie
    private final HistoryManager<Pair> successorPairsHistoryManager; // Instanz der Klasse HistoryManager für die Verwaltung der Gruppenpaar historie
    //--------------------------------------------------------------------------------------------------------------

    /**
     * Initialisiert eine neue Instanz von SystemApplication mit den angegebenen Dateipfaden und Kriterien.
     * @param filePathParticipants Der Dateipfad für die Teilnehmerdaten.
     * @param filePathLocation Der Dateipfad für die Veranstaltungsort daten.
     * @param firstCriteria Das erste Kriterium für die Paarbildung.
     * @param secondCriteria Das zweite Kriterium für die Paarbildung.
     * @param thirdCriteria Das dritte Kriterium für die Paarbildung.
     * @param successorCriteria Das Kriterium für die Bestimmung von Nachfolgern.
     * @throws IOException wenn ein Fehler beim Lesen der Dateien auftritt.
     */
    public SystemApplication(String filePathParticipants, String filePathLocation, Criteria firstCriteria,
                             Criteria secondCriteria, Criteria thirdCriteria, Criteria successorCriteria) throws IOException {

        // Initialisiere Dateipfade und Kriterien
        this.filePathParticipants = filePathParticipants;
        this.filePathLocation = filePathLocation;
        participants = new ArrayList<>();
        pairsConstant = new ArrayList<>();
        pairs = new ArrayList<>();
        groups = new ArrayList<>();
        successors = new ArrayList<>();
        successorPairs = new ArrayList<>();
        successorPairsGroup = new ArrayList<>();

        this.firstCriteria = firstCriteria;
        this.secondCriteria = secondCriteria;
        this.thirdCriteria = thirdCriteria;
        this.successorCriteria = successorCriteria;
        csvHandler = new CSVReader(this);
        dataProcessingAlgorithms = new DataProcessingAlgorithms(this);

        groupRound1 = new ArrayList<>();
        groupRound2 = new ArrayList<>();
        groupRound3 = new ArrayList<>();

        groupPairs = new ArrayList<>();
        meatOrNoneGroupPairs = new ArrayList<>();
        veggieGroupPairs = new ArrayList<>();
        veganGroupPairs = new ArrayList<>();

        // Initialize history managers
        pairHistoryManager = new HistoryManager<>();
        successorHistoryManager = new HistoryManager<>();
        groupHistoryManager = new HistoryManager<>();
        successorPairsHistoryManager = new HistoryManager<>();

        // Lese CSV-Daten ein
        csvHandler.readCsvParticipants();
        csvHandler.readCsvLocation();

        // Baue Paare basierend auf den eingelesenen Daten
        buildPairs();
    }

    /**
     * Standardkonstruktor, hauptsächlich für den Build-Modus.
     */
    public SystemApplication() {
        buildMode = true;
        participants = new ArrayList<>();
        pairsConstant = new ArrayList<>();
        pairs = new ArrayList<>();
        groups = new ArrayList<>();
        groupRound1 = new ArrayList<>();
        groupRound2 = new ArrayList<>();
        groupRound3 = new ArrayList<>();
        groupPairs = new ArrayList<>();
        meatOrNoneGroupPairs = new ArrayList<>();
        veggieGroupPairs = new ArrayList<>();
        veganGroupPairs = new ArrayList<>();
        successors = new ArrayList<>();
        successorPairs = new ArrayList<>();
        successorPairsGroup = new ArrayList<>();
        csvHandler = new CSVReader(this);
        dataProcessingAlgorithms = new DataProcessingAlgorithms(this);

        // Initialize history managers
        pairHistoryManager = new HistoryManager<>();
        successorHistoryManager = new HistoryManager<>();
        groupHistoryManager = new HistoryManager<>();
        successorPairsHistoryManager = new HistoryManager<>();
    }

    /**
     * Methode zum Einlesen der Teilnehmerdaten.
     * @throws IOException wenn ein Fehler beim Lesen der Dateien auftritt.
     */
    public void readParticipants() throws IOException {
        csvHandler.readCsvParticipants();
    }

    /**
     * Methode zum Einlesen der Veranstaltungsort daten.
     * @throws IOException wenn ein Fehler beim Lesen der Dateien auftritt.
     */
    public void readLocations() throws IOException {
        csvHandler.readCsvLocation();
    }

    /**
     * Methode zum Erstellen der Paare basierend auf den eingelesenen Daten und Kriterien.
     */
    public void buildPairs() {
        dataProcessingAlgorithms.getPairBuilder().buildPairs();
    }

    /**
     * Methode zum Erstellen der Gruppen basierend auf den eingelesenen Daten und Kriterien.
     */
    public void buildGroups() {
        dataProcessingAlgorithms.getGroupBuilder().buildGroups();
        divideAccordingToFoodPreference();
        System.out.println("Round 1 :" + groupRound1.size());
        System.out.println("Round 2 :" + groupRound2.size());
        System.out.println("Round 3 :" + groupRound3.size());
    }

    /**
     * Methode zum Löschen der Daten, die mit dem Aufbau von Paaren zusammenhängen.
     */
    public void clearPairBuildingData() {
        unPairParticipants();
        pairs.clear();
        successorPairs.clear();
        successors.clear();
    }

    /**
     * Methode zum Trennen der Teilnehmer in den Paaren.
     */
    public void unPairParticipants() {
        for (Pair pair : pairs) {
            pair.getParticipant1().setPaired(false);
            pair.getParticipant2().setPaired(false);
        }
        for (Pair successorPair : successorPairs) {
            successorPair.getParticipant1().setPaired(false);
            successorPair.getParticipant2().setPaired(false);
        }
    }

    /**
     * Methode zum Löschen der Daten, die mit dem Aufbau von Gruppen zusammenhängen.
     */
    public void clearGroupBuildingData() {
        for (Group group : groups) {
            for (Pair pair : group.getGroup()) {
                pair.getPairProcessingData().setCooking(false);
                pair.getPairProcessingData().setCooked(false);
                pair.getPairProcessingData().getPathLengthGroups().clear();
                pair.getPairProcessingData().getMetPairs().clear();
            }
        }
        groupRound1.clear();
        groupRound2.clear();
        groupRound3.clear();
        groups.clear();
        groupPairs.clear();
        meatOrNoneGroupPairs.clear();
        veggieGroupPairs.clear();
        veganGroupPairs.clear();
        removeSuccessorPairGroup();
    }

    /**
     * Methode zum Aufteilen der Paare nach ihrer Lebensmittelpräferenz.
     */
    public void divideAccordingToFoodPreference() {
        for (Pair pair : groupPairs) {
            if (pair.getFoodPreference() == FoodPreferenceVariability.VEGGIE) {
                veggieGroupPairs.add(pair);
            } else if (pair.getFoodPreference() == FoodPreferenceVariability.VEGAN) {
                veganGroupPairs.add(pair);
            } else {
                meatOrNoneGroupPairs.add(pair);
            }
        }
    }

    /**
     * Methode zum Entfernen von Nachfolger-Paar-Gruppen.
     */
    public void removeSuccessorPairGroup() {
        successorPairs.removeAll(successorPairsGroup); // Entferne alle Nachfolger-Paare aus der Liste der Nachfolger-Paare
        successorPairsGroup.clear(); // Leere die Liste der Nachfolger-Paare für die Gruppen
    }

    //----------------------------------------------------------------------------------------------------------------------
    //------------------------------------ Manual Pair Group Adjustment ----------------------------------------------------

    /**
     * Methode zum Auflösen eines gegebenen Paares und Aktualisieren die Paare und Nachfolger entsprechend.
     * @param pair das aufzulösende Paar
     */
    public void dissolvePair(Pair pair) {

        if(pairsConstant.contains(pair)){ // Wenn das Paar konstant ist, wird es aufgelöst
            pairsConstant.remove(pair); // Entfernt das Paar aus der Liste der konstanten Paare
            pairs.remove(pair); // Entfernt das Paar aus der Liste der Paare
        }
        pairs.remove(pair); // Entfernt das Paar aus der Liste der Paare
        successorPairs.add(pair); // Fügt das Paar der Liste der Nachfolger-Paare hinzu
        updateSuccessors(); // Aktualisiert die Nachfolgerliste basierend auf den aktuellen Teilnehmern
    }

    /**
     * Methode zum Zuweisen von zwei gegebenen Nachfolgern zu einem neuen Paar und Aktualisieren die Paare und Nachfolger entsprechend.
     * @param p1 der erste Nachfolger des neuen Paares
     * @param p2 der zweite Nachfolger des neuen Paares
     */
    public void reassignPair(Participant p1, Participant p2) {
        CriteriaChecker criteriaChecker = new CriteriaChecker(this); // Instanz der Klasse CriteriaChecker für die Überprüfung der Kriterien
        if (criteriaChecker.checkKitchen(p1, p2)) { // Überprüft, ob mindestens einer der Nachfolger Küche hat
            Pair newPair = new Pair(p1, p2); // Erstellt ein neues Paar mit den gegebenen Nachfolgern
            pairs.add(newPair); // Fügt das neue Paar der Liste der Paare hinzu
            successors.remove(p1); // Entfernt den ersten Nachfolger aus der Liste der Nachfolger
            successors.remove(p2); // Entfernt den zweiten Nachfolger aus der Liste der Nachfolger
            p1.setPaired(true); // Setzt den ersten Nachfolger als zugeordnet
            p2.setPaired(true); // Setzt den zweiten Nachfolger als zugeordnet
            updateSuccessors(); // Aktualisiert die Nachfolgerliste basierend auf den aktuellen Teilnehmern
        } else { // Wenn die Nachfolger nicht zusammenpassen, wird eine Fehlermeldung angezeigt
            JOptionPane.showMessageDialog(null, "Die Teilnehmer passen nicht zusammen.");
        }
    }

    /**
     * Methode zum Zuweisen eines gegebenen Nachfolgerpaares zu paaren und Aktualisieren die Paare und Nachfolger entsprechend.
     * @param pair das Paar, das einer neuen Gruppe zugewiesen wird
     */
    public void reassignPair(Pair pair) {
        successorPairs.remove(pair); // Entfernt das Paar aus der Liste der Nachfolger-Paare
        pairs.add(pair); // Fügt das Paar der Liste der Paare hinzu
        updateSuccessors(); // Aktualisiert die Nachfolgerliste basierend auf den aktuellen Teilnehmern
    }

    /**
     * Löst eine gegebene Gruppe auf und aktualisiert die Gruppen und Nachfolger entsprechend.
     *
     * @param group die aufzulösende Gruppe
     */
    public void dissolveGroup(Group group) {
        groups.remove(group); // Entfernt die Gruppe aus der Liste der Gruppen
        groupRound1.remove(group); // Entfernt die Gruppe aus der Liste der Gruppen für die erste Runde
        groupRound2.remove(group); // Entfernt die Gruppe aus der Liste der Gruppen für die zweite Runde
        groupRound3.remove(group); // Entfernt die Gruppe aus der Liste der Gruppen für die dritte Runde
        successorPairs.addAll(group.getGroup()); // Fügt die Paare der aufgelösten Gruppe der Liste der Nachfolger-Paare hinzu
        updateSuccessors(); // Aktualisiert die Nachfolgerliste basierend auf den aktuellen Teilnehmern
    }

//    /**
//     * Ordnet drei Teilnehmer einer neuen Gruppe zu und aktualisiert die Teilnehmer und Nachfolger entsprechend.
//     *
//     * @param p1 der erste Teilnehmer, der zugeordnet wird
//     * @param p2 der zweite Teilnehmer, der zugeordnet wird
//     * @param p3 der dritte Teilnehmer, der zugeordnet wird
//     */
//    public void reassignGroup(Participant p1, Participant p2, Participant p3) {
//        System.out.println("Reassigning group with participants: " + p1.getName() + ", " + p2.getName() + ", " + p3.getName());
//        Pair newPair1 = new Pair(p1, p2);
//        Pair newPair2 = new Pair(p1, p3);
//        Pair newPair3 = new Pair(p2, p3);
//
//        Group newGroup = createGroup(newPair1, newPair2, newPair3);
//        groups.add(newGroup);
//        System.out.println("New group added: " + newGroup);
//
//        successors.remove(p1);
//        successors.remove(p2);
//        successors.remove(p3);
//
//        p1.setPaired(true);
//        p2.setPaired(true);
//        p3.setPaired(true);
//
//        updateSuccessors();
//        System.out.println("Successors updated: " + successors);
//    }
//    //gehört zu reassign funkionalität
//    private Group createGroup(Pair pair1, Pair pair2, Pair pair3) {
//        Group group = new Group();
//        group.getGroup().add(pair1);
//        group.getGroup().add(pair2);
//        group.getGroup().add(pair3);
//        group.setAgeSexFood();
//        return group;
//    }

    /**
     * Aktualisiert die Liste der Nachfolger basierend auf den aktuellen Teilnehmern.
     * Löscht die Nachfolgerliste und fügt alle nicht zugeordneten Teilnehmer hinzu.
     */
    public void updateSuccessors() {
        successors.clear();
        for (Participant participant : participants) {
            if (!participant.isPaired()) {
                successors.add(participant);
            }
        }
    }

    //--------------------------------------------------------------------------------------------------------------
    // Methode zum Aktualisieren der alten Paare
    public void updateOldPairs() {
        pairHistoryManager.save("oldPairs", pairs);
    }
    // Methode zum Aktualisieren der alten Nachfolger Paare
    public void updateOldSuccessorPairs() {
        pairHistoryManager.save("oldSuccessorPairs", successorPairs);
    }
    // Methode zum Aktualisieren der alten Nachfolger
    public void updateOldSuccessors() {
        successorHistoryManager.save("oldSuccessors", successors);
    }
    // Methode zum Aktualisieren der alten Gruppen
    public void updateOldGroups() {
        groupHistoryManager.save("oldGroups", groups);
    }
    // Methode zum Aktualisieren der alten Gruppen für die Runden 1
    public void updateOldGroupRound1() {
        groupHistoryManager.save("groupRound1", groupRound1);
    }
    // Methode zum Aktualisieren der alten Gruppen für die Runden 2
    public void updateOldGroupRound2() {
        groupHistoryManager.save("groupRound2", groupRound2);
    }
    // Methode zum Aktualisieren der alten Gruppen für die Runden 3
    public void updateOldGroupRound3() {
        groupHistoryManager.save("groupRound3", groupRound3);
    }
    // Methode zum Abrufen der alten Paare
    public List<Pair> getOldPairs() {
        return pairHistoryManager.getOldVersion("oldPairs");
    }
    // Methode zum Abrufen der alten Nachfolger-Paare
    public List<Pair> getOldSuccessorPairs() {
        return pairHistoryManager.getOldVersion("oldSuccessorPairs");
    }
    // Methode zum Abrufen der alten Nachfolger
    public List<Participant> getOldSuccessors() {
        return successorHistoryManager.getOldVersion("oldSuccessors");
    }
    // Methode zum Abrufen der alten Gruppen
    public List<Group> getOldGroups() {
        return groupHistoryManager.getOldVersion("oldGroups");
    }
    // Methode zum Abrufen der alten Gruppen für die Runden 1
    public List<Group> getOldGroupRound1() {
        return groupHistoryManager.getOldVersion("groupRound1");
    }
    // Methode zum Abrufen der alten Gruppen für die Runden 2
    public List<Group> getOldGroupRound2() {
        return groupHistoryManager.getOldVersion("groupRound2");
    }
    // Methode zum Abrufen der alten Gruppen für die Runden 3
    public List<Group> getOldGroupRound3() {
        return groupHistoryManager.getOldVersion("groupRound3");
    }

    //--------------------------------------------------------------------------------------------------------------
    // Getter und Setter für verschiedene Eigenschaften und Listen
    //--------------------------------------------------------------------------------------------------------------
    public List<Participant> getParticipants() {
        return participants;
    }

    public List<Pair> getPairs() {
        return pairs;
    }

    public List<Pair> getPairsConstant() {
        return pairsConstant;
    }

    public List<Group> getGroups() {
        return groups;
    }

    public List<Group> getGroupRound1() {
        return groupRound1;
    }

    public List<Group> getGroupRound2() {
        return groupRound2;
    }

    public List<Group> getGroupRound3() {
        return groupRound3;
    }

    public List<Pair> getGroupPairs() {
        return groupPairs;
    }

    public List<Pair> getMeatOrNoneGroupPairs() {
        return meatOrNoneGroupPairs;
    }

    public List<Pair> getVeggieGroupPairs() {
        return veggieGroupPairs;
    }

    public List<Pair> getVeganGroupPairs() {
        return veganGroupPairs;
    }

    public List<Participant> getSuccessors() {
        return successors;
    }

    public List<Pair> getSuccessorPairs() {
        return successorPairs;
    }

    public String getFilePathParticipants() {
        return filePathParticipants;
    }

    public String getFilePathLocation() {
        return filePathLocation;
    }

    public Criteria getFirstCriteria() {
        return firstCriteria;
    }

    public Criteria getSecondCriteria() {
        return secondCriteria;
    }

    public Criteria getThirdCriteria() {
        return thirdCriteria;
    }

    public Criteria getSuccessorCriteria() {
        return successorCriteria;
    }

    public Party getParty() {
        return party;
    }

    public void setFirstCriteria(Criteria firstCriteria) {
        this.firstCriteria = firstCriteria;
    }

    public void setSecondCriteria(Criteria secondCriteria) {
        this.secondCriteria = secondCriteria;
    }

    public void setThirdCriteria(Criteria thirdCriteria) {
        this.thirdCriteria = thirdCriteria;
    }

    public void setSuccessorCriteria(Criteria successorCriteria) {
        this.successorCriteria = successorCriteria;
    }

    public void setFilePathParticipants(String filePathParticipants) {
        this.filePathParticipants = filePathParticipants;
    }

    public void setFilePathLocation(String filePathLocation) {
        this.filePathLocation = filePathLocation;
    }

    public void setParty(double longitude, double latitude) {
        party = new Party(longitude, latitude);
    }

    public boolean isBuildMode() {
        return !buildMode;
    }

    public List<Pair> getSuccessorPairsGroup() {
        return successorPairsGroup;
    }

    public void setBuildMode(boolean buildMode) {
        this.buildMode = buildMode;
    }

    public void setGroupPairs(List<Pair> groupPairs) {
        this.groupPairs = groupPairs;
    }
    
    public void setSuccessorPairsGroup(List<Pair> successorPairsGroup) {
        this.successorPairsGroup.clear();
        this.successorPairsGroup.addAll(successorPairsGroup);
    }

    public void setGroupRound1(List<Group> groups) {
        this.groupRound1.clear();
        this.groupRound1.addAll(groups);
    }

    public void setGroupRound2(List<Group> groups) {
        this.groupRound2.clear();
        this.groupRound2.addAll(groups);
    }

    public void setGroupRound3(List<Group> groups) {
        this.groupRound3.clear();
        this.groupRound3.addAll(groups);
    }

    public void setSuccessors(List<Participant> successors) {
        this.successors = successors;
    }

    public void setPairs(List<Pair> pairs) {
        this.pairs = pairs;
        updateSuccessors();
    }

    public void setGroups(List<Group> groups) {
        this.groups.clear();
        this.groups.addAll(groups);
    }

    //--------------------------------------------------------------------------------------------------------------
}
