package controller;

import static org.junit.jupiter.api.Assertions.*;

import io.CSVReader;
import model.Criteria;
import model.Group;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import model.Pair;
import model.Participant;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Diese Klasse testet die Funktionalitäten der SystemApplication-Klasse.
 */
class SystemApplicationTest {

    SystemApplication system;

    {
        try{
            system = new SystemApplication(
                    "src/main/resources/teilnehmerliste.csv",
                    "src/main/resources/partylocation.csv",
                    Criteria.MINIMIZE_AGE_DIFFERENCE,
                    Criteria.MINIMIZE_SEX_DIVERSITY,
                    Criteria.MINIMIZE_PREFERENCE_DEVIATION,
                    Criteria.ZERO_SUCCESSORS);
        }
        catch (IOException e){
            throw new RuntimeException();

        }
    }

    private SystemApplication instance;
    private CSVReader csvReader;

    /**
     * Initialisiert eine neue Instanz der SystemApplication und lädt Testdaten.
     *
     * @throws IOException falls beim Laden der Teilnehmerdaten ein Fehler auftritt
     */
    @BeforeEach
    void setUp() throws IOException {


        //Vegan
        pair1 = system.getPairs().get(5);
        pair2 = system.getPairs().get(0);
        pair3 = system.getPairs().get(4);
        pair4 = system.getPairs().get(18);
        pair5 = system.getPairs().get(14);

        //Veggie
        pair1Veggie = system.getPairs().get(3);
        pair2Veggie = system.getPairs().get(2);

        //Meat
        pair1Meat = system.getPairs().get(6);
        pair2Meat = system.getPairs().get(10);


        instance = new SystemApplication();
        instance.setFilePathParticipants("src/main/resources/teilnehmerliste.csv");

        csvReader = new CSVReader(instance);
        csvReader.readCsvParticipants();

        List<Participant> participants = instance.getParticipants();

        // Fügt Beispielpaare hinzu
        Pair pair1 = new Pair(participants.get(0), participants.get(1));
        Pair pair2 = new Pair(participants.get(2), participants.get(3));
        instance.getPairs().add(pair1);
        instance.getPairs().add(pair2);

        // Fügt Beispiel-Nachfolgerpaare hinzu
        Pair successorPair1 = new Pair(participants.get(0), participants.get(2));
        Pair successorPair2 = new Pair(participants.get(1), participants.get(3));
        instance.getSuccessorPairs().add(successorPair1);
        instance.getSuccessorPairs().add(successorPair2);
    }

    /**
     * Testet die Methode clearPairBuildingData der SystemApplication.
     */
    @Test
    void testClearPairBuildingData() {
        instance.clearPairBuildingData();

        // Überprüft die unPairParticipants-Funktionalität
        for (Pair pair : instance.getPairs()) {
            assertFalse(pair.getParticipant1().isPaired());
            assertFalse(pair.getParticipant2().isPaired());
        }
        for (Pair pair : instance.getSuccessorPairs()) {
            assertFalse(pair.getParticipant1().isPaired());
            assertFalse(pair.getParticipant2().isPaired());
        }

        // Überprüft, dass die Listen pairs und successorPairs geleert wurden
        assertTrue(instance.getPairs().isEmpty());
        assertTrue(instance.getSuccessorPairs().isEmpty());
        assertTrue(instance.getSuccessors().isEmpty());
    }

    /**
     * Testet die Methode unPairParticipants der SystemApplication.
     */
    @Test
    void testUnPairParticipants() {
        instance.unPairParticipants();

        // Überprüft, dass die Teilnehmer in pairs nicht mehr gepaart sind
        for (Pair pair : instance.getPairs()) {
            assertFalse(pair.getParticipant1().isPaired());
            assertFalse(pair.getParticipant2().isPaired());
        }

        // Überprüft, dass die Teilnehmer in successorPairs nicht mehr gepaart sind
        for (Pair pair : instance.getSuccessorPairs()) {
            assertFalse(pair.getParticipant1().isPaired());
            assertFalse(pair.getParticipant2().isPaired());
        }
    }

    Pair pair1;
    Pair pair2;
    Pair pair3;
    Pair pair4;
    Pair pair5;
    Pair pair1Veggie;
    Pair pair2Veggie;Pair pair1Meat;
    Pair pair2Meat;


