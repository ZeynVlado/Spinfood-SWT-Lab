package model.calculation;

import controller.SystemApplication;
import model.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

/**
 * Diese Klasse testet die verschiedenen Berechnungen in der Metrics-Klasse.
 */
class MetricsTest {


/*
ID='004670cb-47f5-40a4-87d8-5276c18616ec', Name='Person1', FoodPreference='VEGGIE', Age='21.0', Sex='MALE', KitchenStatus='MAYBE, model.Kitchen@c1de5e93, Successor='false', AgeLevel='1', KitchenOwner='true', Paired='true'
ID='01a099db-22e1-4fc3-bbf5-db738bc2c10b', Name='Person2', FoodPreference='NONE', Age='26.0', Sex='MALE', KitchenStatus='YES, model.Kitchen@338a8807, Successor='false', AgeLevel='2', KitchenOwner='true', Paired='true'
ID='033d5f60-5853-4931-8b38-1d3da9910e6d', Name='Person5', FoodPreference='MEAT', Age='28.0', Sex='MALE', KitchenStatus='YES, model.Kitchen@b16e02b1, Successor='false', AgeLevel='3', KitchenOwner='true', Paired='true'
ID='03ec42b3-de71-424d-a51d-f8a3977dac38', Name='Person6', FoodPreference='NONE', Age='24.0', Sex='MALE', KitchenStatus='NO, Kitchen='null', Successor='false', AgeLevel='2', KitchenOwner='false', Paired='true'
ID='05381170-b888-4457-a5f8-a528ac763236', Name='Person8', FoodPreference='NONE', Age='26.0', Sex='FEMALE', KitchenStatus='YES, model.Kitchen@55c0dbbb, Successor='false', AgeLevel='2', KitchenOwner='true', Paired='true'
ID='060800e6-8a64-4131-a292-22e5e1626b67', Name='Person9', FoodPreference='NONE', Age='22.0', Sex='MALE', KitchenStatus='NO, Kitchen='null', Successor='false', AgeLevel='1', KitchenOwner='false', Paired='true'
ID='06082fb2-4297-4cf0-8840-c246d99f9700', Name='Person10', FoodPreference='VEGAN', Age='30.0', Sex='MALE', KitchenStatus='YES, model.Kitchen@38dd224e, Successor='false', AgeLevel='3', KitchenOwner='true', Paired='true'
*/

    Participant participant1;
    Participant participant2;
    Participant participant3;
    Participant participant4;
    Participant participant5;
    Participant participant6;
    Participant participant7;

    Pair pair1;
    Pair pair2;
    Pair pair3;
    Pair pair4;
    Pair pair5;
    Pair pair6;

    List<Pair> pairs;

    SystemApplication systemApplication;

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
     * Initialisiert die Testdaten vor jedem Test.
     */
    @BeforeEach
    public void setUp() {
        participant1 = systemApplication.getParticipants().get(0);
        participant2 = systemApplication.getParticipants().get(1);
        participant3 = systemApplication.getParticipants().get(2);
        participant4 = systemApplication.getParticipants().get(3);
        participant5 = systemApplication.getParticipants().get(4);
        participant6 = systemApplication.getParticipants().get(5);
        participant7 = systemApplication.getParticipants().get(6);

        pair1 = new Pair(participant1, participant2);
        pair2 = new Pair(participant2, participant3);
        pair3 = new Pair(participant3, participant4);
        pair4 = new Pair(participant4, participant5);
        pair5 = new Pair(participant5, participant6);
        pair6 = new Pair(participant6, participant7);

        pairs = List.of(pair1, pair2, pair3, pair4, pair5, pair6);


        Participant p1 = new Participant("1", "Alice", "veggie", 25, "female", "yes", null);
        Participant p2 = new Participant("2", "Bob", "meat", 30, "male", "no", null);
        Participant p3 = new Participant("3", "Charlie", "vegan", 35, "male", "maybe", null);
        Pair pair1 = new Pair(p1, p2);
        Pair pair2 = new Pair(p1, p3);
        Pair pair3 = new Pair(p2, p3);
        List<Pair> pairs = List.of(pair1, pair2, pair3);
    }

    //------------------------------------------------------------------------------------------------------------------------
    //------------------------------------------------- Participants Tests ---------------------------------------------------

