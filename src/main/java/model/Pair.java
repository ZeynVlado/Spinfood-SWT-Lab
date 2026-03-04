package model;

import model.calculation.Metrics;
import controller.PairProcessingData;

import java.util.Objects;

/**
 * Ein Paar besteht aus zwei Teilnehmern, die sich für das gemeinsame Kochen zusammenfinden.
 */
public class Pair {
    /**
     * Der erste Teilnehmer des Paares.
     */
    private Participant participant1;
    /**
     * Der zweite Teilnehmer des Paares.
     */
    private Participant participant2;
    /**
     * Die ID des Paares.
     */
    private int pairId;
    /**
     * Gibt an, ob das Paar bereits registriert ist.
     */
    private boolean pairedRegistered;
    /**
     * Die Essenspräferenzen des Paares.
     */
    private final FoodPreferenceVariability foodPreference;
    /**
     * Die Abweichung der Vorlieben des Paares.
     */
    private final int preferenceDeviation;
    /**
     * Die Geschlechterdiversität des Paares.
     */
    private final double genderDiversity;
    /**
     * Der Altersunterschied des Paares.
     */
    private final int ageDifference;
    /**
     * Der Alterslevel des Paares.
     */
    private final int ageLevel;
    /**
     * Die Kücheninformationen des Paares (Ort und Etage).
     */
    private Kitchen kitchen;
    /**
     * Der Teilnehmer, der die Küche stellt.
     * 1: participant1
     * 2: participant2
     */
    private int kitchenProvider;
    /**
     * Die Details des Paares.
     * Diese enthalten Informationen über den Pfad des Paares, ob das Paar bereits gekocht hat,
     * ob das Paar gerade kocht, die Länge des Pfades und alle wichtigen Informationen über die Gruppenzugehörigkeit.
     * Diese Informationen werden während der Ausführung des Programms aktualisiert.
     * Sie werden in der Klasse PairProcessingData gespeichert.
     * @see PairProcessingData
     */
    private final PairProcessingData pairProcessingData;

    /**
     * Erstellt ein Paar aus zwei Teilnehmern.
     *
     * @param participant1 Der erste Teilnehmer des Paares.
     * @param participant2 Der zweite Teilnehmer des Paares.
     */
    public Pair(Participant participant1, Participant participant2) {

        // Setzt die Teilnehmer des Paares
        this.participant1 = participant1;
        this.participant2 = participant2;

        // Berechnet und setzt die Essenspräferenz des Paares
        foodPreference = Metrics.calculateFoodPreferencePair(this.participant1, this.participant2);

        // Berechnet und setzt die Abweichung der Vorlieben des Paares
        preferenceDeviation = Metrics.calculatePreferenceDeviationPair(this.participant1, this.participant2);

        // Berechnet und setzt die Geschlechterdiversität des Paares
        genderDiversity = Metrics.calculateGenderDiversityPair(this.participant1, this.participant2);

        // Berechnet und setzt den Altersunterschied des Paares
        ageDifference = Metrics.calculateAgeDifferencePair(this.participant1, this.participant2);

        // Berechnet und setzt den Alterslevel des Paares
        ageLevel = Metrics.calculateMeanAgeLevelPair(participant1, participant2);

        pairId = -1; // Das Paar hat noch keine ID (Standardwert)
        pairedRegistered = false; // Das Paar ist noch nicht registriert (Standardwert)

        kitchen = setKitchen(); // Setzt die Küche des Paares

        // Initialisiert die PairDetails des Paares
        this.pairProcessingData = new PairProcessingData();
    }

    /**
     * Überprüft, ob dieses Paar gleich einem anderen Paar ist.
     *
     * @param o das zu überprüfende Objekt
     * @return true, wenn die Paare gleich sind, sonst false
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Pair pair = (Pair) o;
        return pairId == pair.pairId;
    }

    /**
     * Berechnet den Hashcode für dieses Paar.
     *
     * @return der berechnete Hashcode
     */
    @Override
    public int hashCode() {
        return Objects.hash(pairId);
    }

    //Getter und Setter
    //------------------------------------------------------------------------------------------------------------------
    public PairProcessingData getPairProcessingData() {
        return pairProcessingData;
    }

    public Participant getParticipant1() {
        return participant1;
    }

    public Participant getParticipant2() {
        return participant2;
    }

    public void setParticipant1(Participant participant1) {
        this.participant1 = participant1;
    }

    public void setParticipant2(Participant participant2) {
        this.participant2 = participant2;
    }

    public int getPairId() {
        return pairId;
    }

    public void setPairID(int pairID) {
        this.pairId = pairID;
    }

    public boolean isPairedRegistered() {
        return pairedRegistered;
    }

    public void setPairedRegistered(boolean pairedRegistered) {
        this.pairedRegistered = pairedRegistered;
    }

    public Kitchen getKitchen() {
        return kitchen;
    }

    public Kitchen setKitchen() {
        if (participant1.isKitchenOwner()) {
            kitchenProvider = 1;
            return participant1.getKitchen();
        } else {
            kitchenProvider = 2;
            return participant2.getKitchen();
        }
    }

    public int getKitchenProvider() {
        return kitchenProvider;
    }

    public void setKitchenProvider(int kitchenProvider) {
        if (kitchenProvider == 1) {
            this.kitchenProvider = kitchenProvider;
            this.kitchen = participant1.getKitchen();
        } else {
            this.kitchenProvider = kitchenProvider;
            this.kitchen = participant2.getKitchen();
        }
    }

    public FoodPreferenceVariability getFoodPreference() {
        return foodPreference;
    }

    public int getPreferenceDeviation() {
        return preferenceDeviation;
    }

    public double getGenderDiversity() {
        return genderDiversity;
    }

    public int getAgeDifference() {
        return ageDifference;
    }

    public int getAgeLevel() {
        return ageLevel;
    }
    //------------------------------------------------------------------------------------------------------------------

    /**
     * Gibt eine String-Repräsentation dieses Paares zurück.
     *
     * @return Eine String-Repräsentation dieses Paares.
     */
    @Override
    public String toString() {
        return "\n" +  "participant1= {" + getParticipant1() + "}," + "\n" + "participant2= {" + getParticipant2() + "}," + "\n" +
                "PairInfos: (" +
                "pairId= " + getPairId() +
                ", pairedRegistered= " + isPairedRegistered() +
                ", foodPreference= " + getFoodPreference() +
                ", preferenceDeviation= " + getPreferenceDeviation() +
                ", genderDiversity= " + getGenderDiversity() +
                ", ageDifference= " + getAgeDifference() +
                ", ageLevel= " + getAgeLevel() +
                ", pathLengthGroups= " + getPairProcessingData().getPathLengthGroups() +
                ", pathLength= " + getPairProcessingData().getPathLength() +
                ", cooked= " + getPairProcessingData().hasCooked() +
                ", cooking= " + getPairProcessingData().isCooking() +
                ", kitchenProvider= " + getKitchenProvider() + ", " + getKitchen() + ")";
    }
}
