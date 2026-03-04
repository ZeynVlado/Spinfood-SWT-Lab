package model.calculation;

import model.*;

import java.util.List;

/**
 * Diese Klasse enthält Methoden zur Berechnung von Metriken.
 */
public class Metrics {

    /**
     * Diese Methode berechnet die Altersstufe eines Teilnehmers basierend auf seinem Alter.
     * Dazu wird das Alter des Teilnehmers mit vordefinierten Altersgrenzen verglichen, um die entsprechende Altersstufe zu bestimmen.
     *
     * @param age Das Alter des Teilnehmers.
     * @return Die Altersstufe des Teilnehmers. Die Rückgabewerte entsprechen den folgenden Altersbereichen:
     * 0: 0 bis 17 Jahre,
     * 1: 18 bis 23 Jahre,
     * 2: 24 bis 27 Jahre,
     * 3: 28 bis 30 Jahre,
     * 4: 31 bis 35 Jahre,
     * 5: 36 bis 41 Jahre,
     * 6: 42 bis 46 Jahre,
     * 7: 47 bis 56 Jahre,
     * 8: über 56 Jahre
     * @throws IllegalArgumentException wenn das Alter negativ ist.
     */
    public static int calculateAgeLevelParticipant(double age) {
        if (age < 0) {
            // Fehlerbehandlung für negatives Alter
            throw new IllegalArgumentException("Das Alter darf nicht negativ sein.");
        }
        // Vordefinierte Altersgrenzen für die Altersstufen
        int[] limits = {17, 23, 27, 30, 35, 41, 46, 56};
        //Durchlaufe die Altersgrenzen und bestimme die entsprechende Altersstufe
        for (int i = 0; i < limits.length; i++) {
            if (age <= limits[i]) {
                return i;
            }
        }
        // Rückgabe der Altersstufe für Teilnehmer über 56 Jahre
        return limits.length;
    }

    /**
     * Berechnet den Altersunterschied zwischen zwei Teilnehmern.
     *
     * @param participant1 der erste Teilnehmer
     * @param participant2 der zweite Teilnehmer
     * @return der Altersunterschied zwischen den beiden Teilnehmern
     */
    public static int calculateAgeDifferencePair(Participant participant1, Participant participant2) {
        return Math.abs(participant1.getAgeLevel() - participant2.getAgeLevel());
    }

    /**
     * Berechnet die Geschlechtsdiversität zwischen zwei Teilnehmern.
     *
     * @param participant1 der erste Teilnehmer
     * @param participant2 der zweite Teilnehmer
     * @return 0, wenn beide das gleiche Geschlecht haben, andernfalls 0.5
     */
    public static double calculateGenderDiversityPair(Participant participant1, Participant participant2) {
        if (participant1.getSex().getValue().equals(participant2.getSex().getValue())) {
            return 0;
        } else {
            return 0.5;
        }
    }

    /**
     * Berechnet die Abweichung der Nahrungspräferenzen zwischen zwei Teilnehmern.
     *
     * @param participant1 der erste Teilnehmer
     * @param participant2 der zweite Teilnehmer
     * @return die Abweichung der Nahrungspräferenzen zwischen den beiden Teilnehmern
     */
    public static int  calculatePreferenceDeviationPair(Participant participant1, Participant participant2) {
        return Math.abs(participant1.getFoodPreference().getValue() - participant2.getFoodPreference().getValue());
    }

    /**
     * Berechnet die Nahrungspräferenz eines Paars von Teilnehmern.
     *
     * @param participant1 der erste Teilnehmer
     * @param participant2 der zweite Teilnehmer
     * @return die Nahrungspräferenz des Paars
     */
    public static FoodPreferenceVariability calculateFoodPreferencePair(Participant participant1, Participant participant2) {
        if (participant1.getFoodPreference().getValue() == participant2.getFoodPreference().getValue() &&
        participant1.getFoodPreference().getValue() == 0) {
            return FoodPreferenceVariability.MEAT;
        }
        if (participant1.getFoodPreference().getValue() >= participant2.getFoodPreference().getValue()) {
            return participant1.getFoodPreference();
        } else {
            return participant2.getFoodPreference();
        }
    }

    /**
     * Berechnet den durchschnittlichen Altersunterschied einer Gruppe.
     *
     * @param group die Gruppe von Paaren
     * @return der durchschnittliche Altersunterschied in der Gruppe
     */
    public static int calculateAgeDifferenceGroup(List<Pair> group) {
        int sum = 0;
        for (Pair pair : group) {
            sum += pair.getAgeDifference();
        }
        return sum / 3;
    }