    /**
     * Testet die Berechnung der Altersstufe eines Teilnehmers.
     */
    @Test
    void calculateAgeLevelParticipant() {
        Assertions.assertEquals(0, Metrics.calculateAgeLevelParticipant(17));
        Assertions.assertEquals(1, Metrics.calculateAgeLevelParticipant(19));
        Assertions.assertEquals(2, Metrics.calculateAgeLevelParticipant(25));
        Assertions.assertEquals(3, Metrics.calculateAgeLevelParticipant(29));
        Assertions.assertEquals(4, Metrics.calculateAgeLevelParticipant(33));
        Assertions.assertEquals(5, Metrics.calculateAgeLevelParticipant(38));
        Assertions.assertEquals(6, Metrics.calculateAgeLevelParticipant(45));
        Assertions.assertEquals(7, Metrics.calculateAgeLevelParticipant(50));
        Assertions.assertEquals(8, Metrics.calculateAgeLevelParticipant(57));

        IllegalArgumentException exception = Assertions.assertThrows(IllegalArgumentException.class, () -> Metrics.calculateAgeLevelParticipant(-1));

        // Überprüfen, ob die Ausnahme die erwartete Fehlermeldung enthält
        Assertions.assertEquals("Das Alter darf nicht negativ sein.", exception.getMessage());
        Assertions.assertEquals(1, Metrics.calculateAgeLevelParticipant(participant1.getAge()), "Age level sollte 1 sein");
        Assertions.assertEquals(2, Metrics.calculateAgeLevelParticipant(participant2.getAge()), "Age level sollte 2 sein");
        Assertions.assertEquals(3, Metrics.calculateAgeLevelParticipant(participant3.getAge()), "Age level sollte 3 sein");
        Assertions.assertEquals(2, Metrics.calculateAgeLevelParticipant(participant4.getAge()), "Age level sollte 2 sein");
        Assertions.assertEquals(2, Metrics.calculateAgeLevelParticipant(participant5.getAge()), "Age level sollte 2 sein");
        Assertions.assertEquals(1, Metrics.calculateAgeLevelParticipant(participant6.getAge()), "Age level sollte 1 sein");
    }

    //----------------------------------------------------------------------------------------------------------------------
    //------------------------------------------------- Pair Tests ---------------------------------------------------------

    /**
     * Testet die Berechnung des Altersunterschieds eines Paares.
     */
    @Test
    void calculateAgeDifferencePair() {
        Assertions.assertEquals(1, Metrics.calculateAgeDifferencePair(participant1, participant2), "Age difference sollte 1 sein");
        Assertions.assertEquals(1, Metrics.calculateAgeDifferencePair(participant2, participant3), "Age difference sollte 1 sein");
        Assertions.assertEquals(1, Metrics.calculateAgeDifferencePair(participant3, participant4), "Age difference sollte 1 sein");
        Assertions.assertEquals(0, Metrics.calculateAgeDifferencePair(participant4, participant5), "Age difference sollte 0 sein");
        Assertions.assertEquals(1, Metrics.calculateAgeDifferencePair(participant5, participant6), "Age difference sollte 1 sein");

        Participant p1 = new Participant("1", "Alice", "veggie", 25, "female", "yes", null);
        Participant p2 = new Participant("2", "Bob", "meat", 30, "male", "no", null);
        Assertions.assertEquals(1, Metrics.calculateAgeDifferencePair(p1, p2), "Age difference sollte 1 sein");
    }

    /**
     * Testet die Berechnung der Geschlechterdiversität eines Paares.
     */
    @Test
    void calculateGenderDiversityPair() {
        Assertions.assertEquals(0.0, Metrics.calculateGenderDiversityPair(participant1, participant2), "Gender diversity sollten gleich sein");
        Assertions.assertEquals(0.0, Metrics.calculateGenderDiversityPair(participant2, participant4), "Gender diversity sollten gleich sein");

        Participant p1 = new Participant("1", "Alice", "meat", 25, "female", "yes", null);
        Participant p2 = new Participant("2", "Bob", "veggie", 30, "male", "no", null);
        Assertions.assertEquals(0.5, Metrics.calculateGenderDiversityPair(p1, p2), 0.1);

        Participant p3 = new Participant("3", "Charlie", "vegan", 20, "female", "yes", null);
        Assertions.assertEquals(0.0, Metrics.calculateGenderDiversityPair(p1, p3), 0.1);
    }