    /**
     * Testet, ob die Methode korrekt die Attribute und Listen
     * für alle Paare und Gruppen im System zurücksetzt.
     */
    @Test
    void clearGroupBuildingData() {
        Group group = new Group();

        pair1Veggie.getPairProcessingData().setCooking(true);
        pair1Veggie.getPairProcessingData().setCooked(true);
        pair1Veggie.getPairProcessingData().getPathLengthGroups();
        pair1Veggie.getPairProcessingData().getMetPairs().add(pair2.getPairId());

        pair2.getPairProcessingData().setCooking(true);
        pair2.getPairProcessingData().setCooked(true);
        pair2.getPairProcessingData().getPathLengthGroups();
        pair2.getPairProcessingData().getMetPairs().add(pair1Meat.getPairId());

        pair1Meat.getPairProcessingData().setCooking(true);
        pair1Meat.getPairProcessingData().setCooked(true);
        pair1Meat.getPairProcessingData().getPathLengthGroups();
        pair1Meat.getPairProcessingData().getMetPairs().add(pair1Veggie.getPairId());
        group.getGroup().add(pair1Veggie);
        group.getGroup().add(pair2);
        group.getGroup().add(pair1Meat);

        system.getGroups().add(group);
        system.getGroupRound1().add(group);
        system.getGroupRound2().add(group);
        system.getGroupRound3().add(group);
        system.getGroupPairs().add(pair1Veggie);
        system.getGroupPairs().add(pair2);
        system.getGroupPairs().add(pair1Meat);
        system.getMeatOrNoneGroupPairs().add(pair1Meat);
        system.getVeggieGroupPairs().add(pair1Veggie);
        system.getVeganGroupPairs().add(pair2);

        system.clearGroupBuildingData();

        // Überprüfen, ob die Attribute cooking und cooked auf false gesetzt wurden
        assertFalse(pair1.getPairProcessingData().isCooking());
        assertFalse(pair1.getPairProcessingData().hasCooked());
        assertFalse(pair2.getPairProcessingData().isCooking());
        assertFalse(pair2.getPairProcessingData().hasCooked());
        assertFalse(pair3.getPairProcessingData().isCooking());
        assertFalse(pair3.getPairProcessingData().hasCooked());

        // Überprüfen, ob die Listen pathLengthGroups und metPairs geleert wurden
        assertTrue(pair1.getPairProcessingData().getPathLengthGroups().isEmpty());
        assertTrue(pair1.getPairProcessingData().getMetPairs().isEmpty());
        assertTrue(pair2.getPairProcessingData().getPathLengthGroups().isEmpty());
        assertTrue(pair2.getPairProcessingData().getMetPairs().isEmpty());
        assertTrue(pair3.getPairProcessingData().getPathLengthGroups().isEmpty());
        assertTrue(pair3.getPairProcessingData().getMetPairs().isEmpty());

        // Überprüfen, ob die Gruppen und Listen geleert wurden
        assertTrue(system.getGroupRound1().isEmpty());
        assertTrue(system.getGroupRound2().isEmpty());
        assertTrue(system.getGroupRound3().isEmpty());
        assertTrue(system.getGroups().isEmpty());
        assertTrue(system.getGroupPairs().isEmpty());
        assertTrue(system.getMeatOrNoneGroupPairs().isEmpty());
        assertTrue(system.getVeggieGroupPairs().isEmpty());
        assertTrue(system.getVeganGroupPairs().isEmpty());

    }