    /**
     * Berechnet die Geschlechtsdiversität einer Gruppe.
     *
     * @param group die Gruppe von Paaren
     * @return die durchschnittliche Geschlechtsdiversität in der Gruppe
     */
    public static int calculateSexDiversityGroup(List<Pair> group) {
        int sum = 0;
        for (Pair pair : group) {
            sum += (int) pair.getGenderDiversity();
        }
        return sum / 3;
    }

    /**
     * Berechnet die Nahrungspräferenz einer Gruppe.
     *
     * @param group die Gruppe von Paaren
     * @return die Nahrungspräferenz der Gruppe
     */
    public static FoodPreferenceVariability calculateFoodPreferenceGroup(List<Pair> group) {

        // Berechne die Nahrungspräferenz der Gruppe anhand der Nahrungspräferenzen der einzelnen Paare.
        int foodPreference1 = group.get(0).getFoodPreference().getValue();
        int foodPreference2 = group.get(1).getFoodPreference().getValue();
        int foodPreference3 = group.get(2).getFoodPreference().getValue();

        // Sollten alle Pärchen Egalis sein, ergibt sich als Vorliebe der Gruppe Fleischi.
        if (foodPreference1 == foodPreference2 && foodPreference1 == foodPreference3
                && foodPreference1 == FoodPreferenceVariability.NONE.getValue()) {
            return FoodPreferenceVariability.MEAT;
        }

        // Bestimme die maximale Nahrungspräferenz der Gruppe
        int maxFoodPreference = Math.max(Math.max(foodPreference1, foodPreference2), foodPreference3);

        if (maxFoodPreference == 1) { // Falls die maximale Nahrungspräferenz 1 ist, ist die Gruppe Veggie.
            return FoodPreferenceVariability.VEGGIE;

        } else if (maxFoodPreference == 2) { // Falls die maximale Nahrungspräferenz 2 ist, ist die Gruppe vegan.
            return FoodPreferenceVariability.VEGAN;
        }
        return FoodPreferenceVariability.NONE; // Ansonsten ist die Gruppe none
    }

    /**
     * Berechnet das durchschnittliche Altersniveau eines Paars von Teilnehmern.
     *
     * @param participant1 der erste Teilnehmer
     * @param participant2 der zweite Teilnehmer
     * @return das durchschnittliche Altersniveau der beiden Teilnehmer
     */
    public static int calculateMeanAgeLevelPair(Participant participant1, Participant participant2) {
        return (participant1.getAgeLevel() + participant2.getAgeLevel()) / 2;
    }

    /**
     * Berechnet die Abweichung der Nahrungspräferenzen einer Liste von Paaren.
     *
     * @param pairs die Liste von Paaren
     * @return die Abweichung der Nahrungspräferenzen
     */
    public static double calculatePreferenceDeviation(List<Pair> pairs) {
        return Math.sqrt(calculatePreferenceVariancePair(pairs));
    }

    /**
     * Berechnet die Varianz der Nahrungspräferenzen einer Liste von Paaren.
     *
     * @param pairs die Liste von Paaren
     * @return die Varianz der Nahrungspräferenzen
     */
    public static double calculatePreferenceVariancePair(List<Pair> pairs) {
        double sum = 0;
        double mean = calculatePreferenceMeanPair(pairs);
        for (Pair pair : pairs) {
            sum += Math.pow(pair.getFoodPreference().getValue() - mean, 2);
        }
        double factor = (double) 1 / (pairs.size() - 1);
        return factor * sum;
    }

    /**
     * Berechnet den Durchschnitt der Nahrungspräferenzen einer Liste von Paaren.
     *
     * @param pairs die Liste von Paaren
     * @return der Durchschnitt der Nahrungspräferenzen
     */
    public static double calculatePreferenceMeanPair(List<Pair> pairs) {
        double mean = 0;
        for (Pair pair : pairs) {
            mean += pair.getFoodPreference().getValue();
        }
        mean /= pairs.size();
        return mean;
    }

    /**
     * Berechnet die Abweichung der Routenlängen einer Liste von Gruppen.
     *
     * @param groups die Liste von Gruppen
     * @return die Abweichung der Routenlängen
     */
    public static double calculateDeviationLengthGroup(List<Group> groups) {
        return Math.sqrt(calculateVarianceLengthGroup(groups));
    }

    /**
     * Berechnet die Varianz der Routenlängen einer Liste von Gruppen.
     *
     * @param groups die Liste von Gruppen
     * @return die Varianz der Routenlängen
     */
    public static double calculateVarianceLengthGroup(List<Group> groups) {
        double sum = 0;
        double mean = calculateMeanLengthGroup(groups);
        for (Group group : groups) {
            sum += Math.pow(group.getRouteLength() - mean, 2);
        }
        double factor = (double) 1 / (groups.size() - 1);
        System.out.println(factor * sum);
        return factor * sum;
    }

