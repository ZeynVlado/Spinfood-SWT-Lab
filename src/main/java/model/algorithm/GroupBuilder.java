package model.algorithm;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import model.calculation.HaversineDistanceCalculator;
import controller.SystemApplication;
import model.*;
import model.calculation.Metrics;

import java.util.*;

/**
 * Diese Klasse baut Gruppen aus den vorhandenen Paaren.
 */
public class GroupBuilder {

    /**
     * Das System, für das Gruppen erstellt werden sollen.
     */
    private final SystemApplication system;
    private final CriteriaChecker criteriaChecker;

    /**
     * Erstellt einen neuen Gruppenbauer.
     *
     * @param system Das System, für das Gruppen erstellt werden sollen.
     */
    public GroupBuilder(SystemApplication system) {
        this.system = system;
        this.criteriaChecker = new CriteriaChecker(system);
    }

    /**
     * Initialisiert und erstellt die Gruppenbildung in mehreren Runden.
     * Dieser Prozess teilt die Paare in Hauptpaare und Nachrückerpaare,
     * erstellt Gruppen in drei Runden und prüft deren Gültigkeit.
     * Bei Misserfolg wird der Prozess rekursiv neu gestartet.
     */
    public void buildGroups() {
        List<Pair> successorPairs = system.getPairs().subList(Metrics.findLargestDivisibleByNine(system.getPairs().size()), system.getPairs().size());
        system.getSuccessorPairs().addAll(successorPairs);
        system.getPairs().subList(Metrics.findLargestDivisibleByNine(system.getPairs().size()), system.getPairs().size()).clear();
        createAndCheckGroups(system.getPairs(), 1, system.getGroupRound1());
        createAndCheckGroups(getPairsFromGroups(system.getGroupRound1()), 2, system.getGroupRound2());

        boolean finalCheck = createAndCheckGroups(getPairsFromGroups(system.getGroupRound2()), 3, system.getGroupRound3());

        if (!finalCheck) {
            for (Pair pair : system.getPairs()) {
                pair.getPairProcessingData().getMetPairs().clear();
                pair.getPairProcessingData().setCooked(false);
                pair.getPairProcessingData().setCooking(false);
            }
            system.getGroupRound3().clear();
            system.getGroupRound2().clear();
            system.getGroupRound1().clear();
            buildGroups();
            return;
        }

        HaversineDistanceCalculator.calculatePathLengthRound1(system.getGroupRound1());
        HaversineDistanceCalculator.calculatePathLengthRound2(system.getGroupRound2(), system.getGroupRound1());
        HaversineDistanceCalculator.calculatePathLengthRound3(system.getGroupRound3(), system.getGroupRound2(), system.getParty());

        system.getGroups().addAll(system.getGroupRound1());
        system.getGroups().addAll(system.getGroupRound2());
        system.getGroups().addAll(system.getGroupRound3());

        system.getGroupPairs().addAll(getPairsFromGroups(system.getGroups()));
        setGroupId();
        saveGroupIdForPairs();
        addSuccessorPair();
    }

    /**
     * Erstellt und überprüft Gruppen für eine bestimmte Runde aus einer Liste von Paaren.
     * Die Methode wiederholt den Prozess der Gruppenbildung, bis die Bedingungen für die
     * Gruppen erfüllt sind oder eine maximale Anzahl von Versuchen in Runde 3 erreicht ist.
     *
     * @param inputPairs Die Liste der Paare, die in Gruppen eingeteilt werden sollen.
     * @param round Die aktuelle Runde der Gruppenbildung (1, 2 oder 3).
     * @param groupRound Die Liste der Gruppen für die aktuelle Runde.
     * @return true, wenn die Gruppenbildung erfolgreich war, false, wenn die maximale Anzahl
     *         von Versuchen in Runde 3 überschritten wurde.
     */
    public boolean createAndCheckGroups(List<Pair> inputPairs, int round, List<Group> groupRound) {
        boolean check = false;
        List<Pair> pairs = new ArrayList<>();
        int counter = 0;

        while (!check) {
            pairs = createGroups(inputPairs, round);
            if ((round == 1 && groupRound.size() % 3 != 0) || (round > 1 && pairs.size() != inputPairs.size())) {
                for (Group group : groupRound) {
                    group.getGroup().getFirst().getPairProcessingData().setCooked(false);
                    group.getGroup().getFirst().getPairProcessingData().setCooking(false);
                }
                for (Pair pair : pairs) {
                    pair.getPairProcessingData().getMetPairs().removeLast();
                    pair.getPairProcessingData().getMetPairs().removeLast();
                }
                groupRound.clear();
                if (round == 3 && ++counter > 50) {
                    return false;
                }
            } else {
                check = true;
            }
        }
        return true;
    }