    /**
     * Testet, ob die Methode die Paare korrekt
     * nach ihren Ernährungspräferenzen in die entsprechenden Gruppen (vegan, vegetarisch, fleisch) aufteilt.
     */
    @Test
    void divideAccordingToFoodPreference() {

        List<Pair> groupPairs = new ArrayList<>();
        groupPairs.add(pair1);
        groupPairs.add(pair2);
        groupPairs.add(pair3);
        groupPairs.add(pair4);
        groupPairs.add(pair5);
        groupPairs.add(pair1Veggie);
        groupPairs.add(pair2Veggie);
        groupPairs.add(pair1Meat);
        groupPairs.add(pair2Meat);

        // Ausführung
        system.setGroupPairs(groupPairs);
        system.divideAccordingToFoodPreference();
        List<Pair> veggieGroupPairs = system.getVeggieGroupPairs();
        List<Pair> veganGroupPairs = system.getVeganGroupPairs();
        List<Pair> meatGroupPairs = system.getMeatOrNoneGroupPairs();

        // Überprüfung
        assertEquals(5, system.getVeganGroupPairs().size()); // 3 Paare sollten vegan sein
        assertTrue(veganGroupPairs.contains(pair1));
        assertTrue(veganGroupPairs.contains(pair3));
        assertTrue(veganGroupPairs.contains(pair2));
        assertTrue(veganGroupPairs.contains(pair4));
        assertTrue(veganGroupPairs.contains(pair5));

        assertEquals(2, veggieGroupPairs.size()); // 2 Paar sollte vegetarisch sein
        assertTrue(veggieGroupPairs.contains(pair1Veggie));
        assertTrue(veggieGroupPairs.contains(pair2Veggie));

        assertEquals(2, meatGroupPairs.size()); // 2 Paar sollte Fleisch essen
        assertTrue(meatGroupPairs.contains(pair2Meat));
        assertTrue(meatGroupPairs.contains(pair1Meat));

        assertFalse(meatGroupPairs.contains(pair1));
        assertFalse(meatGroupPairs.contains(pair1Veggie));
        assertFalse(veganGroupPairs.contains(pair2Meat));
        assertFalse(veganGroupPairs.contains(pair1Veggie));
        assertFalse(veggieGroupPairs.contains(pair2Meat));
        assertFalse(veggieGroupPairs.contains(pair3));

    }

    /**
     * Testet , ob die Methode removeSuccessorPairGroup die Liste der
     * Nachfolgerpaare korrekt leert.
     */
    @Test
    void removeSuccessorPairGroup() {
        List<Pair> successorPairsGroup = system.getSuccessorPairsGroup();
        successorPairsGroup.add(pair1);
        successorPairsGroup.add(pair2);
        successorPairsGroup.add(pair3);
        successorPairsGroup.add(pair4);
        successorPairsGroup.add(pair5);

        assertTrue(successorPairsGroup.contains(pair1));
        assertFalse(successorPairsGroup.isEmpty());

        system.removeSuccessorPairGroup();

        // Überprüfen, ob successorPairsGroup leer ist
        assertTrue(successorPairsGroup.isEmpty());

    }

    /**
     * Testet, ob die Methode dissolvePair ein Paar korrekt aus der
     * Liste der Gruppenpaare entfernt.
     */
    @Test
    void dissolvePair() {
        List<Pair> pairs = new ArrayList<>();
        pairs.add(pair1);
        pairs.add(pair2);
        pairs.add(pair3);
        pairs.add(pair4);
        pairs.add(pair5);
        pairs.add(pair1Veggie);
        pairs.add(pair2Veggie);
        pairs.add(pair1Meat);
        pairs.add(pair2Meat);

        // Ausführung
        system.setGroupPairs(pairs);
        system.dissolvePair(pair2);
        assertTrue(system.getPairs().contains(pair1));
        assertFalse(system.getPairs().contains(pair2));
        system.dissolvePair(pair1);
        assertFalse(system.getPairs().contains(pair1));

    }

    /**
     * Testet, ob die Methode reassign ein Paar korrekt in eine
     * Liste der Gruppenpaare hinzufügt.
     */
    @Test
    void reassignPair() {
        List<Participant> successorPairsGroup = system.getSuccessors();
        Participant participant1 = system.getSuccessors().get(1);
        Participant participant2 = system.getSuccessors().get(2);
        successorPairsGroup.add(participant1);
        successorPairsGroup.add(participant2);

        List<Pair> pairs = new ArrayList<>();
        pairs.add(pair4);
        pairs.add(pair5);
        pairs.add(pair1Veggie);
        pairs.add(pair2Veggie);
        pairs.add(pair1Meat);
        pairs.add(pair2Meat);

        system.setGroupPairs(pairs);

        assertTrue(system.getParticipants().contains(participant1));
        assertTrue(system.getParticipants().contains(participant2));
        
    }
}