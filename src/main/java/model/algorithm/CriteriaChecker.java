package model.algorithm;

import controller.SystemApplication;
import model.*;

/**
 * Die Klasse CriteriaChecker überprüft, ob die Kriterien für die Paar- und Gruppenbildung erfüllt sind.
 */
public class CriteriaChecker {

    /**
     * Die Systemanwendung.
     */
    private final SystemApplication system;

    /**
     * Erzeugt ein neues Objekt der Klasse CriteriaChecker.
     *
     * @param system Die Systemanwendung.
     */
    public CriteriaChecker(SystemApplication system) {
        this.system = system;
    }

    //----------------------------------------------------------------------------------------------------------------------
    //---------------------------------------- Paarbildung -----------------------------------------------------------------
    /**
     * Überprüft, ob zwei Teilnehmer die Kriterien für die Paarbildung erfüllen.
     *
     * @param participant1 Der erste Teilnehmer.
     * @param participant2 Der zweite Teilnehmer.
     * @param counterG Der Counter für die Geschlechtervielfalt.
     * @return true, wenn die Teilnehmer die Kriterien erfüllen, andernfalls false.
     */
    public boolean checkCriteriaConformancePair(Participant participant1, Participant participant2, int counterG) {

        return checkAgeDifferencePair(participant1.getAgeLevel(), participant2.getAgeLevel())
                && checkSexDiversityPair(participant1.getSex(), participant2.getSex(), counterG)
                && checkFoodPreferencePair(participant1.getFoodPreference(), participant2.getFoodPreference())
                && checkKitchen(participant1, participant2);
    }

    /**
     * Überprüft, ob mindestens einer der beiden Teilnehmer eine Küche hat und ob die Koordinaten der Küchen unterschiedlich sind (distance !=0).
     *
     * @param participant1 Der erste Teilnehmer.
     * @param participant2 Der zweite Teilnehmer.
     * @return true, wenn mindestens einer der beiden Teilnehmer eine Küche hat, andernfalls false.
     * Wenn beide Teilnehmer eine Küche haben, wird überprüft, ob die Koordinaten der Küchen unterschiedlich sind (die Teilnehmer müssen nicht im gleichen Haus wohnen).
     */
    public boolean checkKitchen(Participant participant1, Participant participant2) {

        if (participant1.getKitchen() == null && participant2.getKitchen() == null) {
            return false;
        } else {
            return (participant1.getKitchen() != null || participant2.getKitchen() != null) ||
                    (participant1.getKitchen().latitude() != participant2.getKitchen().latitude()
                            || participant1.getKitchen().longitude() != participant2.getKitchen().longitude());
        }
    }

    /**
     * Überprüft, ob der Altersunterschied zwischen zwei Altersstufen den Kriterien entspricht.
     *
     * @param ageLevel1 Die Altersstufe des ersten Teilnehmers.
     * @param ageLevel2 Die Altersstufe des zweiten Teilnehmers.
     * @return
     * -true, wenn die Altersstufen übereinstimmen (wenn ageLevel das erste Kriterium ist),
     * -true, wenn die Altersstufen maximal um 1 voneinander abweichen (wenn ageLevel das zweite Kriterium ist),
     * -true, wenn die Altersstufen maximal um 2 voneinander abweichen (wenn ageLevel das dritte Kriterium ist),
     * -false, wenn die Altersstufen mehr als 2 voneinander abweichen.
     */
    public boolean checkAgeDifferencePair(int ageLevel1, int ageLevel2) {

        if (system.getFirstCriteria() == Criteria.MINIMIZE_AGE_DIFFERENCE) {
            return ageLevel1 == ageLevel2;
        }
        if (system.getSecondCriteria() == Criteria.MINIMIZE_AGE_DIFFERENCE) {
            return Math.abs(ageLevel1 - ageLevel2) <= 1;
        }
        if (system.getThirdCriteria() == Criteria.MINIMIZE_AGE_DIFFERENCE) {
            return Math.abs(ageLevel1 - ageLevel2) <= 2;
        }
        return false;
    }

    /**
     * Überprüft die Geschlechtervielfalt zwischen zwei Teilnehmern gemäß den Kriterien.
     *
     * @param sex1 Das Geschlecht des ersten Teilnehmers.
     * @param sex2 Das Geschlecht des zweiten Teilnehmers.
     * @param counterG Der Counter für die Geschlechtervielfalt (für die Indexierung).
     * @return true, wenn die Geschlechtervielfalt den Kriterien entspricht, andernfalls false.
     */
    public boolean checkSexDiversityPair(SexVariability sex1, SexVariability sex2, int counterG) {

        if (system.getFirstCriteria() == Criteria.MINIMIZE_SEX_DIVERSITY) {
            return !sex1.getValue().equals(sex2.getValue());
        }
        if (system.getSecondCriteria() == Criteria.MINIMIZE_SEX_DIVERSITY) {
            return (counterG % 3 == 2) == sex1.getValue().equals(sex2.getValue());
        }
        if (system.getThirdCriteria() == Criteria.MINIMIZE_SEX_DIVERSITY) {
            return (counterG % 2 == 1) == sex1.getValue().equals(sex2.getValue());
        }
        return false;
    }

