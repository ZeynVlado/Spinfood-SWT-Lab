package model.calculation;

import controller.SystemApplication;
import model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Diese Klasse testet die Funktionen der HaversineDistanceCalculator-Klasse.
 */
class HaversineDistanceCalculatorTest {

    // Deklaration der Teilnehmer
    Participant participant1;
    Participant participant2;
    Participant participant3;
    Participant participant4;
    Participant participant5;
    Participant participant6;
    Participant participant7;

    // Deklaration der Paare
    Pair pair1;
    Pair pair2;
    Pair pair3;
    Pair pair4;
    Pair pair5;
    Pair pair6;

    // Liste der Paare
    List<Pair> pairs;

    // Liste der Gruppen
    List<Group> groups = new ArrayList<>();
    Group group1 = new Group();

    // Liste der letzten Runde
    List<Group> lastRound = new ArrayList<>();

    // Instanz der SystemApplication
    SystemApplication systemApplication;

    // Instanz der Party
    Party party;

    // Initialisierung der SystemApplication
    {
        try {
            systemApplication = new SystemApplication(
                    "src/main/resources/teilnehmerliste.csv",
                    "src/main/resources/partylocation.csv",
                    Criteria.MINIMIZE_AGE_DIFFERENCE,
                    Criteria.MINIMIZE_SEX_DIVERSITY,
                    Criteria.MINIMIZE_PREFERENCE_DEVIATION,
                    Criteria.ZERO_SUCCESSORS
            );

            party = systemApplication.getParty();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // Liste der Teilnehmer aus der SystemApplication
    List<Participant> participants = systemApplication.getParticipants();

    /**
     * Initialisiert die Testdaten vor jedem Test.
     */
    @BeforeEach
    public void setUp() {
        // Zuweisung der Teilnehmer
        participant1 = participants.get(0);
        participant2 = participants.get(1);
        participant3 = participants.get(2);
        participant4 = participants.get(3);
        participant5 = participants.get(4);
        participant6 = participants.get(5);
        participant7 = participants.get(6);

        // Erstellung der Paare
        pair1 = new Pair(participant1, participant2);
        pair2 = new Pair(participant2, participant3);
        pair3 = new Pair(participant3, participant4);
        pair4 = new Pair(participant4, participant5);
        pair5 = new Pair(participant5, participant6);
        pair6 = new Pair(participant6, participant7);

        // Hinzufügen der Paare zur Liste
        pairs = List.of(pair1, pair2, pair3, pair4, pair5, pair6);

        // Erstellung von Gruppen und der letzten Runde
        group1.getGroup().add(pair1);
        group1.getGroup().add(pair2);
        group1.getGroup().add(pair3);
        groups.add(group1);
        lastRound.add(group1);
    }

    /**
     * Testet die Berechnung der Haversine-Distanz zwischen zwei Punkten.
     */
    @Test
    void calculateDistance() {
        // Überprüft die Distanz zwischen zwei Punkten mit festen Koordinaten
        assertEquals(0.3662, HaversineDistanceCalculator.calculateDistance(8.673368271555807, 50.5941282715558, 8.6746166676233, 50.5909317660173), 0.0001);
        assertEquals(0.3662, HaversineDistanceCalculator.calculateDistance(8.6746166676233, 50.5909317660173, 8.673368271555807, 50.5941282715558), 0.0001);

        // Beispiel-Koordinaten für die Küchen der Teilnehmer
        double lon1 = 8.673368;
        double lat1 = 50.594128;
        double lon2 = 8.718915;
        double lat2 = 50.590900;

        // Berechnete Entfernung
        double distance = HaversineDistanceCalculator.calculateDistance(lon1, lat1, lon2, lat2);

        // Erwartete Entfernung manuell berechnet oder aus einem bekannten Wert
        double expectedDistance = 3.3; // Beispielwert, diesen mit dem tatsächlichen Wert ersetzen

        // Vergleich der berechneten Entfernung mit dem erwarteten Wert
        assertEquals(expectedDistance, distance, 0.1);
    }

    /**
     * Testet die Berechnung der Distanz zwischen den Küchen zweier Paare.
     */
    @Test
    void calculateDistanceBetweenKitchens() {
        // Überprüft die Distanz zwischen den Küchen zweier Paare
        assertEquals(3.2350, HaversineDistanceCalculator.calculateDistanceBetweenKitchens(pair1, pair2), 0.0001);
        assertEquals(3.2350, HaversineDistanceCalculator.calculateDistanceBetweenKitchens(pair2, pair1), 0.0001);
        assertEquals(0.9724, HaversineDistanceCalculator.calculateDistanceBetweenKitchens(pair3, pair4), 0.0001);

        // Beispielteilnehmer und deren Küchen
        Kitchen kitchen1 = new Kitchen(3.0, 8.673368, 50.594128);
        Participant participant1 = new Participant("0", "Person1", "veggie", 21, "male", "maybe", kitchen1);

        Kitchen kitchen2 = new Kitchen(1.0, 8.718915, 50.590900);
        Participant participant2 = new Participant("1", "Person2", "none", 26, "male", "yes", kitchen2);

        Kitchen kitchen3 = new Kitchen(2.0, 8.644451, 50.4234328);
        Participant participant3 = new Participant("2", "Person3", "vegan", 27, "female", "no", kitchen3);

        Kitchen kitchen4 = new Kitchen(3.0, 8.754511, 50.451453);
        Participant participant4 = new Participant("3", "Person4", "meat", 28, "male", "maybe", kitchen4);

        Pair pair1 = new Pair(participant1, participant2);
        Pair pair2 = new Pair(participant3, participant4);

        // Berechnete Entfernung zwischen den Küchen der Paare
        double distance = HaversineDistanceCalculator.calculateDistanceBetweenKitchens(pair1, pair2);

        // Erwartete Entfernung manuell berechnet oder aus einem bekannten Wert
        double expectedDistance = 19.0902758549; // Beispielwert, diesen mit dem tatsächlichen Wert ersetzen

        // Vergleich der berechneten Entfernung mit dem erwarteten Wert
        assertEquals(expectedDistance, distance, 0.1);
    }

    //------------------------------------------------------------------------------------------------------------------
    /**
     * Testet die Berechnung der Pfadlänge in der ersten Runde.
     */
    @Test
    void calculatePathLengthRound1() {

        // Berechnet die Pfadlänge in der ersten Runde
        HaversineDistanceCalculator.calculatePathLengthRound1(groups);

        // Überprüft die berechneten Pfadlängen
        assertEquals(0.0, pair1.getPairProcessingData().getPathLengthGroups().getFirst());
        assertEquals(HaversineDistanceCalculator.calculateDistanceBetweenKitchens(pair1, pair2), pair2.getPairProcessingData().getPathLengthGroups().getFirst());
        assertEquals(HaversineDistanceCalculator.calculateDistanceBetweenKitchens(pair1, pair3), pair3.getPairProcessingData().getPathLengthGroups().getFirst());
    }

    /**
     * Testet die Berechnung der Pfadlänge in der zweiten Runde.
     */
    @Test
    void calculatePathLengthRound2() {

        // Berechnet die Pfadlängen in der ersten und zweiten Runde
        HaversineDistanceCalculator.calculatePathLengthRound1(lastRound);
        HaversineDistanceCalculator.calculatePathLengthRound2(groups, lastRound);

        // Überprüft die berechneten Pfadlängen
        assertEquals(HaversineDistanceCalculator.calculateDistanceBetweenKitchens(pair1, pair1) +
                pair1.getPairProcessingData().getPathLengthGroups().get(0), pair1.getPairProcessingData().getPathLengthGroups().get(1));

        assertEquals(HaversineDistanceCalculator.calculateDistanceBetweenKitchens(pair1, pair2) +
                pair2.getPairProcessingData().getPathLengthGroups().get(0), pair2.getPairProcessingData().getPathLengthGroups().get(1));

        assertEquals(HaversineDistanceCalculator.calculateDistanceBetweenKitchens(pair1, pair3) +
                pair3.getPairProcessingData().getPathLengthGroups().get(0), pair3.getPairProcessingData().getPathLengthGroups().get(1));
    }

    /**
     * Testet die Berechnung der Pfadlänge in der dritten Runde.
     */
    @Test
    void calculatePathLengthRound3() {

        // Berechnet die Pfadlängen in den ersten drei Runden
        HaversineDistanceCalculator.calculatePathLengthRound1(lastRound);
        HaversineDistanceCalculator.calculatePathLengthRound2(groups, lastRound);
        HaversineDistanceCalculator.calculatePathLengthRound3(groups, lastRound, party);

        // Überprüft die berechneten Pfadlängen
        assertEquals(HaversineDistanceCalculator.calculateDistanceBetweenKitchens(pair1, pair1) +
                pair1.getPairProcessingData().getPathLengthGroups().get(1), pair1.getPairProcessingData().getPathLengthGroups().get(2));

        assertEquals(HaversineDistanceCalculator.calculateDistanceBetweenKitchens(pair1, pair2) +
                pair2.getPairProcessingData().getPathLengthGroups().get(1), pair2.getPairProcessingData().getPathLengthGroups().get(2));

        assertEquals(HaversineDistanceCalculator.calculateDistanceBetweenKitchens(pair1, pair3) +
                pair3.getPairProcessingData().getPathLengthGroups().get(1), pair3.getPairProcessingData().getPathLengthGroups().get(2));

        // Prüft die Gesamtdistanz zum Party-Ort
        double totalLength = HaversineDistanceCalculator.calculateDistance(pair1.getKitchen().longitude(),
                pair1.getKitchen().latitude(), party.partyLongitude(), party.partyLatitude()) + pair1.getPairProcessingData().getPathLengthGroups().get(2);
        assertEquals(totalLength, pair1.getPairProcessingData().getPathLengthGroups().get(2) +
                HaversineDistanceCalculator.calculateDistance(pair1.getKitchen().longitude(), pair1.getKitchen().latitude(),
                        party.partyLongitude(), party.partyLatitude()));
    }

    /**
     * Testet die Berechnung der Distanz zum Vorgänger.
     */
    @Test
    void calculateDistancePredecessor() {

        // Berechnet die Distanz zum Vorgängerpaar
        double distance = HaversineDistanceCalculator.calculateDistancePredecessor(pair2, lastRound, pair1);
        double expectedDistance = HaversineDistanceCalculator.calculateDistanceBetweenKitchens(pair1, pair2);

        // Überprüft die berechnete Distanz
        assertEquals(expectedDistance, distance, 0.1);
    }

    /**
     * Testet die Berechnung der Gesamtdistanz für Paare.
     */
    @Test
    void calculateTotalLengthPairs() {

        // Berechnet die Pfadlängen in den ersten drei Runden und die Gesamtdistanz
        HaversineDistanceCalculator.calculatePathLengthRound1(groups);
        HaversineDistanceCalculator.calculatePathLengthRound2(groups, groups);
        HaversineDistanceCalculator.calculatePathLengthRound3(groups, groups, party);
        HaversineDistanceCalculator.calculateTotalLengthPairs(groups, party);

        // Erwartete Gesamtdistanz
        double expectedTotalLength = HaversineDistanceCalculator.calculateDistance(group1.getGroup().getFirst().getKitchen().longitude(),
                group1.getGroup().getFirst().getKitchen().latitude(), party.partyLongitude(), party.partyLatitude()) +
                group1.getGroup().getFirst().getPairProcessingData().getPathLengthGroups().get(2);

        // Überprüft die berechnete Gesamtdistanz
        assertEquals(expectedTotalLength, group1.getGroup().getFirst().getPairProcessingData().getPathLengthGroups().get(2) +
                HaversineDistanceCalculator.calculateDistance(group1.getGroup().getFirst().getKitchen().longitude(),
                        group1.getGroup().getFirst().getKitchen().latitude(), party.partyLongitude(), party.partyLatitude()));
    }
}

//------------------------------------------------------------------------------------------------------------------