    /**
     * Testet die Berechnung der Präferenzabweichung eines Paares.
     */
    @Test
    void calculatePreferenceDeviationPair() {
        Assertions.assertEquals(1, Metrics.calculatePreferenceDeviationPair(participant1, participant2), "Preference deviation sollte 1 sein");
        Assertions.assertEquals(1, Metrics.calculatePreferenceDeviationPair(participant1, participant3), "Preference deviation sollte 1 sein");

        Participant p1 = new Participant("1", "Alice", "veggie", 25, "female", "yes", null);
        Participant p2 = new Participant("2", "Bob", "meat", 30, "male", "no", null);
        Assertions.assertEquals(1, Metrics.calculatePreferenceDeviationPair(p1, p2));

        Participant p3 = new Participant("3", "Charlie", "meat", 20, "female", "yes", null);
        Assertions.assertEquals(0, Metrics.calculatePreferenceDeviationPair(p2, p3));
    }

    /**
     * Testet die Berechnung der Essenspräferenz eines Paares.
     */
    @Test
    void calculateFoodPreferencePair() {
        Assertions.assertEquals(FoodPreferenceVariability.VEGGIE, Metrics.calculateFoodPreferencePair(participant1, participant2), "Food preference sollte VEGGIE sein");
        Assertions.assertEquals(FoodPreferenceVariability.VEGGIE, Metrics.calculateFoodPreferencePair(participant1, participant3), "Food preference sollte VEGGIE sein");
        Assertions.assertEquals(FoodPreferenceVariability.MEAT, Metrics.calculateFoodPreferencePair(participant2, participant4), "Food preference sollte MEAT sein");
        Assertions.assertEquals(FoodPreferenceVariability.MEAT, Metrics.calculateFoodPreferencePair(participant2, participant3), "Food preference sollte MEAT sein");
        Assertions.assertEquals(FoodPreferenceVariability.VEGAN, Metrics.calculateFoodPreferencePair(participant2, participant7), "Food preference sollte VEGAN sein");

        Participant p1 = new Participant("1", "Alice", "veggie", 25, "female", "yes", null);
        Participant p2 = new Participant("2", "Bob", "meat", 30, "male", "no", null);
        Assertions.assertEquals(FoodPreferenceVariability.VEGGIE, Metrics.calculateFoodPreferencePair(p1, p2));

        Participant p3 = new Participant("3", "Charlie", "none", 20, "female", "yes", null);
        Assertions.assertEquals(FoodPreferenceVariability.VEGGIE, Metrics.calculateFoodPreferencePair(p1, p3));
    }

    /**
     * Testet die Berechnung des durchschnittlichen Altersniveaus eines Paares.
     */
    @Test
    void calculateMeanAgeLevelPair() {
        Assertions.assertEquals(1, Metrics.calculateMeanAgeLevelPair(participant1, participant2), "Mean age level sollte 1 sein");
        Assertions.assertEquals(2, Metrics.calculateMeanAgeLevelPair(participant2, participant3), "Mean age level sollte 2 sein");
        Assertions.assertEquals(2, Metrics.calculateMeanAgeLevelPair(participant3, participant4), "Mean age level sollte 2 sein");
        Assertions.assertEquals(2, Metrics.calculateMeanAgeLevelPair(participant4, participant5), "Mean age level sollte 2 sein");

        Participant p2 = new Participant("2", "Bob", "meat", 30, "male", "no", null);
        Assertions.assertEquals((participant1.getAgeLevel() + p2.getAgeLevel()) / 2.0, Metrics.calculateMeanAgeLevelPair(participant1, p2));
    }

    /**
     * Testet die Berechnung des durchschnittlichen Präferenzwerts einer Liste von Paaren.
     */
    @Test
    void calculatePreferenceMeanPair() {

        Assertions.assertEquals(0.5, Metrics.calculatePreferenceMeanPair(pairs), "Preference mean sollte 0.5 sein");

        double sum = 0;
        for (int i = 0; i < pairs.size(); i++) {
            sum += pairs.get(i).getFoodPreference().getValue();
        }
        double mean = sum / pairs.size();

        Assertions.assertEquals(mean, Metrics.calculatePreferenceMeanPair(pairs), 0.0001);
    }

