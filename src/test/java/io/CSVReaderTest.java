package io;

import controller.SystemApplication;
import model.*;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

/**
 * Diese Klasse testet die Funktionalitäten der CSVReaders-Klasse.
 */
class CSVReaderTest {

    /**
     * Deklaration und Initialisierung von SystemApplication-Objekt system
     */
    SystemApplication system;
    /**
     * Deklaration von Participant-Objekten
     */
    List<Participant> participants;
    /**
     * Deklaration von Pair-Objekten (konstante Paare)
     */
    List<Pair> pairsConstant;
    /**
     * Deklaration von Party-Objekten
     */
    Party party;

    /**
     * Initialisierung der Teilnehmerliste durch Abrufen von Teilnehmern aus dem SystemApplication-Objekt vor jedem Test
     * Initialisierung der Paarliste durch Abrufen von Paaren aus dem SystemApplication-Objekt vor jedem Test
     */
    @BeforeEach
    public void setup() {
        {
            try {
                // Initialisierung von SystemApplication mit Pfaden zu CSV-Dateien und verschiedenen Kriterien
                system = new SystemApplication(
                        "src/main/resources/teilnehmerliste.csv",
                        "src/main/resources/partylocation.csv",
                        Criteria.MINIMIZE_AGE_DIFFERENCE,
                        Criteria.MINIMIZE_SEX_DIVERSITY,
                        Criteria.MINIMIZE_PREFERENCE_DEVIATION,
                        Criteria.ZERO_SUCCESSORS);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        participants = system.getParticipants(); // Initialisierung der Teilnehmerliste (single Teilnehmer)
        pairsConstant = system.getPairsConstant(); // Initialisierung der Paarliste (konstante Paare)
        party = system.getParty(); // Initialisierung der Party (Partylocation)
    }

    /**
     * Testet das Lesen der Teilnehmerdaten aus der CSV-Datei.
     */
    @Test
    void readCsvParticipants() {

        assertNotNull(participants, "Teilnehmerliste sollte nicht null sein"); // Überprüft, ob die Liste nicht null ist
        assertFalse(participants.isEmpty(), "Teilnehmerliste sollte nicht leer sein"); // Überprüft, ob die Liste nicht leer ist
        assertEquals(160, participants.size(), "Die Anzahl der Teilnehmer sollte 160 sein"); // Überprüft, ob die richtige Anzahl von Teilnehmern aus der CSV-Datei gelesen wird

        // Überprüft, ob die Teilnehmerdaten nicht null sind
        for (Participant participant : participants) { // Iteriert über die Teilnehmerliste
            assertNotNull(participant.getId()); // Überprüft, ob die ID nicht null ist
            assertNotNull(participant.getName()); // Überprüft, ob der Name nicht null ist
            assertNotNull(participant.getFoodPreference()); // Überprüft, ob die Essenspräferenz nicht null ist
            assertNotNull(participant.getSex()); // Überprüft, ob das Geschlecht nicht null ist
            assertNotNull(participant.getKitchenStatus()); // Überprüft, ob der Küchenstatus nicht null ist
        }
    }

    /**
     * Testet das Lesen der Partylocation-Daten aus der CSV-Datei.
     */
    @Test
    void readCsvLocation() {

        Party expectedParty = new Party(8.6746166676233, 50.5909317660173); // Erstellt eine Party mit den Koordinaten aus der CSV-Datei zum Vergleich

        assertNotNull(party, "Party sollte nicht null sein"); // Überprüft, ob die Party nicht null ist

        assertEquals(expectedParty.partyLongitude(), party.partyLongitude(), "Longitude sollte matchen"); // Überprüft, ob die Longitude der Party korrekt gelesen wurde
        assertEquals(expectedParty.partyLatitude(), party.partyLatitude(), "Latitude sollte matchen"); // Überprüft, ob die Latitude der Party korrekt gelesen wurde
    }

    /**
     * Testet das Lesen der Paardaten aus der CSV-Datei.
     */
    @Test
    void readParticipantFromData() {

        // Überprüft, ob die Daten korrekt gelesen wurden (erster Teilnehmer)
        Participant firstParticipant = participants.getFirst(); // Erster Teilnehmer
        assertEquals("004670cb-47f5-40a4-87d8-5276c18616ec", firstParticipant.getId()); // Überprüft, ob die ID korrekt gelesen wurde
        assertEquals("Person1", firstParticipant.getName()); // Überprüft, ob der Name korrekt gelesen wurde
        assertEquals(FoodPreferenceVariability.VEGGIE, firstParticipant.getFoodPreference()); // Überprüft, ob die Essenspräferenz korrekt gelesen wurde
        assertEquals(21, firstParticipant.getAge()); // Überprüft, ob das Alter korrekt gelesen wurde
        assertEquals(SexVariability.MALE, firstParticipant.getSex()); // Überprüft, ob das Geschlecht korrekt gelesen wurde
        assertEquals(KitchenStatus.MAYBE, firstParticipant.getKitchenStatus()); // Überprüft, ob der Küchenstatus korrekt gelesen wurde
        assertEquals(3.0, firstParticipant.getKitchen().story()); // Überprüft, ob die Küchenstory korrekt gelesen wurde
        assertEquals(8.673368271555807, firstParticipant.getKitchen().longitude()); // Überprüft, ob die Längengrade korrekt gelesen wurden
        assertEquals(50.5941282715558, firstParticipant.getKitchen().latitude()); // Überprüft, ob die Breitengrade korrekt gelesen wurden
        assertTrue(firstParticipant.isKitchenOwner()); // Überprüft, ob der Küchenbesitzer korrekt gelesen wurde

        // Überprüft, ob die Daten korrekt gelesen wurden (letzter Teilnehmer)
        Participant lastParticipant = participants.getLast(); // Letzter Teilnehmer
        assertEquals("ffaec9d9-b787-492a-a63d-01ef80a9cd11", lastParticipant.getId()); // Überprüft, ob die ID korrekt gelesen wurde
        assertEquals("Person237", lastParticipant.getName()); // Überprüft, ob der Name korrekt gelesen wurde
        assertEquals(FoodPreferenceVariability.VEGGIE, lastParticipant.getFoodPreference()); // Überprüft, ob die Essenspräferenz korrekt gelesen wurde
        assertEquals(24, lastParticipant.getAge()); // Überprüft, ob das Alter korrekt gelesen wurde
        assertEquals(SexVariability.FEMALE, lastParticipant.getSex()); // Überprüft, ob das Geschlecht korrekt gelesen wurde
        assertEquals(KitchenStatus.YES, lastParticipant.getKitchenStatus()); // Überprüft, ob der Küchenstatus korrekt gelesen wurde
        assertEquals(2.0, lastParticipant.getKitchen().story()); // Überprüft, ob die Küchenstory korrekt gelesen wurde
        assertEquals(8.680194447739904, lastParticipant.getKitchen().longitude()); // Überprüft, ob die Längengrade korrekt gelesen wurden
        assertEquals(50.59294844773991, lastParticipant.getKitchen().latitude()); // Überprüft, ob die Breitengrade korrekt gelesen wurden
        assertTrue(lastParticipant.isKitchenOwner()); // Überprüft, ob der Küchenbesitzer korrekt gelesen wurde
    }

    /**
     * Testet das Parsen von Double-Werten aus einem String.
     */
    @Test
    void parseDoubleOrZero() {

        CSVReader reader = new CSVReader(system); // Erstellt ein CSVReader-Objekt

        assertEquals(3.0, reader.parseDoubleOrZero("3.0")); // Überprüft, ob der Double-Wert korrekt geparst wird
        assertEquals(0.0, reader.parseDoubleOrZero(null)); // Überprüft, ob 0.0 zurückgegeben wird, wenn der String null ist
        assertEquals(0.0, reader.parseDoubleOrZero("")); // Überprüft, ob 0.0 zurückgegeben wird, wenn der String leer ist
        assertEquals(1.5, reader.parseDoubleOrZero("1.5")); // Überprüft, ob der Double-Wert korrekt geparst wird

        assertEquals(3.0, participants.getFirst().getKitchen().story()); // Überprüft, ob die Küchenstory korrekt gelesen wurde (erster Teilnehmer)
        assertEquals(0.0, pairsConstant.getFirst().getKitchen().story()); // Überprüft, ob die Küchenstory korrekt gelesen wurde (erstes Paar)
        assertEquals(0.0, participants.get(13).getKitchen().story()); // Überprüft, ob die Küchenstory korrekt gelesen wurde (14. Teilnehmer)
    }

    /**
     * Testet das Lesen der Paardaten aus der CSV-Datei.
     */
    @Test
    void readPairFromData() {

        assertNotNull(pairsConstant, "Pairs liste sollte nicht null sein"); // Überprüft, ob die Liste nicht null ist
        assertFalse(pairsConstant.isEmpty(), "Pairs liste sollte nicht leer sein"); // Überprüft, ob die Liste nicht leer ist
        assertEquals(73, pairsConstant.size(), "Die Anzahl der Paare sollte 73 sein"); // Überprüft, ob die richtige Anzahl von Paaren aus der CSV-Datei gelesen wird

        Pair firstPair = pairsConstant.getFirst(); // Erstes Paar in der Liste
        Pair lastPair = pairsConstant.getLast(); // Letztes Paar in der Liste

        // Überprüft, ob die Daten korrekt gelesen wurden (erstes Paar)
        assertEquals("01be5c1f-4aa1-458d-a530-b1c109ffbb55", firstPair.getParticipant1().getId()); // Überprüft, ob die ID des ersten Teilnehmers korrekt gelesen wurde
        assertEquals("117ee996-14d3-44e8-8bcb-eb2d29fddda5", firstPair.getParticipant2().getId()); // Überprüft, ob die ID des zweiten Teilnehmers korrekt gelesen wurde
        assertEquals("Person3", firstPair.getParticipant1().getName()); // Überprüft, ob der Name des ersten Teilnehmers korrekt gelesen wurde
        assertEquals("Personx1", firstPair.getParticipant2().getName()); // Überprüft, ob der Name des zweiten Teilnehmers korrekt gelesen wurde
        assertEquals(FoodPreferenceVariability.VEGAN, firstPair.getParticipant1().getFoodPreference()); // Überprüft, ob die Essenspräferenz des ersten Teilnehmers korrekt gelesen wurde
        assertEquals(FoodPreferenceVariability.NONE, firstPair.getParticipant2().getFoodPreference()); // Überprüft, ob die Essenspräferenz des zweiten Teilnehmers korrekt gelesen wurde
        assertEquals(22, firstPair.getParticipant1().getAge()); // Überprüft, ob das Alter des ersten Teilnehmers korrekt gelesen wurde
        assertEquals(25, firstPair.getParticipant2().getAge()); // Überprüft, ob das Alter des zweiten Teilnehmers korrekt gelesen wurde
        assertEquals(SexVariability.MALE, firstPair.getParticipant1().getSex()); // Überprüft, ob das Geschlecht des ersten Teilnehmers korrekt gelesen wurde
        assertEquals(SexVariability.MALE, firstPair.getParticipant2().getSex()); // Überprüft, ob das Geschlecht des zweiten Teilnehmers korrekt gelesen wurde
        assertEquals(KitchenStatus.YES, firstPair.getParticipant1().getKitchenStatus()); // Überprüft, ob der Küchenstatus des ersten Teilnehmers korrekt gelesen wurde
        assertEquals(KitchenStatus.NO, firstPair.getParticipant2().getKitchenStatus()); // Überprüft, ob der Küchenstatus des zweiten Teilnehmers korrekt gelesen wurde
        assertEquals(0.0, firstPair.getParticipant1().getKitchen().story()); // Überprüft, ob die Küchenstory des ersten Teilnehmers korrekt gelesen wurde
        assertEquals(8.681372017093311, firstPair.getParticipant1().getKitchen().longitude()); // Überprüft, ob die Längengrade des ersten Teilnehmers korrekt gelesen wurden
        assertEquals(50.5820794170933, firstPair.getParticipant1().getKitchen().latitude()); // Überprüft, ob die Breitengrade des ersten Teilnehmers korrekt gelesen wurden
        assertNull(firstPair.getParticipant2().getKitchen()); // Überprüft, ob die Küchenstory des zweiten Teilnehmers korrekt gelesen wurde


        // Überprüft, ob die Daten korrekt gelesen wurden (letztes Paar)
        assertEquals("f2f848e8-96d0-40e2-a7f8-7cd3751769ed", lastPair.getParticipant1().getId()); // Überprüft, ob die ID des ersten Teilnehmers korrekt gelesen wurde
        assertEquals("fdc3673e-210f-4938-a7ef-f31a99574b29", lastPair.getParticipant2().getId()); // Überprüft, ob die ID des zweiten Teilnehmers korrekt gelesen wurde
        assertEquals("Person228", lastPair.getParticipant1().getName()); // Überprüft, ob der Name des ersten Teilnehmers korrekt gelesen wurde
        assertEquals("Personx73", lastPair.getParticipant2().getName()); // Überprüft, ob der Name des zweiten Teilnehmers korrekt gelesen wurde
        assertEquals(FoodPreferenceVariability.VEGGIE, lastPair.getParticipant1().getFoodPreference()); // Überprüft, ob die Essenspräferenz des ersten Teilnehmers korrekt gelesen wurde
        assertEquals(FoodPreferenceVariability.NONE, lastPair.getParticipant2().getFoodPreference()); // Überprüft, ob die Essenspräferenz des zweiten Teilnehmers korrekt gelesen wurde
        assertEquals(22, lastPair.getParticipant1().getAge()); // Überprüft, ob das Alter des ersten Teilnehmers korrekt gelesen wurde
        assertEquals(20, lastPair.getParticipant2().getAge()); // Überprüft, ob das Alter des zweiten Teilnehmers korrekt gelesen wurde
        assertEquals(SexVariability.FEMALE, lastPair.getParticipant1().getSex()); // Überprüft, ob das Geschlecht des ersten Teilnehmers korrekt gelesen wurde
        assertEquals(SexVariability.FEMALE, lastPair.getParticipant2().getSex()); // Überprüft, ob das Geschlecht des zweiten Teilnehmers korrekt gelesen wurde
        assertEquals(KitchenStatus.YES, lastPair.getParticipant1().getKitchenStatus()); // Überprüft, ob der Küchenstatus des ersten Teilnehmers korrekt gelesen wurde
        assertEquals(KitchenStatus.NO, lastPair.getParticipant2().getKitchenStatus()); // Überprüft, ob der Küchenstatus des zweiten Teilnehmers korrekt gelesen wurde
        assertEquals(5.0, lastPair.getParticipant1().getKitchen().story()); // Überprüft, ob die Küchenstory des ersten Teilnehmers korrekt gelesen wurde
        assertEquals(8.675847472405028, lastPair.getParticipant1().getKitchen().longitude()); // Überprüft, ob die Längengrade des ersten Teilnehmers korrekt gelesen wurden
        assertEquals(50.57733957240503, lastPair.getParticipant1().getKitchen().latitude()); // Überprüft, ob die Breitengrade des ersten Teilnehmers korrekt gelesen wurden
        assertNull(lastPair.getParticipant2().getKitchen()); // Überprüft, ob die Küchenstory des zweiten Teilnehmers korrekt gelesen wurde
    }
}