    /**
     * Speichert die Gruppen-IDs für Paare in den entsprechenden Runden.
     */
    public void saveGroupIdForPairs() {
        for (Pair pair : system.getGroupPairs()) {
            setPairGroupIdRound(pair, 1);
        }
        for (Pair pair : system.getGroupPairs()) {
            setPairGroupIdRound(pair, 2);
        }
        for (Pair pair : system.getGroupPairs()) {
            setPairGroupIdRound(pair, 3);
        }
    }

    /**
     * Setzt die Gruppen-ID für ein Paar in einer bestimmten Runde.
     *
     * @param pair  Das Paar, für das die Gruppen-ID gesetzt werden soll.
     * @param round Die Runde, in der das Paar platziert wurde.
     */
    public void setPairGroupIdRound(Pair pair, int round) {
        List<Group> groups;
        if (round == 1) {
            groups = system.getGroupRound1();
        } else if (round == 2) {
            groups = system.getGroupRound2();
        } else {
            groups = system.getGroupRound3();
        }

        for (Group group : groups) {
            if (group.containsPair(pair)) {
                if (group.getGroup().get(0).getPairId() == pair.getPairId()) {
                    if (round == 1) {
                        pair.getPairProcessingData().setGroupIdRound1(group.getGroupId());
                        pair.getPairProcessingData().setGroupIdChefRound(1);
                        break;
                    } else if (round == 2) {
                        pair.getPairProcessingData().setGroupIdRound2(group.getGroupId());
                        pair.getPairProcessingData().setGroupIdChefRound(2);
                        break;
                    } else if (round == 3) {
                        pair.getPairProcessingData().setGroupIdRound3(group.getGroupId());
                        pair.getPairProcessingData().setGroupIdChefRound(3);
                        break;
                    }
                } else {
                    if (round == 1) {
                        pair.getPairProcessingData().setGroupIdRound1(group.getGroupId());
                        break;
                    } else if (round == 2) {
                        pair.getPairProcessingData().setGroupIdRound2(group.getGroupId());
                        break;
                    } else {
                        pair.getPairProcessingData().setGroupIdRound3(group.getGroupId());
                        break;
                    }
                }
            }
        }
    }

    /**
     * Fügt den Nachfolger-Paaren hinzu, die nicht in einer Gruppe platziert wurden.
     */
    public void addSuccessorPair() {
        for (int i = 0; i < system.getPairs().size(); i++) {

            if (!isInGroupList(system.getPairs().get(i))) {
                system.getSuccessorPairsGroup().add(system.getPairs().get(i));
            }
        }
        system.getSuccessorPairs().addAll(system.getSuccessorPairsGroup());
    }

    /**
     * Überprüft, ob ein Paar in einer Gruppe platziert wurde.
     *
     * @param pair Das zu überprüfende Paar.
     * @return true, wenn das Paar in einer Gruppe platziert wurde, sonst false.
     */
    public boolean isInGroupList(Pair pair) {
        for (Group group : system.getGroupRound1()) {
            if (group.containsPair(pair)) return true;
        }
        return false;
    }