    /**
     * Testet die Berechnung der Präferenzabweichung einer Liste von Paaren.
     */
    @Test
    public void calculatePreferenceDeviation() {
        Assertions.assertEquals(0.83666, Metrics.calculatePreferenceDeviation(pairs), 0.00001);

        double variance = Metrics.calculatePreferenceVariancePair(pairs);
        double deviation = Math.sqrt(variance);

        Assertions.assertEquals(deviation, Metrics.calculatePreferenceDeviation(pairs), 0.0001);
    }

    /**
     * Testet die Berechnung der Präferenzvarianz einer Liste von Paaren.
     */
    @Test
    void calculatePreferenceVariancePair() {
        Assertions.assertEquals(0.7000, Metrics.calculatePreferenceVariancePair(pairs), 0.0001);

        double mean = Metrics.calculatePreferenceMeanPair(pairs);
        double sum = pairs.stream().mapToDouble(pair -> Math.pow(pair.getFoodPreference().getValue() - mean, 2)).sum();
        double variance = sum / (pairs.size() - 1);

        Assertions.assertEquals(variance, Metrics.calculatePreferenceVariancePair(pairs), 0.0001);
    }

    //----------------------------------------------------------------------------------------------------------------------
    //------------------------------------------------- Groups Tests -------------------------------------------------------

    /**
     * Testet die Berechnung des Altersunterschieds einer Gruppe von Paaren.
     */
    @Test
    void calculateAgeDifferenceGroup() {
        List<Pair> group = List.of(pair1, pair2, pair3);
        Assertions.assertEquals(1, Metrics.calculateAgeDifferenceGroup(group), "Age difference sollte 1 sein");
    }

    /**
     * Testet die Berechnung der Geschlechterdiversität einer Gruppe von Paaren.
     */
    @Test
    void calculateSexDiversityGroup() {
        List<Pair> group = List.of(pair1, pair2, pair3);
        Assertions.assertEquals(0, Metrics.calculateSexDiversityGroup(group), "Sex diversity sollte 0 sein");
    }

    /**
     * Testet die Berechnung der Essenspräferenz einer Gruppe von Paaren.
     */
    @Test
    void calculateFoodPreferenceGroup() {
        List<Pair> group = List.of(pair1, pair2, pair3);
        Assertions.assertEquals(FoodPreferenceVariability.VEGGIE, Metrics.calculateFoodPreferenceGroup(group), "Food preference sollte VEGGIE sein");
    }

    /**
     * Testet die Berechnung der Abweichung der Routen länge einer Liste von Gruppen.
     */
    @Test
    void calculateDeviationLengthGroup() {
        Group group1 = new Group();
        group1.getGroup().addAll(pairs.subList(0, 3));
        group1.setRouteLength(10);

        Group group2 = new Group();
        group2.getGroup().addAll(pairs.subList(3, 6));
        group2.setRouteLength(15);

        Group group3 = new Group();
        group3.getGroup().addAll(pairs);
        group3.setRouteLength(20);

        List<Group> groups = List.of(group1, group2, group3);

        Assertions.assertEquals(5.0, Metrics.calculateDeviationLengthGroup(groups), 0.0001);
    }

    /**
     * Testet die Berechnung der Varianz der Routen länge einer Liste von Gruppen.
     */
    @Test
    void calculateVarianceLengthGroup() {
        Group group1 = new Group();
        group1.getGroup().addAll(pairs.subList(0, 3));
        group1.setRouteLength(10);

        Group group2 = new Group();
        group2.getGroup().addAll(pairs.subList(3, 6));
        group2.setRouteLength(15);

        Group group3 = new Group();
        group3.getGroup().addAll(pairs);
        group3.setRouteLength(20);

        List<Group> groups = List.of(group1, group2, group3);

        Assertions.assertEquals(25.0, Metrics.calculateVarianceLengthGroup(groups), 0.0001);
    }

    /**
     * Testet die Berechnung der durchschnittlichen Routen länge einer Liste von Gruppen.
     */
    @Test
    void calculateMeanLengthGroup() {
        Group group1 = new Group();
        group1.getGroup().addAll(pairs.subList(0, 3));
        group1.setRouteLength(10);

        Group group2 = new Group();
        group2.getGroup().addAll(pairs.subList(3, 6));
        group2.setRouteLength(15);

        Group group3 = new Group();
        group3.getGroup().addAll(pairs);
        group3.setRouteLength(20);

        List<Group> groups = List.of(group1, group2, group3);

        Assertions.assertEquals(15.0, Metrics.calculateMeanLengthGroup(groups), 0.0001);
    }

