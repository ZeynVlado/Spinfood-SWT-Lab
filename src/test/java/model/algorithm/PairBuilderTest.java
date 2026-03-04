package model.algorithm;

import model.Kitchen;
import controller.SystemApplication;
import model.Criteria;
import model.Pair;
import model.Participant;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Diese Klasse testet die Funktionalität der PairBuilder-Klasse.
 */
class PairBuilderTest {

    SystemApplication systemApplication;
    PairBuilder pairBuilder;
    CriteriaChecker criteriaChecker;

    /**
     * Setzt das Testumfeld vor jedem Test neu auf.
     */
    @BeforeEach
    void setUp() {
        // Initialisiert die SystemApplication mit bestimmten Kriterien
        initializeSystemApplication(Criteria.MINIMIZE_AGE_DIFFERENCE, Criteria.MINIMIZE_SEX_DIVERSITY, Criteria.MINIMIZE_PREFERENCE_DEVIATION, Criteria.REST_SUCCESSORS);
        pairBuilder = new PairBuilder(systemApplication);
        criteriaChecker = new CriteriaChecker(systemApplication);
    }

    /**
     * Initialisiert das SystemApplication-Objekt mit den gegebenen Kriterien.
     *
     * @param first  Erstes Kriterium
     * @param second Zweites Kriterium
     * @param third  Drittes Kriterium
     */
    void initializeSystemApplication(Criteria first, Criteria second, Criteria third, Criteria successorCriteria) {
        try {
            systemApplication = new SystemApplication(
                    "src/main/resources/teilnehmerliste.csv",
                    "src/main/resources/partylocation.csv",
                    first,
                    second,
                    third,
                    successorCriteria
            );
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    //---------------------------------------------------------------------------------------------------------------------------------------------------
    /**
     * Testet die Methode setPairIds, um IDs für die Paare zu vergeben.
     */
    @Test
    void setPairIds() {
        // Angenommen, dass die Methode createPairs() aufgerufen wurde, um Paare zu erstellen
        pairBuilder.createPairs("yes", "no");

        // Verwendet setPairIds, um IDs für die Paare zu vergeben
        pairBuilder.setPairIds();

        // Überprüft, ob jedes Paar eigene ID hat
        List<Pair> pairs = systemApplication.getPairs();
        Set<Integer> pairIds = new HashSet<>();
        for (Pair pair : pairs) {
            assertTrue(pairIds.add(pair.getPairId()));
        }
    }

    //---------------------------------------------------------------------------------------------------------------------------------------------------
    //--------------------------------------------------- buildPairs Tests ------------------------------------------------------------------------------
    /**
     * Testet die Paarbildung basierend auf verschiedenen Kriterien.
     */
    @Test
    void buildPairs() {
        initializeSystemApplication(Criteria.MINIMIZE_AGE_DIFFERENCE, Criteria.MINIMIZE_PREFERENCE_DEVIATION, Criteria.MINIMIZE_SEX_DIVERSITY, Criteria.ZERO_SUCCESSORS);

        int totalParticipants = 306;
        int pairSize = systemApplication.getPairs().size();
        int successorSize = systemApplication.getSuccessors().size();
        int successorPairSize = systemApplication.getSuccessorPairs().size();

        // 1. Überprüft die Gesamtlänge der Listen: system.getSuccessors().size() + system.getSuccessorPairs().size() * 2 + system.getPairs().size() = 306
        assertEquals(totalParticipants, successorSize + (2 * successorPairSize) + (2 * pairSize));

        // 2. Überprüft, dass jeder Teilnehmer nur in einem Paar vorkommt und isPaired() true ist
        Set<String> participantIds = new HashSet<>(); // Set um sicherzustellen, dass jeder Teilnehmer nur einmal in einem Paar vorkommt
        for (Pair pair : systemApplication.getPairs()) {
            if (!pair.isPairedRegistered()) {
                participantIds.add(pair.getParticipant1().getId());
                participantIds.add(pair.getParticipant2().getId());
                assertTrue(pair.getParticipant1().isPaired());
                assertTrue(pair.getParticipant2().isPaired());
            }
        }
        assertEquals(participantIds.size(), (systemApplication.getPairs().size() - 73) * 2); // Jeder Teilnehmer kommt nur einmal in einem Paar vor

        // 3. Überprüft, dass jedes Paar eine Küche hat
        for (Pair pair : systemApplication.getPairs()) {
            assertNotNull(pair.getKitchen());
            assertTrue(pair.getParticipant1().isKitchenOwner() || pair.getParticipant2().isKitchenOwner());
        }

        // 4. Überprüft, dass jeder Teilnehmer in system.getSuccessors() nicht gepaart ist und isSuccessor() true ist
        for (Participant participant : systemApplication.getSuccessors()) {
            assertFalse(participant.isPaired());
        }

        // 5. Überprüft, dass jedes Paar in system.getSuccessorPairs() gepaart ist und isSuccessor() true ist
        for (Pair pair : systemApplication.getSuccessorPairs()) {
            assertTrue(pair.getParticipant1().isPaired());
            assertTrue(pair.getParticipant2().isPaired());
        }
    }

    //---------------------------------------------------------------------------------------------------------------------------------------------------
    //--------------------------------------------------- checkKitchenStatus ----------------------------------------------------------------------------
    /**
     * Testet die Methode checkKitchenStatus, um die Küchenstatuswerte Reihenfolge zu überprüfen.
     */
    @Test
    void createPairs() {

        for(Pair pair : systemApplication.getPairs()) {
            System.out.println(pair.getParticipant1().getKitchenStatus().getValue() + " " + pair.getParticipant2().getKitchenStatus().getValue());
        }
        String[][] expectedOrder = {
                {"yes", "no"},
                {"yes", "maybe"},
                {"yes", "yes"},
                {"maybe", "no"},
                {"maybe", "maybe"},
        }; // Erwartete Reihenfolge der Küchenstatuswerte

        List<Pair> pairs = systemApplication.getPairs(); // Liste der erstellten Paare

        int expectedIndex = 0;

        for (Pair pair : pairs) {
            String status1 = pair.getParticipant1().getKitchenStatus().getValue(); // Küchenstatuswert des ersten Teilnehmers
            String status2 = pair.getParticipant2().getKitchenStatus().getValue(); // Küchenstatuswert des zweiten Teilnehmers

            boolean matchFound = false; // Überprüft, ob die Reihenfolge der Küchenstatuswerte korrekt ist
            for (int i = expectedIndex; i < expectedOrder.length; i++) {
                if ((status1.equals(expectedOrder[i][0]) && status2.equals(expectedOrder[i][1])) ||
                        (status1.equals(expectedOrder[i][1]) && status2.equals(expectedOrder[i][0]))) {
                    matchFound = true;
                    expectedIndex = i;
                    break;
                }
            }
            assertTrue(matchFound);
        }
    }

    //---------------------------------------------------------------------------------------------------------------------------------------------------
    //--------------------------------------------------- check WG-Teilnehmer entfernen -------------------------------------------------------------------
    /**
     * Testet das Entfernen der WG-Teilnehmer.
     */
    @Test
    void removeWGParticipants() {
        List<Participant> participants = systemApplication.getParticipants();
        assertEquals(160, participants.size(), "Die Anzahl der Teilnehmer sollte 160 sein"); // Überprüft, ob die richtige Anzahl von Teilnehmern aus der CSV-Datei gelesen wird

        // Überprüft, ob bestimmte WG-Teilnehmer nicht in der Liste sind
        for (Participant participant : participants) {
            if (participant.getId().equals("15599811-d09a-45ae-b42e-33c63117b39c") ||
                    participant.getId().equals("188c4348e9d-9d58-4552-83f5-18e73703a62c") ||
                    participant.getId().equals("1025b523578-f280-4c56-a812-1ea903462e2f") ||
                    participant.getId().equals("111677a9945-9ede-47bd-b54f-78b2292f2557")) {
                throw new RuntimeException("WG-Teilnehmer sollten nicht in der Liste sein");
            }
        }

        // Überprüft, ob die WG-Teilnehmer aus der Liste entfernt wurden (maximal 3 Teilnehmer pro Küche)
        Map<Kitchen, Long> kitchenCounts = participants.stream() // Gruppieren nach Küche und zählen die Anzahl der Teilnehmer pro Küche
                .filter(p -> p.getKitchen() != null) // Filtert die Teilnehmer, die eine Küche haben
                .collect(Collectors.groupingBy(Participant::getKitchen, Collectors.counting())); // Gruppieren nach Küche und zählen die Anzahl der Teilnehmer pro Küche (maximal 3 Teilnehmer pro Küche)

        kitchenCounts.values().forEach(count -> assertTrue(count <= 3)); // Überprüft, ob die Anzahl der Teilnehmer pro Küche maximal 3 ist
    }

    //---------------------------------------------------------------------------------------------------------------------------------------------------
}