    /**
     * Erstellt Gruppen aus einer Liste von Paaren für eine bestimmte Runde.
     *
     * @param pairs Die Paare, aus denen die Gruppen erstellt werden sollen.
     * @param round Die Runde, für die die Gruppen erstellt werden sollen.
     * @return Eine Liste von Paaren, die in den Gruppen platziert wurden.
     */
    public List<Pair> createGroups(List<Pair> pairs, int round) {
        setCookers(pairs, round);

        boolean[] visited = new boolean[pairs.size()];
        for (int i = 0; i < pairs.size(); i++) {

            if (visited[i] || !pairs.get(i).getPairProcessingData().isCooking()) continue;
            Group group = new Group();
            Pair chefPair = pairs.get(i);
            group.getGroup().add(chefPair);
            Multimap<Double, Pair> distanceBetweenPairs = calculateDistanceBetweenPairs(pairs, chefPair);
            List<Double> sortedDistances = new ArrayList<>(distanceBetweenPairs.keySet());
            Collections.sort(sortedDistances);
            visited[i] = true;

            for (Double distance : sortedDistances) {

                Collection<Pair> pairsInSameDistance = distanceBetweenPairs.get(distance);
                for (Pair potentialPair : pairsInSameDistance) {

                    int j = pairs.indexOf(potentialPair);
                    if (visited[j] || pairs.get(j).getPairProcessingData().isCooking() || isInMetList(group, potentialPair)) continue;

                    double distanceBetweenChefAndPotentialPair = HaversineDistanceCalculator.calculateDistanceBetweenKitchens(
                            chefPair, potentialPair);
                    if (distanceBetweenChefAndPotentialPair == 0) continue;
                    boolean check = criteriaChecker.checkCriteriaConformanceGroup(chefPair, potentialPair, group);

                    if (check && group.getGroup().size() < 3) {
                        addToMetList(group, potentialPair);
                        visited[j] = true;
                        group.getGroup().add(potentialPair);
                    }

                }

            }
            if (group.getGroup().size() == 3) {
                if (round == 1) {
                    group.setAgeSexFood();
                    system.getGroupRound1().add(group);
                } else if (round == 2) {
                    group.setAgeSexFood();
                    system.getGroupRound2().add(group);
                } else {
                    group.setAgeSexFood();
                    system.getGroupRound3().add(group);
                }
            }
            if (group.getGroup().size() < 3){
                for (Pair pair : group.getGroup()) {
                    visited[pairs.indexOf(pair)] = false;
                }
                clearUnCompleteGroupData(group);
            }
        }
        if (round == 1) {
            resetPairsCookingStatus(system.getGroupRound1());
            return getPairsFromGroups(system.getGroupRound1());
        } else if (round == 2) {
            resetPairsCookingStatus(system.getGroupRound2());
            return getPairsFromGroups(system.getGroupRound2());
        } else if (round == 3) {
            resetPairsCookingStatus(system.getGroupRound3());
            return getPairsFromGroups(system.getGroupRound3());
        }
        return null;
    }

    /**
     * Setzt die Gruppen-ID für jede Gruppe im System.
     */
    public void setGroupId() {
        int counter = 0;
        for (Group group : system.getGroups()) {
            group.setGroupId(counter);
            counter++;
        }
    }

    /**
     * Überprüft, ob ein bestimmtes Paar bereits in der Met-Liste einer Gruppe enthalten ist.
     *
     * @param group Die Gruppe, deren Met-Liste überprüft wird.
     * @param potentialPair Das potenzielle Paar, das überprüft werden soll.
     * @return true, wenn das Paar in der Met-Liste enthalten ist, sonst false.
     */
    public boolean isInMetList(Group group, Pair potentialPair) {
        for (Pair pair : group.getGroup()) {
            if (pair.getPairProcessingData().getMetPairs().contains(potentialPair.getPairId())) return true;
        }
        return false;
    }

    /**
     * Fügt ein Paar zur Met-Liste einer Gruppe hinzu und aktualisiert die Met-Liste des potenziellen Paares.
     *
     * @param group Die Gruppe, zu der das Paar hinzugefügt wird.
     * @param potentialPair Das potenzielle Paar, das zur Met-Liste hinzugefügt wird.
     */
    public void addToMetList(Group group, Pair potentialPair) {
        for (Pair pair : group.getGroup()) {
            pair.getPairProcessingData().getMetPairs().add(potentialPair.getPairId());
            potentialPair.getPairProcessingData().getMetPairs().add(pair.getPairId());

        }
    }

