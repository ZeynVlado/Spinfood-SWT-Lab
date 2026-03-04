package model;

import model.calculation.Metrics;
import java.util.ArrayList;
import java.util.List;

/**
 * Repräsentiert eine Gruppe von drei Paaren.
 */
public class Group {

    /**
     * Die Liste der Paare in der Gruppe.
     */
    private final List<Pair> group;
    /**
     * Die Altersdifferenz in der Gruppe.
     */
    private final int ageDifference;
    /**
     * Die Geschlechtsvielfalt in der Gruppe.
     */
    private final int sexDiversity;
    /**
     * Die Präferenzabweichung in der Gruppe.
     */
    private final int preferenceDeviation;
    /**
     * Die Weglänge der Gruppe.
     */
    private double routeLength;
    /**
     * Die ID der Gruppe.
     */
    private int groupId;

    /**
     * Erstellt eine neue Gruppe.
     * Die Liste muss genau drei Paare enthalten.
     */
    public Group() {
        group = new ArrayList<>();
        ageDifference = 0;
        sexDiversity = 0;
        preferenceDeviation = 0;
        routeLength = 0.0;
        groupId = 0;
    }

    /**
     * Setzt das Alter, das Geschlecht und die Nahrungspräferenz der Gruppe.
     * Berechnet die Altersunterschiede, die Geschlechtsdiversität und die Präferenzabweichung in der Gruppe.
     */
    public void setAgeSexFood() {
        Metrics.calculateAgeDifferenceGroup(group);
        Metrics.calculateSexDiversityGroup(group);
        Metrics.calculateFoodPreferenceGroup(group);
    }

    /**
     * Gibt die Liste der Paare in der Gruppe zurück.
     *
     * @return Die Liste der Paare in der Gruppe.
     */
    public List<Pair> getGroup() {
        return group;
    }

    /**
     * Gibt die Gruppe ID zurück.
     * @return Die GruppenID.
     */
    public int getGroupId() {
        return groupId;
    }

    /**
     * Setzt die ID der Gruppe.
     *
     * @param groupId Die ID der Gruppe.
     */
    public void setGroupId(int groupId) {
        this.groupId = groupId;
    }

    /**
     * Checkt, ob ein Paar in der Gruppe ist.
     * @param pair Das Paar, das gecheckt werden soll.
     * @return true, wenn das Paar anhand der ID in der Gruppe ist, sonst false.
     */
    public boolean containsPair(Pair pair) {
        return group.stream().anyMatch(p -> p.getPairId() == pair.getPairId());
    }

    /**
     * Gibt die Weglänge der Gruppe zurück.
     * @return Die Weglänge der Gruppe.
     */
    public double getRouteLength() {
        return routeLength;
    }

    /**
     * Setzt die Weglänge der Gruppe.
     *
     * @param routeLength Die Weglänge der Gruppe.
     */
    public void setRouteLength(double routeLength) {
        this.routeLength = routeLength;
    }

    /**
     * Gibt eine String-Repräsentation der Gruppe zurück.
     *
     * @return Eine String-Repräsentation der Gruppe.
     */
    @Override
    public String toString() {
        if (group.size() < 3) {
            throw new IllegalArgumentException("Gruppe muss aus 3 Paaren bestehen.");
        }
        return "\npair1:" + group.get(0) + "\n\npair2:" + group.get(1) + "\n\npair3:" + group.get(2) + "\n" +
                "\nGroupInfos: (" +
                "AgeDifference: " + ageDifference +
                ", SexDiversity: " + sexDiversity +
                ", PreferenceDeviation: " + preferenceDeviation +
                ", RouteLength: " + routeLength +
                ", GroupId: " + groupId + ")";
    }
}
