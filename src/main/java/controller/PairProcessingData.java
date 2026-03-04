package controller;

import java.util.ArrayList;
import java.util.List;

/**
 * Enthält die Details eines Paares.
 */
public class PairProcessingData {

    /**
     * Die IDs der Paare, die das Paar bereits getroffen hat.
     */
    private final List<Integer> metPairs;
    /**
     * Die IDs der Gruppen, denen das Paar in der ersten Runde zugeordnet ist.
     */
    private int groupIdRound1;
    /**
     * Die IDs der Gruppen, denen das Paar in der zweiten Runde zugeordnet ist.
     */
    private int groupIdRound2;
    /**
     * Die IDs der Gruppen, denen das Paar in der dritten Runde zugeordnet ist.
     */
    private int groupIdRound3;
    /**
     * Die IDs der Gruppen, denen das Paar in der Chef-Runde zugeordnet ist.
     */
    private int groupIdChefRound;
    /**
     * Die Längen der Pfade, die das Paar in den verschiedenen Gruppen zurückgelegt hat.
     */
    private final List<Double> pathLengthGroups;
    /**
     * Die Länge des Pfades, den das Paar zurückgelegt hat. Der Pfad wird durch die Distanz zwischen den Küchen der
     * beiden Teilnehmer definiert.
     */
    private double pathLength;
    /**
     * Gibt an, ob das Paar bereits gekocht hat.
     */
    private boolean cooked;
    /**
     * Gibt an, ob das Paar gerade kocht.
     */
    private boolean cooking;


    /**
     * Erzeugt ein neues Objekt der Klasse PairProcessingData.
     */
    public PairProcessingData() {

        groupIdRound1 = -1; // Das Paar ist noch keiner Gruppe zugeordnet (Standardwert)
        groupIdRound2 = -1; // Das Paar ist noch keiner Gruppe zugeordnet (Standardwert)
        groupIdRound3 = -1; // Das Paar ist noch keiner Gruppe zugeordnet (Standardwert)
        groupIdChefRound = -1; // Das Paar ist noch keiner Gruppe zugeordnet (Standardwert)
        pathLengthGroups = new ArrayList<>(); // Das Paar hat noch keine Pfade zurückgelegt (Standardwert)
        pathLength = 0.0; // Das Paar hat noch keinen Pfad zurückgelegt (Standardwert)

        cooked = false; // Das Paar hat noch nicht gekocht (Standardwert)
        cooking = false; // Das Paar kocht noch nicht (Standardwert)
        metPairs = new ArrayList<>(); // Das Paar hat noch keine anderen Paare getroffen (Standardwert)
    }


    //Getter und Setter
    //------------------------------------------------------------------------------------------------------------------

    public boolean hasCooked() {
        return cooked;
    }

    public void setCooked(boolean cooked) {
        this.cooked = cooked;
    }

    public boolean isCooking() {
        return cooking;
    }

    public void setCooking(boolean cooking) {
        this.cooking = cooking;
    }

    public List<Integer> getMetPairs() {
        return metPairs;
    }

    public int getGroupIdRound1() {
        return groupIdRound1;
    }

    public void setGroupIdRound1(int groupIdRound1) {
        this.groupIdRound1 = groupIdRound1;
    }

    public int getGroupIdRound2() {
        return groupIdRound2;
    }

    public void setGroupIdRound2(int groupIdRound2) {
        this.groupIdRound2 = groupIdRound2;
    }

    public int getGroupIdRound3() {
        return groupIdRound3;
    }

    public void setGroupIdRound3(int groupIdRound3) {
        this.groupIdRound3 = groupIdRound3;
    }

    public int getGroupIdChefRound() {
        return groupIdChefRound;
    }

    public void setGroupIdChefRound(int groupIdChefRound) {
        this.groupIdChefRound = groupIdChefRound;
    }

    public List<Double> getPathLengthGroups() {
        return pathLengthGroups;
    }

    public double getPathLength() {
        return pathLength;
    }

    public void setPathLength(double pathLength) {
        this.pathLength = pathLength;
    }

    //------------------------------------------------------------------------------------------------------------------
}
