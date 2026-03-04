package model.algorithm;

import controller.SystemApplication;
import model.*;
import model.calculation.Metrics;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class CriteriaCheckerTest {
    SystemApplication systemApplication;
    CriteriaChecker criteriaChecker;

    Participant participant1;
    Participant participant2;
    Participant participant3;
    Participant participant4;
    Participant participant5;
    Participant participant6;
    Participant participant7;
    Participant participant8;
    Participant participant9;


    Pair pair1;
    Pair pair2;
    Pair pair3;
    Pair pair4;
    Pair pair5;
    Pair pair6;
    Pair pair7;
    Pair pair8;


    /**
     * Initialisiert eine neue Instanz der SystemApplication mit vorgegebenen Kriterien.
     */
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
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Setzt das Testumfeld vor jedem Test neu auf.
     */
    @BeforeEach
    void setUp() {
        criteriaChecker = new CriteriaChecker(systemApplication);

        participant1 = systemApplication.getParticipants().get(0);
        participant2 = systemApplication.getParticipants().get(1);
        participant3 = systemApplication.getParticipants().get(2);
        participant4 = systemApplication.getParticipants().get(3);
        participant5 = systemApplication.getParticipants().get(4);
        participant6 = systemApplication.getParticipants().get(5);
        participant7 = systemApplication.getParticipants().get(6);
        participant8 = systemApplication.getParticipants().get(7);
        participant9 = systemApplication.getParticipants().get(8);



        pair1 = new Pair(participant1, participant2);
        pair2 = new Pair(participant2, participant3);
        pair3 = new Pair(participant3, participant4);
        pair4 = new Pair(participant4, participant5);
        pair5 = new Pair(participant5, participant6);
        pair6 = new Pair(participant6, participant7);
        pair7 = new Pair(participant7, participant8);
        pair8 = new Pair(participant8, participant9);
    }


    /**
     * Initialisiert das SystemApplication-Objekt mit den gegebenen Kriterien.
     *
     * @param first  Erstes Kriterium
     * @param second Zweites Kriterium
     * @param third  Drittes Kriterium
     */
    void initializeSystemApplication(Criteria first, Criteria second, Criteria third) {
        try {
            systemApplication = new SystemApplication(
                    "src/main/resources/teilnehmerliste.csv",
                    "src/main/resources/partylocation.csv",
                    first,
                    second,
                    third,
                    Criteria.REST_SUCCESSORS
            );
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Testet die Methode checkAgeDifferenceGroup.
     */
    @Test
    void checkSexDiversityGroup() {
        System.out.println(pair1); // 0.0
        System.out.println(pair2); // 0.0
        System.out.println(pair3); // 0.0
        System.out.println(pair4); // 0.5
        System.out.println(pair5); // 0.5
        System.out.println(pair6); // 0.0
        System.out.println(pair7); // 0.5
        System.out.println(pair8); // 0.5

        Group group1 = new Group();
        group1.getGroup().add(pair1);
        group1.getGroup().add(pair2);

        Group group2 = new Group();
        group2.getGroup().add(pair4);
        group2.getGroup().add(pair5);

        Group group3 = new Group();
        group3.getGroup().add(pair5);
        group3.getGroup().add(pair6);

        assertTrue(criteriaChecker.checkSexDiversityGroup(pair3, group1));
        assertTrue(criteriaChecker.checkSexDiversityGroup(pair4, group1));
        assertTrue(criteriaChecker.checkSexDiversityGroup(pair5, group1));
        assertTrue(criteriaChecker.checkSexDiversityGroup(pair6, group1));

        assertTrue(criteriaChecker.checkSexDiversityGroup(pair1, group2));
        assertTrue(criteriaChecker.checkSexDiversityGroup(pair2, group2));
        assertFalse(criteriaChecker.checkSexDiversityGroup(pair7, group2));
        assertFalse(criteriaChecker.checkSexDiversityGroup(pair8, group2));

        assertTrue(criteriaChecker.checkSexDiversityGroup(pair1, group3));
        assertTrue(criteriaChecker.checkSexDiversityGroup(pair2, group3));
        assertTrue(criteriaChecker.checkSexDiversityGroup(pair3, group3));
    }

    /**
     * Testet die Methode checkFoodCounter.
     */
    @Test
    void checkFoodCounter() {
        System.out.println(pair1); // veggie
        System.out.println(pair2); // meat
        System.out.println(pair3); // meat
        System.out.println(pair4); // meat
        System.out.println(pair5); // meat
        System.out.println(pair6); // vegan
        System.out.println(pair7); // vegan
        System.out.println(pair8); // meat
        // Veggie, Meat
        Group group1 = new Group();
        group1.getGroup().add(pair1);
        group1.getGroup().add(pair2);
        //Meat, Meat
        Group group2 = new Group();
        group2.getGroup().add(pair4);
        group2.getGroup().add(pair5);
        //Meat, Vegan
        Group group3 = new Group();
        group3.getGroup().add(pair5);
        group3.getGroup().add(pair6);
        // Vegan, Vegan
        Group group4 = new Group();
        group3.getGroup().add(pair7);
        group3.getGroup().add(pair6);

        assertTrue(criteriaChecker.checkFoodCounter(group1, pair6));
        assertFalse(criteriaChecker.checkFoodCounter(group1, pair3));

        assertTrue(criteriaChecker.checkFoodCounter(group2, pair4));
        assertFalse(criteriaChecker.checkFoodCounter(group2, pair1));

        assertFalse(criteriaChecker.checkFoodCounter(group3, pair7));
        assertFalse(criteriaChecker.checkFoodCounter(group3, pair4));

        assertTrue(criteriaChecker.checkFoodCounter(group4, pair8));
        assertTrue(criteriaChecker.checkFoodCounter(group4, pair1));
    }

    /**
     * Testet die Methode checkAgeDifferenceGroup.
     */
    @Test
    void checkAgeDifferenceGroup() {
        System.out.println(pair1); // 1
        System.out.println(pair2); // 2
        System.out.println(pair3); // 2
        System.out.println(pair4); // 2
        System.out.println(pair5); // 1
        System.out.println(pair6); // 2
        System.out.println(pair7); // 2
        System.out.println(pair8); // 2

        Participant p1 = new Participant("1", "Alice", "veggie", 10, "female", "yes", null);
        Participant p2 = new Participant("2", "Bob", "meat", 12, "male", "no", null);
        Participant p3 = new Participant("3", "Jürgen", "meat", 50, "male", "yes",new Kitchen(1, 8.0, 50.0));
        Participant p4 = new Participant("4", "Jannes", "meat", 45, "male", "yes",new Kitchen(0, 8.54, 50.0));
        Participant p5 = new Participant("5", "Janine", "veggie", 70, "male", "yes",new Kitchen(0, 8.54, 51.0));

        Pair pair9 = new Pair(p1, p2);
        Pair pair10 = new Pair(p2, p3);
        Pair pair11 = new Pair(p3, p4);
        Pair pair12 = new Pair(p4, p5);


        systemApplication.setFirstCriteria(Criteria.MINIMIZE_AGE_DIFFERENCE);
        systemApplication.setSecondCriteria(Criteria.MINIMIZE_PREFERENCE_DEVIATION);
        systemApplication.setThirdCriteria(Criteria.MINIMIZE_SEX_DIVERSITY);

        assertTrue(criteriaChecker.checkAgeDifferenceGroup(pair1, pair2));
        assertTrue(criteriaChecker.checkAgeDifferenceGroup(pair2, pair3));
        assertTrue(criteriaChecker.checkAgeDifferenceGroup(pair4, pair5));
        assertTrue(criteriaChecker.checkAgeDifferenceGroup(pair5, pair6));
        assertTrue(criteriaChecker.checkAgeDifferenceGroup(pair6, pair7));
        assertTrue(criteriaChecker.checkAgeDifferenceGroup(pair7, pair8));
        assertFalse(criteriaChecker.checkAgeDifferenceGroup(pair8, pair11));
        assertFalse(criteriaChecker.checkAgeDifferenceGroup(pair9, pair12));


        systemApplication.setFirstCriteria(Criteria.MINIMIZE_PREFERENCE_DEVIATION);
        systemApplication.setSecondCriteria(Criteria.MINIMIZE_AGE_DIFFERENCE);
        systemApplication.setThirdCriteria(Criteria.MINIMIZE_SEX_DIVERSITY);

        assertTrue(criteriaChecker.checkAgeDifferenceGroup(pair1, pair2));
        assertTrue(criteriaChecker.checkAgeDifferenceGroup(pair2, pair3));
        assertTrue(criteriaChecker.checkAgeDifferenceGroup(pair4, pair5));
        assertTrue(criteriaChecker.checkAgeDifferenceGroup(pair5, pair6));
        assertTrue(criteriaChecker.checkAgeDifferenceGroup(pair6, pair7));
        assertTrue(criteriaChecker.checkAgeDifferenceGroup(pair7, pair8));
        assertFalse(criteriaChecker.checkAgeDifferenceGroup(pair8, pair11));
        assertFalse(criteriaChecker.checkAgeDifferenceGroup(pair9, pair12));
        assertFalse(criteriaChecker.checkAgeDifferenceGroup(pair10, pair12));


        systemApplication.setFirstCriteria(Criteria.MINIMIZE_PREFERENCE_DEVIATION);
        systemApplication.setSecondCriteria(Criteria.MINIMIZE_SEX_DIVERSITY);
        systemApplication.setThirdCriteria(Criteria.MINIMIZE_AGE_DIFFERENCE);


        assertTrue(criteriaChecker.checkAgeDifferenceGroup(pair1, pair2));
        assertTrue(criteriaChecker.checkAgeDifferenceGroup(pair2, pair3));
        assertTrue(criteriaChecker.checkAgeDifferenceGroup(pair4, pair5));
        assertTrue(criteriaChecker.checkAgeDifferenceGroup(pair5, pair6));
        assertTrue(criteriaChecker.checkAgeDifferenceGroup(pair6, pair7));
        assertTrue(criteriaChecker.checkAgeDifferenceGroup(pair7, pair8));
        assertTrue(criteriaChecker.checkAgeDifferenceGroup(pair8, pair9));
        assertFalse(criteriaChecker.checkAgeDifferenceGroup(pair9, pair12));
        assertFalse(criteriaChecker.checkAgeDifferenceGroup(pair10, pair12));
        assertFalse(criteriaChecker.checkAgeDifferenceGroup(pair8, pair12));
    }

    //---------------------------------------------------------------------------------------------------------------------------------------------------
    //------------------------------------------------------- checkAgeDifferencePair --------------------------------------------------------------------

    /**
     * Testet die Altersunterschiede der Paare.
     */
    @Test
    void checkAgeDifferencePair() {
        // Test 1: Altersunterschiede minimieren (erster Fall, erste Position)
        initializeSystemApplication(Criteria.MINIMIZE_AGE_DIFFERENCE, Criteria.MINIMIZE_SEX_DIVERSITY, Criteria.MINIMIZE_PREFERENCE_DEVIATION);
        for (Pair pair : systemApplication.getPairs()) {
            if (!pair.isPairedRegistered()) {
                assertEquals(pair.getParticipant1().getAgeLevel(), pair.getParticipant2().getAgeLevel());
            }
        }

        // Test 2: Altersunterschiede auf maximal 1 Level begrenzen (zweiter Fall, zweite Position)
        initializeSystemApplication(Criteria.MINIMIZE_SEX_DIVERSITY, Criteria.MINIMIZE_AGE_DIFFERENCE, Criteria.MINIMIZE_PREFERENCE_DEVIATION);
        for (Pair pair : systemApplication.getPairs()) {
            if (!pair.isPairedRegistered()) {
                assertTrue(Metrics.calculateAgeDifferencePair(pair.getParticipant1(), pair.getParticipant2()) <= 1);
            }
        }

        // Test 3: Altersunterschiede auf maximal 2 Levels begrenzen (dritter Fall, dritte Position)
        initializeSystemApplication(Criteria.MINIMIZE_PREFERENCE_DEVIATION, Criteria.MINIMIZE_SEX_DIVERSITY, Criteria.MINIMIZE_AGE_DIFFERENCE);
        for (Pair pair : systemApplication.getPairs()) {
            if (!pair.isPairedRegistered()) {
                assertTrue(Metrics.calculateAgeDifferencePair(pair.getParticipant1(), pair.getParticipant2()) <= 2);
            }
        }

        // Test 4: Altersunterschiede auf maximal 3 Levels begrenzen (vierter Fall, nicht vorhanden)
        initializeSystemApplication(Criteria.MINIMIZE_PREFERENCE_DEVIATION, Criteria.MINIMIZE_SEX_DIVERSITY, Criteria.MINIMIZE_SEX_DIVERSITY);
        for (Pair pair : systemApplication.getPairs()) {
            if (!pair.isPairedRegistered()) {
                assertFalse(Metrics.calculateAgeDifferencePair(pair.getParticipant1(), pair.getParticipant2()) <= 2);
            }
        }
    }

    //---------------------------------------------------------------------------------------------------------------------------------------------------
    //-------------------------------------------------------- checkSexDiversityPair --------------------------------------------------------------------

    /**
     * Testet die Geschlechterdiversität der Paare.
     */
    @Test
    void checkSexDiversityPair() {
        // Test 1: Geschlechterdiversität maximieren (erster Fall, erste Position)
        initializeSystemApplication(Criteria.MINIMIZE_SEX_DIVERSITY, Criteria.MINIMIZE_AGE_DIFFERENCE, Criteria.MINIMIZE_PREFERENCE_DEVIATION);
        for (Pair pair : systemApplication.getPairs()) {
            if (!pair.isPairedRegistered()) {
                assertNotEquals(pair.getParticipant1().getSex(), pair.getParticipant2().getSex());
            }
        }

        // Test 2: Geschlechterdiversität sicherstellen, dass 50% der Paare aus unterschiedlichen Geschlechtern bestehen (zweiter Fall, zweite Position)
        initializeSystemApplication(Criteria.MINIMIZE_AGE_DIFFERENCE, Criteria.MINIMIZE_SEX_DIVERSITY, Criteria.MINIMIZE_PREFERENCE_DEVIATION);
        for (int i = 1; i < systemApplication.getPairs().size(); i++) {
            if (!systemApplication.getPairs().get(i).isPairedRegistered()) {
                assertEquals(0.5, Metrics.calculateGenderDiversityPair(systemApplication.getPairs().get(i).getParticipant1(), systemApplication.getPairs().get(i).getParticipant2()));
            }
            i += 2; // Springt zu jedem dritten Paar
        }

        // Test 3: Geschlechterdiversität sicherstellen bei anderen Kriterien (dritter Fall, dritte Position)
        initializeSystemApplication(Criteria.MINIMIZE_AGE_DIFFERENCE, Criteria.MINIMIZE_PREFERENCE_DEVIATION, Criteria.MINIMIZE_SEX_DIVERSITY);
        for (int i = 1; i < systemApplication.getPairs().size(); i++) {
            if (!systemApplication.getPairs().get(i).isPairedRegistered()) {
                assertEquals(0.5, Metrics.calculateGenderDiversityPair(systemApplication.getPairs().get(i).getParticipant1(), systemApplication.getPairs().get(i).getParticipant2()));
            }
            i += 1; // Springt zu jedem 2. Paar (die Hälfte der Paare)
        }

        // Test 4: Geschlechterdiversität sicherstellen bei anderen Kriterien (vierter Fall, nicht vorhanden)
        initializeSystemApplication(Criteria.MINIMIZE_PREFERENCE_DEVIATION, Criteria.MINIMIZE_AGE_DIFFERENCE, Criteria.MINIMIZE_AGE_DIFFERENCE);
        for (int i = 1; i < systemApplication.getPairs().size(); i++) {
            if (!systemApplication.getPairs().get(i).isPairedRegistered()) {
                assertNotEquals(0.5, Metrics.calculateGenderDiversityPair(systemApplication.getPairs().get(i).getParticipant1(), systemApplication.getPairs().get(i).getParticipant2()), 0.0);
            }
        }
    }

    //---------------------------------------------------------------------------------------------------------------------------------------------------
    //------------------------------------------------------ checkFoodPreferencePair --------------------------------------------------------------------

    /**
     * Testet die Übereinstimmung der Essenspräferenzen der Paare.
     */
    @Test
    void checkFoodPreferencePair() {
        // Test 1: Essenspräferenzen minimieren (erster Fall, erste Position)
        initializeSystemApplication(Criteria.MINIMIZE_PREFERENCE_DEVIATION, Criteria.MINIMIZE_AGE_DIFFERENCE, Criteria.MINIMIZE_SEX_DIVERSITY);
        for (Pair pair : systemApplication.getPairs()) {
            if (!pair.isPairedRegistered()) {
                assertEquals(pair.getParticipant1().getFoodPreference().getValue(), pair.getParticipant2().getFoodPreference().getValue());
            }
        }

        // Test 2: Essenspräferenz-Abweichungen auf maximal 1 reduzieren (zweiter Fall, zweite Position)
        initializeSystemApplication(Criteria.MINIMIZE_AGE_DIFFERENCE, Criteria.MINIMIZE_PREFERENCE_DEVIATION, Criteria.MINIMIZE_SEX_DIVERSITY);
        for (Pair pair : systemApplication.getPairs()) {
            if (!pair.isPairedRegistered()) {
                assertTrue(Metrics.calculatePreferenceDeviationPair(pair.getParticipant1(), pair.getParticipant2()) <= 1);
            }
        }

        // Test 3: Essenspräferenz-Abweichungen auf maximal 2 reduzieren (dritter Fall, dritte Position)
        initializeSystemApplication(Criteria.MINIMIZE_SEX_DIVERSITY, Criteria.MINIMIZE_AGE_DIFFERENCE, Criteria.MINIMIZE_PREFERENCE_DEVIATION);
        for (Pair pair : systemApplication.getPairs()) {
            if (!pair.isPairedRegistered()) {
                assertTrue(Metrics.calculatePreferenceDeviationPair(pair.getParticipant1(), pair.getParticipant2()) <= 2);
            }
        }

        // Test 4: Essenspräferenz-Abweichungen auf maximal 3 reduzieren (vierter Fall, nicht vorhanden)
        initializeSystemApplication(Criteria.MINIMIZE_SEX_DIVERSITY, Criteria.MINIMIZE_AGE_DIFFERENCE, Criteria.MINIMIZE_SEX_DIVERSITY);
        for (Pair pair : systemApplication.getPairs()) {
            if (!pair.isPairedRegistered()) {
                assertFalse(Metrics.calculatePreferenceDeviationPair(pair.getParticipant1(), pair.getParticipant2()) <= 2);
            }
        }
    }

    //---------------------------------------------------------------------------------------------------------------------------------------------------
    //----------------------------------------------------------------- checkKitchen --------------------------------------------------------------------

    /**
     * Testet die Zuordnung von Küchen zu den Paaren.
     */
    @Test
    void checkKitchen() {

        // Test 1: Überprüft, ob mindestens eine Küche für jedes Paar vorhanden ist
        initializeSystemApplication(Criteria.MINIMIZE_PREFERENCE_DEVIATION, Criteria.MINIMIZE_AGE_DIFFERENCE, Criteria.MINIMIZE_SEX_DIVERSITY);
        for (Pair pair : systemApplication.getPairs()) {
            assertTrue(criteriaChecker.checkKitchen(pair.getParticipant1(), pair.getParticipant2()));
        }

        // Test 2: Überprüft, ob eine bestimmte Paarung keine Küche hat
        assertFalse(criteriaChecker.checkKitchen(systemApplication.getParticipants().get(3), systemApplication.getParticipants().get(5)));


        Participant p1 = new Participant("1", "Alice", "vegan", 26, "male", "yes", new Kitchen(1.0, 8.0, 50.0));
        Participant p2 = new Participant("2", "Bob", "meat",23, "female", "yes", null);

        // Test 3: Überprüft, ob eine bestimmte Paarung eine Küche hat
        assertTrue(criteriaChecker.checkKitchen(p1,p2));
    }

    //---------------------------------------------------------------------------------------------------------------------------------------------------
}