package model.calculation;

import model.Group;
import model.Pair;
import model.Party;

import java.util.List;

/**
 * Diese Klasse berechnet die Haversine-Distanz zwischen zwei Punkten auf der Erde.
 */
public class HaversineDistanceCalculator {

    /**
     * Der Radius der Erde in Kilometern (konstant), um die Haversine-Distanz zu berechnen.
     */
    private static final double EARTH_RADIUS = 6371.0;

    /**
     * Berechnet die Haversine-Distanz zwischen zwei Punkten, spezifiziert durch
     * ihre Längen- und Breitengrade.
     *
     * @param longitude1 Längengrad des ersten Punktes
     * @param latitude1  Breitengrad des ersten Punktes
     * @param longitude2 Längengrad des zweiten Punktes
     * @param latitude2  Breitengrad des zweiten Punktes
     * @return Die Entfernung zwischen den zwei Punkten in Kilometern
     */
    public static double calculateDistance(double longitude1, double latitude1, double longitude2, double latitude2) {
        // Konvertiere Breitengrade und Längengrade von Grad zu Radiant
        double lat1Rad = Math.toRadians(latitude1);
        double lat2Rad = Math.toRadians(latitude2);
        double deltaLatRad = Math.toRadians(latitude2 - latitude1);
        double deltaLonRad = Math.toRadians(longitude2 - longitude1);

        // Berechne die Haversine-Distanz
        double a = Math.sin(deltaLatRad / 2) * Math.sin(deltaLatRad / 2)
                + Math.cos(lat1Rad) * Math.cos(lat2Rad)
                * Math.sin(deltaLonRad / 2) * Math.sin(deltaLonRad / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        // Entfernung berechnen
        return EARTH_RADIUS * c;
    }

    /**
     * Berechnet die Distanz zwischen den Küchen zweier Paare.
     *
     * @param pair1 Das erste Paar
     * @param pair2 Das zweite Paar
     * @return Die Distanz zwischen den Küchen der beiden Paare
     */
    public static double calculateDistanceBetweenKitchens(Pair pair1, Pair pair2) {
        return calculateDistance(
                pair1.getKitchen().longitude(), pair1.getKitchen().latitude(),
                pair2.getKitchen().longitude(), pair2.getKitchen().latitude());
    }

    /**
     * Berechnet die Länge des Pfads für die erste Runde der Gruppen.
     *
     * @param groups die Liste der Gruppen
     */
    public static void calculatePathLengthRound1(List<Group> groups) {
        for (Group group : groups) {
            // Fügt eine Null zur Liste der Pfadlängen des Küchenchefs hinzu
            group.getGroup().get(0).getPairProcessingData().getPathLengthGroups().add(0.0);
            Pair chef = group.getGroup().get(0);
            Pair guest1 = group.getGroup().get(1);
            Pair guest2 = group.getGroup().get(2);
            // Berechnet die Pfadlängen zwischen dem Küchenchef und den Gästen
            guest1.getPairProcessingData().getPathLengthGroups().add(HaversineDistanceCalculator.calculateDistanceBetweenKitchens(chef, guest1));
            guest2.getPairProcessingData().getPathLengthGroups().add(HaversineDistanceCalculator.calculateDistanceBetweenKitchens(chef, guest2));

            // Berechnet die Gesamtlänge des Pfads für die Gruppe
            double pathLength = guest1.getPairProcessingData().getPathLengthGroups().get(0) + guest2.getPairProcessingData().getPathLengthGroups().get(0);
            group.setRouteLength(pathLength);
        }
    }

    /**
     * Berechnet die Länge des Pfads für die zweite Runde der Gruppen.
     *
     * @param groups die Liste der Gruppen
     * @param lastRound die Liste der Gruppen der letzten Runde
     */
    public static void calculatePathLengthRound2(List<Group> groups, List<Group> lastRound) {

        for (Group group : groups) {
            Pair chef = group.getGroup().get(0);
            Pair guest1 = group.getGroup().get(1);
            Pair guest2 = group.getGroup().get(2);
            // Berechnet die Pfadlänge des Küchenchefs
            double pathLengthChef = calculateDistancePredecessor(chef, lastRound, group.getGroup().get(0))
                    + chef.getPairProcessingData().getPathLengthGroups().get(0);
            chef.getPairProcessingData().getPathLengthGroups().add(pathLengthChef);
            // Berechnet die Pfadlänge des ersten Gasts
            double pathLengthGuest1 = calculateDistancePredecessor(guest1, lastRound, group.getGroup().get(0)) + guest1.getPairProcessingData().getPathLengthGroups().get(0);
            guest1.getPairProcessingData().getPathLengthGroups().add(pathLengthGuest1);
            // Berechnet die Pfadlänge des zweiten Gasts
            double pathLengthGuest2 = calculateDistancePredecessor(guest2, lastRound, group.getGroup().get(0)) + guest2.getPairProcessingData().getPathLengthGroups().get(0);
            guest2.getPairProcessingData().getPathLengthGroups().add(pathLengthGuest2);
            // Berechnet die Gesamtlänge des Pfads für die Gruppe
            double pathLengthGroup = chef.getPairProcessingData().getPathLengthGroups().get(1) + guest1.getPairProcessingData().getPathLengthGroups().get(1) + guest2.getPairProcessingData().getPathLengthGroups().get(1);
            group.setRouteLength(pathLengthGroup);
        }
    }

    /**
     * Berechnet die Länge des Pfads für die dritte Runde der Gruppen.
     *
     * @param groups die Liste der Gruppen
     * @param lastRound die Liste der Gruppen der letzten Runde
     * @param party die Party
     */
    public static void calculatePathLengthRound3(List<Group> groups, List<Group> lastRound, Party party) {
        for (Group group : groups) {
            Pair chef = group.getGroup().get(0);
            Pair guest1 = group.getGroup().get(1);
            Pair guest2 = group.getGroup().get(2);
            // Berechnet die Pfadlänge des Küchenchefs
            double pathLengthChef = calculateDistancePredecessor(chef, lastRound, group.getGroup().get(0))
                    + chef.getPairProcessingData().getPathLengthGroups().get(1);
            chef.getPairProcessingData().getPathLengthGroups().add(pathLengthChef);
            // Berechnet die Pfadlänge des ersten Gasts
            double pathLengthGuest1 = calculateDistancePredecessor(guest1, lastRound, group.getGroup().get(0)) + guest1.getPairProcessingData().getPathLengthGroups().get(1);
            guest1.getPairProcessingData().getPathLengthGroups().add(pathLengthGuest1);
            // Berechnet die Pfadlänge des zweiten Gasts
            double pathLengthGuest2 = calculateDistancePredecessor(guest2, lastRound, group.getGroup().get(0)) + guest2.getPairProcessingData().getPathLengthGroups().get(1);
            guest2.getPairProcessingData().getPathLengthGroups().add(pathLengthGuest2);
            // Berechnet die Gesamtlänge des Pfads für die Gruppe
            double pathLengthGroup = chef.getPairProcessingData().getPathLengthGroups().get(2) + guest1.getPairProcessingData().getPathLengthGroups().get(2) + guest2.getPairProcessingData().getPathLengthGroups().get(2);
            group.setRouteLength(pathLengthGroup);
        }
        calculateTotalLengthPairs(groups, party);
    }
    
    /**
     * Berechnet die Pfadlänge zwischen einem Paar und seinem Vorgänger.
     *
     * @param pair das Paar
     * @param groups die Liste der Gruppen
     * @param chef der Küchenchef des aktuellen Paares
     * @return die Pfadlänge zwischen dem Paar und seinem Vorgänger
     */
    public static double calculateDistancePredecessor(Pair pair, List<Group> groups, Pair chef) {
        double pathLength = 0;
        for (Group group : groups) {
            if (group.containsPair(pair)) {
                if (group.getGroup().get(0).getPairId() == pair.getPairId()) {
                    pathLength += HaversineDistanceCalculator.calculateDistanceBetweenKitchens(chef, pair);
                } else {
                    pathLength += HaversineDistanceCalculator.calculateDistanceBetweenKitchens(
                            chef, group.getGroup().get(0));
                }
            }
        }
        return pathLength;
    }

    /**
     * Berechnet die Gesamtlänge der Pfade für jedes Paar in den Gruppen.
     *
     * @param groups die Liste der Gruppen
     * @param party die Party
     */
    public static void calculateTotalLengthPairs(List<Group> groups, Party party) {
        for (Group group : groups) {
            for (Pair pair : group.getGroup()) {
                double totalLength = HaversineDistanceCalculator.calculateDistance(group.getGroup().get(0).getKitchen().longitude(),
                        group.getGroup().get(0).getKitchen().latitude(), party.partyLongitude(), party.partyLatitude()) + pair.getPairProcessingData().getPathLengthGroups().get(2);
                pair.getPairProcessingData().setPathLength(totalLength);
            }
        }
    }
}



