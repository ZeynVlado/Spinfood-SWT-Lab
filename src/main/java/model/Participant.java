package model;

import model.calculation.Metrics;

/**
 * Repräsentiert einen Teilnehmer.
 * Ein Teilnehmer hat eine ID, einen Namen, ein Alter, ein Geschlecht, eine Vorliebe bezüglich Essen, eine Küche und einen Küchenstatus.
 * Ein Teilnehmer kann eine Küche besitzen und bereits gepaart sein.
 * Ein Teilnehmer hat ein Alterslevel, das anhand des Alters berechnet wird.
 */
public class Participant {

    /**
     * Die ID des Teilnehmers.
     */
    private final String id;
    /**
     * Der Name des Teilnehmers.
     */
    private final String name;
    /**
     * Die Vorliebe des Teilnehmers bezüglich Essen.
     */
    private final FoodPreferenceVariability foodPreference;
    /**
     * Das Alter des Teilnehmers.
     */
    private final double age;
    /**
     * Das Geschlecht des Teilnehmers.
     */
    private final SexVariability sex;
    /**
     * Das Alterslevel des Teilnehmers.
     */
    private final int ageLevel;
    /**
     * Der Status von Küche des Teilnehmers, ob vorhanden ist.
     */
    private final KitchenStatus kitchenStatus;
    /**
     * Die Kücheninformationen des Teilnehmers.
     */
    private final Kitchen kitchen;
    /**
     * Gibt an, ob der Teilnehmer eine Küche besitzt.
     */
    private final boolean isKitchenOwner;
    /**
     * Gibt an, ob der Teilnehmer bereits gepaart ist.
     */
    private boolean isPaired;

    /**
     * Erstellt einen neuen Teilnehmer mit den angegebenen Attributen.
     *
     * @param id             Die ID des Teilnehmers.
     * @param name           Der Name des Teilnehmers.
     * @param foodPreference Die Vorliebe des Teilnehmers bezüglich Essen.
     * @param age            Das Alter des Teilnehmers.
     * @param sex            Das Geschlecht des Teilnehmers.
     * @param kitchenStatus  Der Status der Küche.
     * @param kitchen        Die Kücheninformationen des Teilnehmers.
     */
    public Participant(String id, String name, String foodPreference, double age, String sex, String kitchenStatus, Kitchen kitchen) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.sex = SexVariability.defineSex(sex);
        this.kitchenStatus = KitchenStatus.defineKitchenStatus(kitchenStatus);
        this.kitchen = kitchen;
        this.foodPreference = FoodPreferenceVariability.definePreferenceParticipant(foodPreference);
        isKitchenOwner = kitchen != null;
        ageLevel = Metrics.calculateAgeLevelParticipant(age);
        isPaired = false;
    }

    /**
     * Gibt die ID des Teilnehmers zurück.
     *
     * @return Die ID des Teilnehmers.
     */
    public String getId() {
        return id;
    }

    /**
     * Gibt den Namen des Teilnehmers zurück.
     *
     * @return Der Name des Teilnehmers.
     */
    public String getName() {
        return name;
    }

    /**
     * Gibt das Alter des Teilnehmers zurück.
     *
     * @return Das Alter des Teilnehmers.
     */
    public double getAge() {
        return age;
    }

    /**
     * Gibt das Alterslevel des Teilnehmers zurück.
     *
     * @return Das Alterslevel des Teilnehmers.
     */
    public int getAgeLevel() {
        return ageLevel;
    }

    /**
     * Gibt die Essensvorliebe des Teilnehmers zurück.
     *
     * @return Die Essensvorliebe des Teilnehmers.
     */
    public FoodPreferenceVariability getFoodPreference() {
        return foodPreference;
    }

    /**
     * Gibt das Geschlecht des Teilnehmers zurück.
     *
     * @return Das Geschlecht des Teilnehmers.
     */
    public SexVariability getSex() {
        return sex;
    }

    /**
     * Gibt die Kücheninformationen (Ort und Etage der Küche) des Teilnehmers zurück.
     *
     * @return Die Kücheninformationen des Teilnehmers.
     */
    public Kitchen getKitchen() {
        return kitchen;
    }

    /**
     * Gibt den Status der Küche zurück.
     *
     * @return Der Status der Küche.
     */
    public KitchenStatus getKitchenStatus() {
        return kitchenStatus;
    }

    /**
     * Gibt ob der Teilnehmer eine Küche besitzt.
     *
     * @return true, wenn der Teilnehmer eine Küche besitzt, ansonsten false.
     */
    public boolean isKitchenOwner() {
        return isKitchenOwner;
    }

    /**
     * Gibt an, ob der Teilnehmer bereits gepaart ist.
     *
     * @return true, wenn der Teilnehmer bereits gepaart ist, ansonsten false.
     */
    public boolean isPaired() {
        return isPaired;
    }

    /**
     * Setzt den Pair status des Teilnehmers, ob er gepaart ist.
     *
     * @param isPaired true, wenn der Teilnehmer bereits gepaart ist, ansonsten false.
     */
    public void setPaired(boolean isPaired) {
        this.isPaired = isPaired;
    }

    /**
     * Gibt eine String-Repräsentation des Teilnehmers zurück.
     *
     * @return Eine String-Repräsentation des Teilnehmers.
     */
    @Override
    public String toString() {
        return "ID='" + id + "', Name='" + name + "', FoodPreference='" + foodPreference +
                "', Age='" + age + "', Sex='" + sex + "', KitchenStatus='" + kitchenStatus +
                (kitchen != null ? ", " + kitchen : ", Kitchen='null'") + "', AgeLevel='" + ageLevel +
                "', KitchenOwner='" + isKitchenOwner + "', Paired='" + isPaired + "'";
    }
}