    /**
     * Überprüft die Übereinstimmung der Lebensmittelpräferenz zwischen zwei Teilnehmern gemäß den Kriterien.
     *
     * @param foodPreference1 Die Lebensmittelpräferenz des ersten Teilnehmers.
     * @param foodPreference2 Die Lebensmittelpräferenz des zweiten Teilnehmers.
     * @return
     * -true, wenn die Lebensmittelpräferenzen übereinstimmen (wenn foodPreference erste Kriterium ist),
     * -true, wenn die Lebensmittelpräferenzen maximal um 1 voneinander abweichen (wenn foodPreference das zweite Kriterium ist),
     * -true, wenn die Lebensmittelpräferenzen maximal um 2 voneinander abweichen (wenn foodPreference das dritte Kriterium ist),
     * -false, wenn die Lebensmittelpräferenzen mehr als 2 voneinander abweichen.
     */
    public boolean checkFoodPreferencePair(FoodPreferenceVariability foodPreference1, FoodPreferenceVariability foodPreference2) {

        if (system.getFirstCriteria() == Criteria.MINIMIZE_PREFERENCE_DEVIATION) {
            return foodPreference1.getValue() == foodPreference2.getValue();
        }
        if (system.getSecondCriteria() == Criteria.MINIMIZE_PREFERENCE_DEVIATION) {
            return Math.abs(foodPreference1.getValue() - foodPreference2.getValue()) <= 1;
        }
        if (system.getThirdCriteria() == Criteria.MINIMIZE_PREFERENCE_DEVIATION) {
            return Math.abs(foodPreference1.getValue() - foodPreference2.getValue()) <= 2;
        }
        return false;
    }

    //----------------------------------------------------------------------------------------------------------------------
    //---------------------------------------- Gruppenbildung --------------------------------------------------------------
    /**
     * Überprüft, ob zwei Paare die Kriterien für eine Gruppe erfüllen.
     *
     * @param pair1 Das erste Paar.
     * @param pair2 Das zweite Paar.
     * @param group Die Gruppe.
     * @return true, wenn beide Paare die Kriterien erfüllen, ansonsten false.
     */
    public boolean checkCriteriaConformanceGroup(Pair pair1, Pair pair2, Group group) {
        return checkAgeDifferenceGroup(pair1, pair2) &&
                checkSexDiversityGroup(pair2, group) &&
                checkFoodCounter(group, pair2);
    }

    /**
     * Überprüft, ob der Altersunterschied zwischen zwei Paaren innerhalb der vorgegebenen Grenzen liegt.
     *
     * @param pair1 Das erste Paar.
     * @param pair2 Das zweite Paar.
     * @return true, wenn der Altersunterschied innerhalb der Grenzen liegt, ansonsten false.
     */
    public boolean checkAgeDifferenceGroup(Pair pair1, Pair pair2) {

      return Math.abs(pair1.getAgeLevel()- pair2.getAgeLevel()) <= 3;
    }
    
    /**
     * Überprüft, ob die Geschlechtervielfalt in einer Gruppe den Kriterien entspricht.
     *
     * @param pair Das Paar, das zur Gruppe hinzugefügt werden soll.
     * @param group Die Gruppe, zu der das Paar hinzugefügt werden soll.
     * @return true, wenn die Geschlechtervielfalt den Kriterien entspricht, andernfalls false.
     */
    public boolean checkSexDiversityGroup(Pair pair, Group group) {

        int counter = 0;

        for (Pair pair1 : group.getGroup()) {
            if (pair1.getGenderDiversity() == 0.5) counter++;
        }
        return counter <= 1 || pair.getGenderDiversity() != 0.5;
    }

    /**
     * Diese Methode überprüft, dass es höchsten Ein Fleischi/Egali in einer Gruppe mit Veggis/Vegans sich anpassen muss
     *
     * @return true, wenn es ein, drei oder kein Fleischi/Egali in einer Gruppe ist
     */
    public boolean checkFoodCounter(Group group, Pair pair) {
        int countMeat = 0;
        int countVeg = 0;

        // Überprüfen Sie die Essenspräferenz jedes Paares
        for (Pair pairs : group.getGroup()) {
            if (pairs.getFoodPreference().getValue() == 0) {
                countMeat++;
            } else {
                countVeg++;
            }
        }
        if (pair.getFoodPreference().getValue() == 0) {
            countMeat++;
        } else {
            countVeg++;
        }
        // Bedingung: Entweder alle Paare haben den Wert 0
        // oder zwei Paare haben den Wert 1 und/oder 2 und einer den Wert 0
        // oder kein Paar hat den Wert 0
        return (countMeat == 0)  || (countMeat == 1 && countVeg <= 2) || (countMeat >= 2 && countVeg == 0);
    }
    //----------------------------------------------------------------------------------------------------------------------
}