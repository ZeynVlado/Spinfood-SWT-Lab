package model.algorithm;

import com.google.common.collect.Multimap;
import model.calculation.HaversineDistanceCalculator;
import controller.SystemApplication;
import model.Criteria;
import model.Group;
import model.Pair;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class GroupBuilderTest {

    SystemApplication systemApplication;
    GroupBuilder groupBuilder;

    Pair pairGender0Age0Vegan;
    Pair pairGender0Age1Vegan;
    Pair pairGender5Age0Vegan;
    Pair pairGender5Age2Vegan;
    Pair pairGender5Age1Vegan;
    Pair pairGender0Age0Veggie;
    Pair pairGender0Age1Veggie;
    Pair pairGender5Age0Veggie;
    Pair pairGender5Age1Veggie;
    Pair pairGender5Age2Veggie;
    Pair pairGender0Age0Meat;
    Pair pairGender0Age1Meat;
    Pair pairGender5Age0Meat;
    Pair pairGender5Age1Meat;
    Pair pairGender5Age2Meat;
    Pair pairGender0Age2Meat;

    /**
     * Setzt das Testumfeld vor jedem Test neu auf.
     */
    @BeforeEach
    void setUp() {
        // Initialisiert die SystemApplication mit bestimmten Kriterien
        initializeSystemApplication(Criteria.MINIMIZE_AGE_DIFFERENCE, Criteria.MINIMIZE_SEX_DIVERSITY, Criteria.MINIMIZE_PREFERENCE_DEVIATION);

        /**
         * Vegan
         */
        pairGender0Age0Vegan = systemApplication.getPairs().get(5);
        pairGender0Age1Vegan = systemApplication.getPairs().get(0);
        pairGender5Age0Vegan = systemApplication.getPairs().get(4);
        pairGender5Age1Vegan = systemApplication.getPairs().get(18);
        pairGender5Age2Vegan = systemApplication.getPairs().get(14);

        /**
         * Veggie
         */
        pairGender0Age0Veggie = systemApplication.getPairs().get(3);
        pairGender0Age1Veggie = systemApplication.getPairs().get(2);
        pairGender5Age0Veggie = systemApplication.getPairs().get(8);
        pairGender5Age1Veggie = systemApplication.getPairs().get(1);
        pairGender5Age2Veggie = systemApplication.getPairs().get(139);

        /**
         * Meat
         */
        pairGender0Age0Meat = systemApplication.getPairs().get(12);
        pairGender0Age1Meat = systemApplication.getPairs().get(27);
        pairGender0Age2Meat = systemApplication.getPairs().get(57);

        pairGender5Age0Meat = systemApplication.getPairs().get(10);
        pairGender5Age1Meat = systemApplication.getPairs().get(6);
        pairGender5Age2Meat = systemApplication.getPairs().get(20);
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
                    Criteria.ZERO_SUCCESSORS
            );
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Überprüft, ob jedes Paar in der ersten Runde genau einmal in einer Gruppe vorkommt.
     *
     * @return true, wenn jedes Paar genau einmal vorkommt, ansonsten false.
     */
    public boolean check1() {
        GroupBuilder groupBuilder = new GroupBuilder(systemApplication);
        Map<Integer, Integer> pairCounter = new HashMap<>();
        for (Pair pair : groupBuilder.getPairsFromGroups(systemApplication.getGroupRound1())) {
            int pairId = pair.getPairId();
            pairCounter.put(pairId, pairCounter.getOrDefault(pair.getPairId(), 0) + 1);
        }
        for (int count : pairCounter.values()) {
            if (count != 1) {
                return false;
            }
        }
        return true;
    }

    /**
     * Überprüft, ob jedes Paar in der zweiten Runde genau einmal in einer Gruppe vorkommt.
     *
     * @return true, wenn jedes Paar genau einmal vorkommt, ansonsten false.
     */
    public boolean check2() {
        GroupBuilder groupBuilder = new GroupBuilder(systemApplication);
        Map<Integer, Integer> pairCounter = new HashMap<>();
        for (Pair pair : groupBuilder.getPairsFromGroups(systemApplication.getGroupRound2())) {
            int pairId = pair.getPairId();
            pairCounter.put(pairId, pairCounter.getOrDefault(pair.getPairId(), 0) + 1);
        }
        for (int count : pairCounter.values()) {
            if (count != 1) {
                return false;
            }
        }
        return true;
    }

    /**
     * Überprüft, ob jedes Paar in der dritten Runde genau einmal in einer Gruppe vorkommt.
     *
     * @return true, wenn jedes Paar genau einmal vorkommt, ansonsten false.
     */
    public boolean check3() {
        GroupBuilder groupBuilder = new GroupBuilder(systemApplication);
        Map<Integer, Integer> pairCounter = new HashMap<>();
        for (Pair pair : groupBuilder.getPairsFromGroups(systemApplication.getGroupRound3())) {
            int pairId = pair.getPairId();
            pairCounter.put(pairId, pairCounter.getOrDefault(pair.getPairId(), 0) + 1);
        }
        for (int count : pairCounter.values()) {
            if (count != 1) {
                return false;
            }
        }
        return true;
    }


    /**
     * Überprüft, ob sich Pairs schonmal getroffen haben.
     */
    @Test
    void isInMetList() {
        groupBuilder = new GroupBuilder(systemApplication);
        systemApplication.buildGroups();
        Set<Integer> pairIds = new HashSet<>();
        List<Pair> pairs = new ArrayList<>();
        for (Group group : systemApplication.getGroupRound3()) {

            for (Pair pair : group.getGroup()) {
                pairs.add(pair);
                pairIds.add(pair.getPairId());
            }
        }
        for (Pair pair : pairs) {
            List<Integer> metPairIds = new ArrayList<>(pair.getPairProcessingData().getMetPairs());
            Set<Integer> metPairsSet = new HashSet<>(metPairIds);
            assertEquals(metPairIds.size(), metPairsSet.size());
        }
    }

    /**
     * Testet, ob Paare korrekt zur Met-Liste einer Gruppe hinzugefügt werden.
     */
    @Test
    void addToMetList() {
        Group group = new Group();
        pairGender5Age2Veggie.getPairProcessingData().getMetPairs().add(pairGender0Age0Vegan.getPairId());
        pairGender0Age0Vegan.getPairProcessingData().getMetPairs().add(pairGender5Age2Veggie.getPairId());
        group.getGroup().add(pairGender5Age2Veggie);
        group.getGroup().add(pairGender0Age0Vegan);
        group.getGroup().add(systemApplication.getPairs().get(2));
        GroupBuilder groupBuilder = new GroupBuilder(systemApplication);
        groupBuilder.addToMetList(group, pairGender5Age1Meat);
        assertFalse(groupBuilder.isInMetList(group, pairGender5Age0Vegan));
        assertTrue(groupBuilder.isInMetList(group, pairGender5Age1Meat));
    }

    /**
     * Testet, ob die richtigen Paare als Köche festgelegt werden.
     */
    @Test
    void setCookers() {
        GroupBuilder groupBuilder = new GroupBuilder(systemApplication);
        // Sicherstellen, dass alle Paare korrekt initialisiert wurden
        assertEquals(147, systemApplication.getPairs().size());
        // Ausführen der Methode
        groupBuilder.setCookers(systemApplication.getPairs(), 3);

        // Überprüfen, ob die Methode korrekt funktioniert
        int cookedCount = 0;
        for (Pair pair : systemApplication.getPairs()) {
            if (pair.getPairProcessingData().hasCooked()) {
                cookedCount++;
                assertTrue(pair.getPairProcessingData().isCooking());
            }
        }
        // Überprüfen, ob die richtige Anzahl an Paaren auf "gekocht" gesetzt wurde
        assertEquals(systemApplication.getPairs().size() / 3, cookedCount);

    }

    /**
     * Testet, ob unvollständige Gruppendaten korrekt gelöscht werden.
     */
    @Test
    void clearUnCompleteGroupData() {
        Group group = new Group();
        pairGender0Age0Meat.getPairProcessingData().getMetPairs().add(pairGender0Age1Vegan.getPairId());
        pairGender0Age1Vegan.getPairProcessingData().getMetPairs().add(pairGender0Age0Meat.getPairId());
        pairGender0Age0Meat.getPairProcessingData().setCooked(true);
        pairGender0Age0Meat.getPairProcessingData().setCooking(true);
        pairGender0Age1Vegan.getPairProcessingData().setCooked(true);
        group.getGroup().add(pairGender0Age0Meat);
        group.getGroup().add(pairGender0Age1Vegan);
        GroupBuilder groupBuilder = new GroupBuilder(systemApplication);
        groupBuilder.clearUnCompleteGroupData(group);
        assertFalse(pairGender0Age0Meat.getPairProcessingData().hasCooked());
        assertFalse(pairGender0Age0Meat.getPairProcessingData().isCooking());
        assertTrue(pairGender0Age1Vegan.getPairProcessingData().hasCooked());
        assertEquals(0, pairGender0Age0Meat.getPairProcessingData().getMetPairs().size());
        assertEquals(0, pairGender0Age1Vegan.getPairProcessingData().getMetPairs().size());
    }

    /**
     * Testet die Berechnung der Distanz zwischen Paaren.
     */
    @Test
    void calculateDistanceBetweenPairs() {
        GroupBuilder groupBuilder = new GroupBuilder(systemApplication);
        List<Pair> pairs = new ArrayList<>();
        pairGender0Age0Meat.getKitchen().longitude();
        pairGender0Age0Meat.getKitchen().latitude();
        pairGender0Age1Meat.getKitchen().longitude();
        pairGender0Age1Meat.getKitchen().latitude();
        pairGender5Age0Meat.getKitchen().longitude();
        pairGender5Age0Meat.getKitchen().latitude();

        //Falsches Paar zum Testen
        pairGender0Age1Vegan.getKitchen().longitude();
        pairGender0Age1Vegan.getKitchen().latitude();

        pairs.add(pairGender0Age0Meat);
        pairs.add(pairGender0Age1Meat);

        //Berechne die Distanzen von pairGender0Age0Meat, pairGender0Age1Meat, pairGender5Age0Meat
        Multimap<Double, Pair> distancesToPair = groupBuilder.calculateDistanceBetweenPairs(pairs, pairGender5Age0Meat);

        //Überprüfe die berechneten Distanzen und die Zuordnung der Paare
        double distanceToPair2 = HaversineDistanceCalculator.calculateDistanceBetweenKitchens(pairGender5Age0Meat, pairGender0Age0Meat);
        double distanceToPair3 = HaversineDistanceCalculator.calculateDistanceBetweenKitchens(pairGender5Age0Meat, pairGender0Age1Meat);
        double distanceToPair4 = HaversineDistanceCalculator.calculateDistanceBetweenKitchens(pairGender5Age0Meat, pairGender0Age1Vegan);

        // Überprüfe, ob die berechneten Distanzen als Schlüssel in der Multimap vorhanden sind
        assertTrue(distancesToPair.containsKey(distanceToPair2));
        assertTrue(distancesToPair.containsKey(distanceToPair3));

        // Überprüfe, ob die entsprechenden Paare in den Sammlungen der Multimap enthalten sind
        assertTrue(distancesToPair.get(distanceToPair2).contains(pairGender0Age0Meat));
        assertTrue(distancesToPair.get(distanceToPair3).contains(pairGender0Age1Meat));

        // Überprüfe, dass das falsche Paar nicht enthalten ist
        assertFalse(distancesToPair.containsKey(distanceToPair4));
        assertFalse(distancesToPair.get(distanceToPair2).contains(pairGender0Age1Vegan));
        assertFalse(distancesToPair.get(distanceToPair3).contains(pairGender0Age1Vegan));
    }

    /**
     * Testet die Zuordnung der Gruppen-ID für Paare in verschiedenen Runden.
     */
    @Test
    void setPairGroupIdRound() {
        GroupBuilder groupBuilder = new GroupBuilder(systemApplication);
        Group group = new Group();
        Group group2 = new Group();
        Group group3 = new Group();

        pairGender5Age2Veggie.getPairProcessingData().getMetPairs().add(pairGender0Age0Vegan.getPairId());
        pairGender0Age0Vegan.getPairProcessingData().getMetPairs().add(pairGender5Age2Veggie.getPairId());
        pairGender0Age0Vegan.getPairProcessingData().getMetPairs().add(pairGender0Age0Meat.getPairId());
        pairGender0Age0Meat.getPairProcessingData().getMetPairs().add(pairGender0Age0Vegan.getPairId());

        group.getGroup().add(pairGender5Age2Veggie);
        group.getGroup().add(pairGender0Age0Vegan);
        group.getGroup().add(pairGender0Age0Meat);

        group2.getGroup().add(pairGender0Age0Vegan);
        group2.getGroup().add(pairGender5Age2Veggie);
        group2.getGroup().add(pairGender0Age0Meat);

        group3.getGroup().add(pairGender0Age0Meat);
        group3.getGroup().add(pairGender5Age2Veggie);
        group3.getGroup().add(pairGender0Age0Vegan);

        group.setGroupId(1);
        group2.setGroupId(2);
        group3.setGroupId(3);

        List<Group> groups = new ArrayList<>();
        List<Group> groups2 = new ArrayList<>();
        List<Group> groups3 = new ArrayList<>();
        groups.add(group);
        groups2.add(group2);
        groups3.add(group3);

        systemApplication.getPairs().add(pairGender5Age2Veggie);
        systemApplication.getPairs().add(pairGender0Age0Vegan);
        systemApplication.getPairs().add(pairGender0Age0Meat);

        systemApplication.getGroupRound1().addAll(groups);
        systemApplication.getGroupRound2().addAll(groups2);
        systemApplication.getGroupRound3().addAll(groups3);

        // Aufruf der zu testenden Methode
        groupBuilder.setPairGroupIdRound(pairGender0Age0Vegan, 1);

        // Überprüfungen
        assertEquals(1, pairGender0Age0Vegan.getPairProcessingData().getGroupIdRound1(), "Group ID for Round 1 should be 1");
        assertEquals(-1, pairGender0Age0Vegan.getPairProcessingData().getGroupIdChefRound(), "Chef Group ID for Round -1 should be -1");

        // Wiederholen des Tests für ein anderes Paar
        groupBuilder.setPairGroupIdRound(pairGender5Age2Veggie, 1);
        assertEquals(1, pairGender5Age2Veggie.getPairProcessingData().getGroupIdRound1(), "Group ID for Round 1 should be 1");
        assertEquals(1, pairGender5Age2Veggie.getPairProcessingData().getGroupIdChefRound(), "Chef Group ID for Round 1 should be 1");

        //Wiederholen des Tests für das dritte Paar
        groupBuilder.setPairGroupIdRound(pairGender0Age0Meat, 1);
        assertEquals(1, pairGender0Age0Meat.getPairProcessingData().getGroupIdRound1(), "Group ID for Round 1 should be 1");
        assertEquals(-1, pairGender0Age0Meat.getPairProcessingData().getGroupIdChefRound(), "Chef Group ID for Round -1 should be -1");

        //Aufruf der zweiten runde
        groupBuilder.setPairGroupIdRound(pairGender0Age0Vegan, 2);
        assertEquals(2, pairGender0Age0Vegan.getPairProcessingData().getGroupIdRound2(), "Group ID for Round 2 should be 2");
        assertEquals(2, pairGender0Age0Vegan.getPairProcessingData().getGroupIdChefRound(), "Chef Group ID for Round 2 should be 2");

        groupBuilder.setPairGroupIdRound(pairGender5Age2Veggie, 2);
        assertEquals(2, pairGender5Age2Veggie.getPairProcessingData().getGroupIdRound2(), "Group ID for Round 2 should be 2");
        assertEquals(1, pairGender5Age2Veggie.getPairProcessingData().getGroupIdChefRound(), "Chef Group ID for Round 2 should be 1");

        groupBuilder.setPairGroupIdRound(pairGender0Age0Meat, 2);
        assertEquals(2, pairGender0Age0Meat.getPairProcessingData().getGroupIdRound2(), "Group ID for Round 2 should be 2");
        assertEquals(-1, pairGender0Age0Meat.getPairProcessingData().getGroupIdChefRound(), "Chef Group ID for Round 2 should be -1");

        //Aufruf der dritten runde
        groupBuilder.setPairGroupIdRound(pairGender0Age0Meat, 3);
        assertEquals(3, pairGender0Age0Meat.getPairProcessingData().getGroupIdRound3(), "Group ID for Round 3 should be 3");
        assertEquals(3, pairGender0Age0Meat.getPairProcessingData().getGroupIdChefRound(), "Chef Group ID for Round 3 should be 3");

        groupBuilder.setPairGroupIdRound(pairGender0Age0Vegan, 3);
        assertEquals(3, pairGender0Age0Vegan.getPairProcessingData().getGroupIdRound3(), "Group ID for Round 3 should be 3");
        assertEquals(2, pairGender0Age0Vegan.getPairProcessingData().getGroupIdChefRound(), "Chef Group ID for Round 3 should be 2");

        groupBuilder.setPairGroupIdRound(pairGender5Age2Veggie, 3);
        assertEquals(3, pairGender5Age2Veggie.getPairProcessingData().getGroupIdRound3(), "Group ID for Round 3 should be 3");
        assertEquals(1, pairGender5Age2Veggie.getPairProcessingData().getGroupIdChefRound(), "Chef Group ID for Round 3 should be 1");
    }


    /**
     * Überprüft, ob die Gruppen-Id richtig gesetzt wird.
     */
    @Test
    void setGroupId() {
        groupBuilder = new GroupBuilder(systemApplication);
        // Erstellen von Beispielgruppen und Hinzufügen zur Systemanwendung
        Group group1 = new Group();
        Group group2 = new Group();
        Group group3 = new Group();
        Group group4 = new Group();
        Group group5 = new Group();
        Group group6 = new Group();


        List<Group> groups = new ArrayList<>();
        groups.add(group1);
        groups.add(group2);
        groups.add(group3);
        groups.add(group4);
        groups.add(group5);
        groups.add(group6);

        systemApplication.setGroups(groups);

        // Ausführen der Methode
        groupBuilder.setGroupId();

        // Überprüfen, ob die Gruppen-IDs korrekt gesetzt wurden
        assertEquals(0, group1.getGroupId());
        assertEquals(1, group2.getGroupId());
        assertEquals(2, group3.getGroupId());
        assertEquals(3, group4.getGroupId());
        assertEquals(4, group5.getGroupId());
        assertEquals(5, group6.getGroupId());
    }

    /**
     * Testet, ob die Methode korrekt die Gruppen-IDs und die Chef-IDs
     * für die Paare in den verschiedenen Runden (Round 1, Round 2 und Round 3) setzt.
     */
    @Test
    void testSetPairGroupIdRound() {

        // Überprüfen der Paare in jeder Runde
        for (int round = 1; round <= 3; round++) {
            List<Group> groups;
            if (round == 1) {
                groups = systemApplication.getGroupRound1();
            } else if (round == 2) {
                groups = systemApplication.getGroupRound2();
            } else {
                groups = systemApplication.getGroupRound3();
            }

            for (Group group : groups) {
                for (Pair pair : group.getGroup()) {
                    groupBuilder.setPairGroupIdRound(pair, round);

                    if (round == 1) {
                        assertEquals(group.getGroupId(), pair.getPairProcessingData().getGroupIdRound1());
                        if (group.getGroup().get(0).getPairId() == pair.getPairId()) {
                            assertEquals(1, pair.getPairProcessingData().getGroupIdChefRound());
                        }
                    } else if (round == 2) {
                        assertEquals(group.getGroupId(), pair.getPairProcessingData().getGroupIdRound2());
                        if (group.getGroup().get(0).getPairId() == pair.getPairId()) {
                            assertEquals(2, pair.getPairProcessingData().getGroupIdChefRound());
                        }
                    } else {
                        assertEquals(group.getGroupId(), pair.getPairProcessingData().getGroupIdRound3());
                        if (group.getGroup().get(0).getPairId() == pair.getPairId()) {
                            assertEquals(3, pair.getPairProcessingData().getGroupIdChefRound());
                        }
                    }
                }
            }
        }
    }
}