    /**
     * Testet die Berechnung der Genderdiversität.
     */
    @Test
    void calculateGenderDiversity() {
        List<Pair> pair = List.of(pair1, pair2, pair3, pair6); // 0 Gender diversity
        List<Pair> pair2 = List.of(pair4, pair5); // 0.5 Gender diversity
        List<Pair> pair3 = List.of(pair1, pair4, pair5, pair6);
        System.out.println(Metrics.calculateGenderDiversity(pair2));
        Assertions.assertEquals(0, Metrics.calculateGenderDiversity(pair), "Sex diversity sollte 0 sein");
        Assertions.assertEquals(0.5, Metrics.calculateGenderDiversity(pair2));
        Assertions.assertEquals(0.25, Metrics.calculateGenderDiversity(pair3));
    }

    /**
     * Testet die durchschnittliche Altersdifferenz
     */
    @Test
    void calculateAverageAgeDifference() {
        // pair 1 Age 1
        // pair2 Age 1
        // pair3 Age 1
        // pair 4 Age 0
        // pair 5 Age 1
        // pair 6 Age 2

        List<Pair> pair = List.of(pair1, pair2, pair3, pair5);
        List<Pair> pairs2 = List.of(pair4);
        List<Pair> pairs3 = List.of(pair6);
        List<Pair> pairs4 = List.of(pair4, pair6);
        Assertions.assertEquals(1, Metrics.calculateAverageAgeDifference(pair));
        Assertions.assertEquals(0, Metrics.calculateAverageAgeDifference(pairs2));
        Assertions.assertEquals(2, Metrics.calculateAverageAgeDifference(pairs3));
        Assertions.assertEquals(1, Metrics.calculateAverageAgeDifference(pairs4));
    }

    /**
     * Testet die Berechnung das durchschnittliche Alter einer Liste von Gruppen.
     */
    @Test
    void calculateAgeLevelMean() {
        List<Pair> pair = List.of(pair1, pair2, pair3, pair6);
        double sum = pair1.getAgeLevel() + pair2.getAgeLevel() + pair3.getAgeLevel() + pair6.getAgeLevel();
        double compare = sum /pair.size();
        Assertions.assertEquals(compare, Metrics.calculateAgeLevelMean(pair));

        List<Pair> pairs2 = List.of(pair1, pair2, pair3);
        sum = pair1.getAgeLevel() + pair2.getAgeLevel() + pair3.getAgeLevel();
        compare = sum /pairs2.size();
        Assertions.assertEquals(compare, Metrics.calculateAgeLevelMean(pairs2));

        List<Pair> pairs3 = List.of(pair1, pair2, pair3, pair4, pair5);
        sum = pair1.getAgeLevel() + pair2.getAgeLevel() + pair3.getAgeLevel() + pair4.getAgeLevel() + pair5.getAgeLevel();
        compare = sum /pairs3.size();
        Assertions.assertEquals(compare, Metrics.calculateAgeLevelMean(pairs3));

        List<Pair> pairs4 = List.of(pair1, pair2, pair3, pair4, pair5, pair6);
         sum = pair1.getAgeLevel() + pair2.getAgeLevel() + pair3.getAgeLevel() + pair4.getAgeLevel() + pair5.getAgeLevel() + pair6.getAgeLevel();
         compare = sum / pairs4.size();

        Assertions.assertEquals(compare, Metrics.calculateAgeLevelMean(pairs4));
    }
    /**
     * Testet die Berechnung der Altersvarianz einer Liste von Paaren.
     */
    @Test
    void calculateAgeLevelVariance() {
        List<Pair> pair = List.of(pair1, pair2, pair3, pair6);
        double mean = Metrics.calculateAgeLevelMean(pair);
        double sum = Math.pow(pair1.getAgeLevel() - mean, 2) + Math.pow(pair2.getAgeLevel() - mean, 2) + Math.pow(pair3.getAgeLevel() - mean, 2) + Math.pow(pair6.getAgeLevel() - mean, 2);
        double factor = (double) 1 / (pair.size() - 1);
        double compare = sum * factor;
        Assertions.assertEquals(compare, Metrics.calculateAgeLevelVariance(pair));

        List<Pair> pairs2 = List.of(pair1, pair2, pair3);
        mean = Metrics.calculateAgeLevelMean(pairs2);
        sum = Math.pow(pair1.getAgeLevel() - mean, 2) + Math.pow(pair2.getAgeLevel() - mean, 2) + Math.pow(pair3.getAgeLevel() - mean, 2);
        factor = (double) 1 / (pairs2.size() - 1);
        compare = sum * factor;
        Assertions.assertEquals(compare, Metrics.calculateAgeLevelVariance(pairs2));

        List<Pair> pairs3 = List.of(pair1, pair2, pair3, pair4, pair5);
        mean = Metrics.calculateAgeLevelMean(pairs3);
        sum = Math.pow(pair1.getAgeLevel() - mean, 2) + Math.pow(pair2.getAgeLevel() - mean, 2) + Math.pow(pair3.getAgeLevel() - mean, 2) + Math.pow(pair4.getAgeLevel() - mean, 2) + Math.pow(pair5.getAgeLevel() - mean, 2);
        factor = (double) 1 / (pairs3.size() - 1);
        compare = sum * factor;
        Assertions.assertEquals(compare, Metrics.calculateAgeLevelVariance(pairs3));

        List<Pair> pairs4 = List.of(pair1, pair2, pair3, pair4, pair5, pair6);
        mean = Metrics.calculateAgeLevelMean(pairs4);
        sum = Math.pow(pair1.getAgeLevel() - mean, 2) + Math.pow(pair2.getAgeLevel() - mean, 2) + Math.pow(pair3.getAgeLevel() - mean, 2) + Math.pow(pair4.getAgeLevel() - mean, 2) + Math.pow(pair5.getAgeLevel() - mean, 2) + Math.pow(pair6.getAgeLevel() - mean, 2);
        factor = (double) 1 / (pairs4.size() - 1);
        compare = sum * factor;
        Assertions.assertEquals(compare, Metrics.calculateAgeLevelVariance(pairs4));
    }