    /**
     * Setzt die Kochpaare für eine bestimmte Runde.
     * In Runde 3 wird das Paar mit der kürzeren Distanz zur Party-Küche zum Kochpaar ernannt.
     *
     * @param pairs Die Liste der Paare, aus denen die Kochpaare ausgewählt werden.
     * @param round Die aktuelle Runde (1, 2 oder 3).
     */
    public void setCookers(List<Pair> pairs, int round) {
        int counter = pairs.size() / 3;
        int temp = 0;

        Random random = new Random();
        while (temp < counter) {
            int index = random.nextInt(pairs.size());
            if (!pairs.get(index).getPairProcessingData().hasCooked()) {
                if (round == 3) {
                    if (pairs.get(index).getParticipant1().isKitchenOwner()
                            && pairs.get(index).getParticipant2().isKitchenOwner()) {
                        double distanceToAp1 = HaversineDistanceCalculator.calculateDistance(pairs.get(index).getParticipant1().getKitchen().longitude(),
                                pairs.get(index).getParticipant1().getKitchen().longitude(), system.getParty().partyLongitude(),
                                system.getParty().partyLatitude());
                        double distanceToAp2 = HaversineDistanceCalculator.calculateDistance(pairs.get(index).getParticipant2().getKitchen().longitude(),
                                pairs.get(index).getParticipant1().getKitchen().longitude(), system.getParty().partyLongitude(),
                                system.getParty().partyLatitude());
                        if (distanceToAp1 > distanceToAp2) {
                            pairs.get(index).setKitchenProvider(2);
                        } else pairs.get(index).setKitchenProvider(1);
                    }
                }
                pairs.get(index).getPairProcessingData().setCooked(true);
                pairs.get(index).getPairProcessingData().setCooking(true);
                temp++;
            }
        }
    }

    /**
     * Extrahiert alle Paare aus einer Liste von Gruppen.
     *
     * @param groups Die Liste von Gruppen, aus denen die Paare extrahiert werden sollen.
     * @return Eine Liste aller Paare aus den angegebenen Gruppen.
     */
    public List<Pair> getPairsFromGroups(List<Group> groups) {
        List<Pair> pairs = new ArrayList<>();
        for (Group group : groups) {
            pairs.addAll(group.getGroup());
        }
        return pairs;
    }

    /**
     * Setzt den Kochstatus aller Paare in den angegebenen Gruppen zurück.
     *
     * @param groups Die Liste von Gruppen, deren Kochstatus zurückgesetzt werden soll.
     */
    public void resetPairsCookingStatus(List<Group> groups) {
        for (Group group : groups) {
            group.getGroup().get(0).getPairProcessingData().setCooking(false);
        }
    }

    /**
     * Löscht alle unvollständigen Daten aus einer Gruppe.
     *
     * @param group Die Gruppe, aus der die unvollständigen Daten gelöscht werden sollen.
     */
    public void clearUnCompleteGroupData(Group group) {
        group.getGroup().get(0).getPairProcessingData().setCooked(false);
        group.getGroup().get(0).getPairProcessingData().setCooking(false);
        if (group.getGroup().size() > 1) {
            for (Pair pair : group.getGroup()) {
                pair.getPairProcessingData().getMetPairs().removeLast();

            }
        }

    }

    /**
     * Berechnet die Entfernung zwischen einem Paar und allen anderen Paaren in einer Liste.
     *
     * @param pairs Die Liste von Paaren, zwischen denen die Entfernungen berechnet werden sollen.
     * @param pair  Das Paar, zu dem die Entfernungen berechnet werden sollen.
     * @return Eine Multimap, die die Entfernungen zu jedem Paar in der Liste enthält.
     */
    public Multimap<Double, Pair> calculateDistanceBetweenPairs(List<Pair> pairs, Pair pair) {
        Multimap<Double, Pair> distancesToPair = ArrayListMultimap.create();
        for (Pair value : pairs) {
            distancesToPair.put(HaversineDistanceCalculator.calculateDistanceBetweenKitchens(pair, value), value);
        }
        return distancesToPair;
    }
}