    /**
     * Berechnet den Durchschnitt der Routenlängen einer Liste von Gruppen.
     *
     * @param groups die Liste von Gruppen
     * @return der Durchschnitt der Routenlängen
     */
    public static double calculateMeanLengthGroup(List<Group> groups) {
        double sum = 0;
        for (Group group : groups) {
            sum += group.getRouteLength();
        }
        return sum / groups.size();
    }
    
    /**
     * Berechnet die durchschnittliche Geschlechterdiversität in einer Liste von Paaren.
     *
     * @param pairs Die Liste von Paaren.
     * @return Die durchschnittliche Geschlechterdiversität.
     */
    public static double calculateGenderDiversity(List<Pair> pairs) {
        double totalDiversity = 0;
        for (Pair pair : pairs) {
            totalDiversity += pair.getGenderDiversity();
        }
        return totalDiversity / pairs.size();
    }

    /**
     * Berechnet die durchschnittliche Altersdifferenz in einer Liste von Paaren.
     *
     * @param pairs Die Liste von Paaren.
     * @return Die durchschnittliche Altersdifferenz.
     */
    public static double calculateAverageAgeDifference(List<Pair> pairs) {
        double totalAgeDifference = 0;
        for (Pair pair : pairs) {
            totalAgeDifference += pair.getAgeDifference();
        }
        return totalAgeDifference / pairs.size();
    }

    /**
     * Findet die größte Zahl, die durch neun teilbar ist und kleiner oder gleich der angegebenen Zahl ist.
     *
     * @param number Die Ausgangszahl.
     * @return Die größte Zahl, die durch neun teilbar ist und kleiner oder gleich der angegebenen Zahl ist.
     */
    public static int findLargestDivisibleByNine(int number) {
        while (number % 9 != 0) {
            number--;
        }
        return number;
    }

    /**
     * Berechnet die Standardabweichung der Altersstufen in einer Liste von Paaren.
     *
     * @param pairs Die Liste von Paaren.
     * @return Die Varianz der Altersstufen.
     */
    public static double calculateAgeLevelDeviation(List<Pair> pairs) {
        return Math.sqrt(calculateAgeLevelVariance(pairs));
    }

    /**
     * Berechnet die Varianz der Altersstufen in einer Liste von Paaren.
     *
     * @param pairs Die Liste von Paaren.
     * @return Die Varianz der Altersstufen.
     */
    public static double calculateAgeLevelVariance(List<Pair> pairs) {
        double sum = 0;
        double mean = calculateAgeLevelMean(pairs);
        for (Pair pair : pairs) {
            sum += Math.pow(pair.getAgeLevel() - mean, 2);
        }
        double factor = (double) 1 / (pairs.size() - 1);
        return factor * sum;
    }

    /**
     * Berechnet den Durchschnitt der Altersstufen in einer Liste von Paaren.
     *
     * @param pairs Die Liste von Paaren.
     * @return Der Durchschnitt der Altersstufen.
     */
    public static double calculateAgeLevelMean(List<Pair> pairs) {
        double sum = 0;
        for (Pair pair : pairs) {
            sum += pair.getAgeLevel();
        }
        return sum / pairs.size();
    }

    /**
     * Berechnet die Standardabweichung der Geschlechterdiversität in einer Liste von Paaren.
     *
     * @param pairs Die Liste von Paaren.
     * @return Die Varianz der Geschlechterdiversität.
     */
    public static double calculateSexLevelDeviation(List<Pair> pairs) {
        return Math.sqrt(calculateSexLevelVariance(pairs));
    }

    /**
     * Berechnet die Varianz der Geschlechterdiversität in einer Liste von Paaren.
     *
     * @param pairs Die Liste von Paaren.
     * @return Die Varianz der Geschlechterdiversität.
     */
    public static double calculateSexLevelVariance(List<Pair> pairs) {
        double sum = 0;
        double mean = calculateSexLevelMean(pairs);
        for (Pair pair : pairs) {
            sum += Math.pow(pair.getGenderDiversity() - mean, 2);
        }
        double factor = (double) 1 / (pairs.size() - 1);
        return factor * sum;
    }

    /**
     * Berechnet den Durchschnitt der Geschlechterdiversität in einer Liste von Paaren.
     *
     * @param pairs Die Liste von Paaren.
     * @return Der Durchschnitt der Geschlechterdiversität.
     */
    public static double calculateSexLevelMean(List<Pair> pairs) {
        double sum = 0;
        for (Pair pair : pairs) {
            sum += pair.getGenderDiversity();
        }
        return sum / pairs.size();
    }
}