    /**
     * Testet die Berechnung der durchschnittlichen Genderdiversität einer Liste von Gruppen.
     */
    @Test
    void calculateSexLevelMean() {
        List<Pair> pair = List.of(pair1, pair2, pair3, pair6);
        double sum = pair1.getGenderDiversity() + pair2.getGenderDiversity() + pair3.getGenderDiversity() + pair6.getGenderDiversity();
        double compare = sum /pair.size();
        Assertions.assertEquals(compare, Metrics.calculateSexLevelMean(pair));

        List<Pair> pairs2 = List.of(pair1, pair2, pair3);
        sum = pair1.getGenderDiversity() + pair2.getGenderDiversity() + pair3.getGenderDiversity();
        compare = sum /pairs2.size();
        Assertions.assertEquals(compare, Metrics.calculateSexLevelMean(pairs2));

        List<Pair> pairs3 = List.of(pair1, pair2, pair3, pair4, pair5);
        sum = pair1.getGenderDiversity() + pair2.getGenderDiversity() + pair3.getGenderDiversity() + pair4.getGenderDiversity() + pair5.getGenderDiversity();
        compare = sum /pairs3.size();
        Assertions.assertEquals(compare, Metrics.calculateSexLevelMean(pairs3));

        List<Pair> pairs4 = List.of(pair1, pair2, pair3, pair4, pair5, pair6);
        sum = pair1.getGenderDiversity() + pair2.getGenderDiversity() + pair3.getGenderDiversity() + pair4.getGenderDiversity() + pair5.getGenderDiversity() + pair6.getGenderDiversity();
        compare = sum / pairs4.size();

        Assertions.assertEquals(compare, Metrics.calculateSexLevelMean(pairs4));
    }
    /**
     * Testet die Berechnung der Geschlechtsdiversitäts-Varianz einer Liste von Paaren.
     */
    @Test
    void calculateSexLevelVariance() {
        List<Pair> pair = List.of(pair1, pair2, pair3, pair6);
        double mean = Metrics.calculateSexLevelMean(pair);
        double sum = Math.pow(pair1.getGenderDiversity() - mean, 2) + Math.pow(pair2.getGenderDiversity() - mean, 2) + Math.pow(pair3.getGenderDiversity() - mean, 2) + Math.pow(pair6.getGenderDiversity() - mean, 2);
        double factor = (double) 1 / (pair.size() - 1);
        double compare = sum * factor;
        Assertions.assertEquals(compare, Metrics.calculateSexLevelVariance(pair));

        List<Pair> pairs2 = List.of(pair1, pair2, pair3);
        mean = Metrics.calculateSexLevelMean(pairs2);
        sum = Math.pow(pair1.getGenderDiversity() - mean, 2) + Math.pow(pair2.getGenderDiversity() - mean, 2) + Math.pow(pair3.getGenderDiversity() - mean, 2);
        factor = (double) 1 / (pairs2.size() - 1);
        compare = sum * factor;
        Assertions.assertEquals(compare, Metrics.calculateSexLevelVariance(pairs2));

        List<Pair> pairs3 = List.of(pair1, pair2, pair3, pair4, pair5);
        mean = Metrics.calculateSexLevelMean(pairs3);
        sum = Math.pow(pair1.getGenderDiversity() - mean, 2) + Math.pow(pair2.getGenderDiversity() - mean, 2) + Math.pow(pair3.getGenderDiversity() - mean, 2) + Math.pow(pair4.getGenderDiversity() - mean, 2) + Math.pow(pair5.getGenderDiversity() - mean, 2);
        factor = (double) 1 / (pairs3.size() - 1);
        compare = sum * factor;
        Assertions.assertEquals(compare, Metrics.calculateSexLevelVariance(pairs3));

        List<Pair> pairs4 = List.of(pair1, pair2, pair3, pair4, pair5, pair6);
        mean = Metrics.calculateSexLevelMean(pairs4);
        sum = Math.pow(pair1.getGenderDiversity() - mean, 2) + Math.pow(pair2.getGenderDiversity() - mean, 2) + Math.pow(pair3.getGenderDiversity() - mean, 2) + Math.pow(pair4.getGenderDiversity() - mean, 2) + Math.pow(pair5.getGenderDiversity() - mean, 2) + Math.pow(pair6.getGenderDiversity() - mean, 2);
        factor = (double) 1 / (pairs4.size() - 1);
        compare = sum * factor;
        Assertions.assertEquals(compare, Metrics.calculateSexLevelVariance(pairs4));
    }

