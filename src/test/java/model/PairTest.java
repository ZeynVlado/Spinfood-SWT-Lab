package model;

import controller.SystemApplication;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testet die Methoden der Klasse Pair.
 */
class PairTest {

    /**
     * Die zu testende Klasse.
     */
    private Participant participant1;
    private Participant participant2;
    private Participant participant3;
    private Participant participant4;
    private Pair pair;

    SystemApplication systemApplication;

    /**
     * Initialisiert die Testdaten vor jedem Test.
     */
    @BeforeEach
    public void setUp() {
        try {
            systemApplication = new SystemApplication("src/main/resources/teilnehmerliste.csv", "src/main/resources/partylocation.csv",
                    Criteria.MINIMIZE_AGE_DIFFERENCE, Criteria.MINIMIZE_SEX_DIVERSITY, Criteria.MINIMIZE_PREFERENCE_DEVIATION, Criteria.ZERO_SUCCESSORS);

            participant1 = systemApplication.getParticipants().get(0);
            participant2 = systemApplication.getParticipants().get(1);
            participant3 = systemApplication.getParticipants().get(2);
            participant4 = systemApplication.getParticipants().get(3);
            pair = new Pair(participant1, participant2);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Testet die Methoden setParticipant1 und setParticipant2.
     * Überprüft, ob die Teilnehmer eines Paares korrekt gesetzt und zurückgegeben werden.
     */
    @Test
    void setParticipants() {
        assertEquals(participant1, pair.getParticipant1());
        assertEquals(participant2, pair.getParticipant2());

        pair.setParticipant1(participant3);
        pair.setParticipant2(participant4);

        assertEquals(participant3, pair.getParticipant1());
        assertEquals(participant4, pair.getParticipant2());
    }

    /**
     * Testet die Methode setKitchenProvider.
     * Überprüft, ob der Küchenanbieter korrekt gesetzt und zurückgegeben wird.
     */
    @Test
    void setKitchenProvider() {
        pair.setKitchenProvider(1);
        assertEquals(1, pair.getKitchenProvider());
        assertEquals(participant1.getKitchen(), pair.getKitchen());

        pair.setKitchenProvider(2);
        assertEquals(2, pair.getKitchenProvider());
        assertEquals(participant2.getKitchen(), pair.getKitchen());
    }

    /**
     * Testet die Methode toString.
     * Überprüft, ob die Paare schon registriert sind.
     */
    private void assertRegistrationStatus(Pair pair) {
        assertFalse(pair.isPairedRegistered());
        pair.setPairedRegistered(true);
        assertTrue(pair.isPairedRegistered());
    }

    /**
     * Testet die Methode setPairID.
     * Überprüft, ob die Paar-ID korrekt gesetzt und zurückgegeben wird.
     * Überprüft, ob die Methode toString die korrekten Informationen eines Paares zurückgibt.
     * Überprüft, ob die Methode isPairedRegistered die korrekten Informationen eines Paares zurückgibt.
     */
    @Test
    void pairCreationAndMethods() {
        Kitchen kitchen1 = new Kitchen(3.0, 3.321123, 2.31213123);
        Kitchen kitchen2 = new Kitchen(3.0, 3.321123, 2.31213123);
        Participant participant1 = new Participant("1", "Alice", "vegan", 25, "Female", "yes", kitchen1);
        Participant participant2 = new Participant("2", "Bob", "meat", 30, "male", "no", kitchen2);
        Pair pair = new Pair(participant1, participant2);

        pair.setPairID(100);
        assertRegistrationStatus(pair);
        assertToString(pair, kitchen1);
    }

    /**
     * Testet die Methode toString.
     * Überprüft, ob die Methode die korrekten Informationen eines Paares zurückgibt.
     */
    private void assertToString(Pair pair, Kitchen kitchen1) {
        String expectedString = "\nparticipant1= {" + pair.getParticipant1() + "},\n" +
                "participant2= {" + pair.getParticipant2() + "},\n" +
                "PairInfos: (" +
                "pairId= 100" +
                ", pairedRegistered= true" +
                ", foodPreference= " + pair.getFoodPreference() +
                ", preferenceDeviation= " + pair.getPreferenceDeviation() +
                ", genderDiversity= " + pair.getGenderDiversity() +
                ", ageDifference= " + pair.getAgeDifference() +
                ", ageLevel= " + pair.getAgeLevel() +
                ", pathLengthGroups= " + pair.getPairProcessingData().getPathLengthGroups() +
                ", pathLength= " + pair.getPairProcessingData().getPathLength() +
                ", cooked= " + pair.getPairProcessingData().hasCooked() +
                ", cooking= " + pair.getPairProcessingData().isCooking() +
                ", kitchenProvider= 1, " + kitchen1 + ")";
        assertEquals(expectedString, pair.toString());
    }

    /**
     * Testet die Methode equals.
     * Überprüft, ob zwei Paare gleich sind und ob ein Paar ungleich einem anderen Paar ist.
     */
    @Test
    void testEquals() {

        Pair pair1 = systemApplication.getPairs().get(0);
        Pair pair2 = systemApplication.getPairs().get(0);
        Pair pair3 = systemApplication.getPairs().get(2);
        Pair pair4 = null;

        System.out.println(pair1.getClass());

        assertTrue(pair1.equals(pair2));
        assertFalse(pair1.equals(pair3));

        Pair pair5 = new Pair(participant1, participant2);
        Pair pair6 = new Pair(participant1, participant2);
        Pair pair7 = new Pair(participant3, participant4);
        Pair pair8 = null;

        pair5.setPairID(1);
        pair6.setPairID(1);
        pair7.setPairID(2);

        assertTrue(pair5.equals(pair6));
        assertFalse(pair5.equals(pair7));
        assertFalse(pair5.equals(pair8));
        assertFalse(pair5.equals(new Object()));

    }

    /**
     * Testet die Methode hashCode.
     * Überprüft, ob der HashCode von zwei gleichen Paaren gleich ist.
     */
    @Test
    void testHashCode() {
        Pair pair1 = systemApplication.getPairs().get(0);
        Pair pair2 = systemApplication.getPairs().get(0);
        Pair pair3 = systemApplication.getPairs().get(2);

        assertEquals(pair1.hashCode(), pair2.hashCode());
        assertNotEquals(pair1.hashCode(), pair3.hashCode());
    }
}