    /**
     * Testet die Berechnung der Abweichung der Genderdiversität einer Liste von Gruppen.
     */
    @Test
    void calculateSexLevelDeviation() {
        List<Pair> pair = List.of(pair1, pair2, pair3, pair6);
        Assertions.assertEquals(Math.sqrt(Metrics.calculateSexLevelVariance(pair)), Metrics.calculateSexLevelDeviation(pair));

        List<Pair> pairs2 = List.of(pair1, pair2, pair3);
        Assertions.assertEquals(Math.sqrt(Metrics.calculateSexLevelVariance(pairs2)), Metrics.calculateSexLevelDeviation(pairs2));

        List<Pair> pairs3 = List.of(pair1, pair2, pair3, pair4, pair5);
        Assertions.assertEquals(Math.sqrt(Metrics.calculateSexLevelVariance(pairs3)), Metrics.calculateSexLevelDeviation(pairs3));

        List<Pair> pairs4 = List.of(pair1, pair2, pair3, pair4, pair5, pair6);
        Assertions.assertEquals(Math.sqrt(Metrics.calculateSexLevelVariance(pairs4)), Metrics.calculateSexLevelDeviation(pairs4));

    }

    /**
     * Testet die Berechnung der Abweichung des Altersunterschieds einer Liste von Gruppen.
     */
    @Test
    void calculateAgeLevelDeviation() {
        List<Pair> pair = List.of(pair1, pair2, pair3, pair6);
        Assertions.assertEquals(Math.sqrt(Metrics.calculateAgeLevelVariance(pair)), Metrics.calculateAgeLevelDeviation(pair));

        List<Pair> pairs2 = List.of(pair1, pair2, pair3);
        Assertions.assertEquals(Math.sqrt(Metrics.calculateAgeLevelVariance(pairs2)), Metrics.calculateAgeLevelDeviation(pairs2));

        List<Pair> pairs3 = List.of(pair1, pair2, pair3, pair4, pair5);
        Assertions.assertEquals(Math.sqrt(Metrics.calculateAgeLevelVariance(pairs3)), Metrics.calculateAgeLevelDeviation(pairs3));

        List<Pair> pairs4 = List.of(pair1, pair2, pair3, pair4, pair5, pair6);
        Assertions.assertEquals(Math.sqrt(Metrics.calculateAgeLevelVariance(pairs4)), Metrics.calculateAgeLevelDeviation(pairs4));

    }

    //----------------------------------------------------------------------------------------------------------------------
}
