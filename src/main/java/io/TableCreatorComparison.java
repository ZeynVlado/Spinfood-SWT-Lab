package io;

import controller.SystemApplication;
import model.Group;
import model.Pair;
import model.calculation.Metrics;

import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.List;

/**
 * Die Klasse TableCreatorComparison erstellt eine Vergleichstabelle für zwei Paar-Listen oder zwei Gruppen-Listen.
 */
public class TableCreatorComparison {

    /**
     * Die SystemApplication-Instanz, die die Anwendung steuert.
     */
    private final SystemApplication application;

    /**
     * Erstellt eine neue TableCreatorComparison-Instanz mit der gegebenen SystemApplication-Instanz.
     *
     * @param application Die SystemApplication-Instanz.
     */
    public TableCreatorComparison(SystemApplication application) {
        this.application = application;
    }

    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
    //--------------------------------------------------------------- Pair Comparison ------------------------------------------------------------------------------------------------------
    /**
     * Erstellt eine Vergleichstabelle für zwei Paar-Listen.
     * Die Methode erstellt eine DefaultTableModel-Instanz mit den erforderlichen Spaltennamen
     * und fügt dann die Daten für den Vergleich der beiden Listen hinzu.
     *
     * @param list1 Die erste Liste von Paaren.
     * @param list2 Die zweite Liste von Paaren.
     * @return Die erstellte DefaultTableModel-Instanz für den Vergleich.
     */
    public DefaultTableModel createTablePairsComparison(List<Pair> list1, List<Pair> list2) {

        // Spaltennamen für die Vergleichstabelle
        String[] columnNames = {
                "pairs_id_list1", "participant1_name_list1", "participant2_name_list1", "gender_diversity_list1", "age_difference_list1", "food_preference_list1",
                " | pairs_id_list2", "participant1_name_list2", "participant2_name_list2", "gender_diversity_list2", "age_difference_list2", "food_preference_list2"
        };
        // Neue Tabelle erstellen mit den Spaltennamen
        DefaultTableModel tableComparison = new DefaultTableModel(columnNames, 0);

        // Maximale Größe der beiden Listen ermitteln
        int maxSize = Math.max(list1.size(), list2.size());

        // Daten für den Vergleich der beiden Listen hinzufügen
        for (int i = 0; i < maxSize; i++) {
            Object[] rowData = new Object[columnNames.length]; // Array für die Daten einer Zeile
            Pair pair1 = i < list1.size() ? list1.get(i) : null; // Paar aus der ersten Liste
            Pair pair2 = i < list2.size() ? list2.get(i) : null; // Paar aus der zweiten Liste

            if (pair1 != null) {
                rowData[0] = pair1.getPairId(); // Paar-ID aus der ersten Liste
                rowData[1] = pair1.getParticipant1().getName(); // Name des ersten Teilnehmers des Paares aus der ersten Liste
                rowData[2] = pair1.getParticipant2().getName(); // Name des zweiten Teilnehmers des Paares aus der ersten Liste
                rowData[3] = pair1.getGenderDiversity(); // Geschlechtervielfalt im Paar aus der ersten Liste
                rowData[4] = pair1.getAgeDifference(); // Altersunterschied zwischen den Teilnehmern des Paares aus der ersten Liste
                rowData[5] = pair1.getFoodPreference().toString(); // Essenspräferenz des Paares aus der ersten Liste
            }

            if (pair2 != null) {
                rowData[6] = " | " + pair2.getPairId(); // Paar-ID aus der zweiten Liste
                rowData[7] = pair2.getParticipant1().getName(); // Name des ersten Teilnehmers des Paares aus der zweiten Liste
                rowData[8] = pair2.getParticipant2().getName(); // Name des zweiten Teilnehmers des Paares aus der zweiten Liste
                rowData[9] = pair2.getGenderDiversity(); // Geschlechtervielfalt im Paar aus der zweiten Liste
                rowData[10] = pair2.getAgeDifference(); // Altersunterschied zwischen den Teilnehmern des Paares aus der zweiten Liste
                rowData[11] = pair2.getFoodPreference().toString(); // Essenspräferenz des Paares aus der zweiten Liste
            }
            tableComparison.addRow(rowData); // Zeile zur Tabelle hinzufügen (Daten des Paares aus der ersten und zweiten Liste)
        }

        // Statistiken hinzufügen (Anzahl der Paare, Anzahl der Nachfolger, Anzahl der Paare mit Nachfolger, Geschlechtervielfalt, Altersunterschied, Präferenzabweichung)
        tableComparison.addRow(new Object[]{"-----------------", "-----------------", "-----------------", "-----------------", "-----------------", "-----------------", " | ---------------", "-----------------", "-----------------", "-----------------", "-----------------", "-----------------"});
        tableComparison.addRow(new Object[]{"Comparison results:", "for old Pairs", "", "", "", "", " | Comparison results:", "for current Pairs"});

        tableComparison.addRow(new Object[]{
                "Pair quantity: ", list1.size(), "", "", "", "",
                " | Pair quantity: ", list2.size(), "", "", "", "", ""
        });
        tableComparison.addRow(new Object[]{
                "Successor quantity: ", application.getOldSuccessors().size(), "", "", "", "",
                " | Successor quantity: ", application.getSuccessors().size(),
        });
        tableComparison.addRow(new Object[]{
                "Successor pair quantity: ", application.getOldSuccessorPairs().size(), "", "", "", "",
                " | Successor pair quantity: ", application.getSuccessorPairs().size(),
        });
        tableComparison.addRow(new Object[]{
                "Gender diversity: ", Metrics.calculateGenderDiversity(list1), "", "", "", "",
                " | Gender diversity: ", Metrics.calculateGenderDiversity(list2),
        });
        tableComparison.addRow(new Object[]{
                "Age difference: ", Metrics.calculateAverageAgeDifference(list1), "", "", "", "",
                " | Age difference: ", Metrics.calculateAverageAgeDifference(list2),
        });
        tableComparison.addRow(new Object[]{
                "Preference deviation: ", Metrics.calculatePreferenceDeviation(list1), "", "", "", "",
                " | Preference deviation: ", Metrics.calculatePreferenceDeviation(list2),
        });

        return tableComparison;
    }

    //---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
    //--------------------------------------------------------------- Group Comparison ------------------------------------------------------------------------------------------------------
    /**
     * Erstellt eine Vergleichstabelle für zwei Gruppen-Listen.
     * Die Methode erstellt eine DefaultTableModel-Instanz mit den erforderlichen Spaltennamen
     * und fügt dann die Daten für den Vergleich der beiden Listen hinzu.
     *
     * @param oldGroupRound1 Die erste Liste von alten Gruppen für die erste Runde.
     * @param oldGroupRound2 Die zweite Liste von alten Gruppen für die zweite Runde.
     * @param oldGroupRound3 Die dritte Liste von alten Gruppen für die dritte Runde.
     * @param groupRound1    Die erste Liste von aktuellen Gruppen für die erste Runde.
     * @param groupRound2    Die zweite Liste von aktuellen Gruppen für die zweite Runde.
     * @param groupRound3    Die dritte Liste von aktuellen Gruppen für die dritte Runde.
     * @return Die erstellte DefaultTableModel-Instanz für den Vergleich.
     */
    public DefaultTableModel createTableGroupComparison(List<Group> oldGroupRound1, List<Group> oldGroupRound2, List<Group> oldGroupRound3, List<Group> groupRound1, List<Group> groupRound2, List<Group> groupRound3) {

        // Spaltennamen für die Vergleichstabelle
        String[] columnNames1 = {
                "Round", "group_ID", "pair_chef", "next_distance", "sex_diversity", "age_difference", "preference_deviation",
                "pair_guest1", "next_distance", "sex_diversity", "age_difference", "preference_deviation",
                "pair_guest2", "next_distance", "sex_diversity", "age_difference", "preference_deviation", "path_length",
                "| Round", "group_ID", "pair_chef", "next_distance", "sex_diversity", "age_difference", "preference_deviation",
                "pair_guest1", "next_distance", "sex_diversity", "age_difference", "preference_deviation",
                "pair_guest2", "next_distance", "sex_diversity", "age_difference", "preference_deviation", "path_length"
        };

        // Neue Tabelle erstellen mit den Spaltennamen
        DefaultTableModel tableComparison = new DefaultTableModel(columnNames1, 0);

        // Rundenweise Vergleich der Gruppen
        addRowGroupRound(1, oldGroupRound1, oldGroupRound2, oldGroupRound3, groupRound1, groupRound2, groupRound3, tableComparison);
        addRowGroupRound(2, oldGroupRound1, oldGroupRound2, oldGroupRound3, groupRound1, groupRound2, groupRound3, tableComparison);
        addRowGroupRound(3, oldGroupRound1, oldGroupRound2, oldGroupRound3, groupRound1, groupRound2, groupRound3, tableComparison);


        List<Pair> pairs = new ArrayList<>();
        List<Pair> oldPairs = new ArrayList<>();

        for (Group group : application.getGroups()) { // Alle Paare aus der aktuellen Gruppe hinzufügen
            pairs.addAll(group.getGroup());
        }
        for (Group group : application.getOldGroups()) { // Alle Paare aus der alten Gruppe hinzufügen
            oldPairs.addAll(group.getGroup());
        }

        // Statistiken hinzufügen (Anzahl der Gruppen, Länge der Gruppen, Anzahl der Nachfolger-Paare, Präferenzabweichung)
        tableComparison.addRow(new Object[]{"-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "| ------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------"});
        tableComparison.addRow(new Object[]{"Comparison results:", "for old Group", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "| Comparison results:", "for current Group", "", "", ""});

        // Statistiken für die Gruppen hinzufügen
        tableComparison.addRow(new Object[]{
                "Groups in each", " Round: ", application.getOldGroups().size() / 3, "", "", "", "", "", "", "", "", "", "", "", "", "", "", "",
                "| Groups in each", " Round: ", application.getGroups().size() / 3, "", "", "", "", ""
        });
        tableComparison.addRow(new Object[]{
                "Number of ", "successor pairs:", application.getOldSuccessorPairs().size(), "", "", "", "", "", "", "", "", "", "", "", "", "", "", "",
                "| Number of ", "successor pairs:", application.getSuccessorPairs().size(), "", "", "", "", ""
        });
        tableComparison.addRow(new Object[]{
                "Group Length Mean", "Value: ", Metrics.calculateMeanLengthGroup(application.getOldGroups()), "", "", "", "", "", "", "", "", "", "", "", "", "", "", "",
                "| Group Length Mean", "Value: ", Metrics.calculateMeanLengthGroup(application.getGroups()), "", "", "", "", ""
        });
        tableComparison.addRow(new Object[]{
                "Group Standard", "Deviation Length: ", Metrics.calculateDeviationLengthGroup(application.getOldGroups()), "", "", "", "", "", "", "", "", "", "", "", "", "", "", "",
                "| Group Standard", "Deviation Length: ", Metrics.calculateDeviationLengthGroup(application.getGroups()), "", "", "", "", ""
        });
        tableComparison.addRow(new Object[]{
                "Preference deviation: ", Metrics.calculatePreferenceDeviation(oldPairs), "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "",
                "| Preference deviation: ", Metrics.calculatePreferenceDeviation(pairs), "", "", "", "", ""
        });
        tableComparison.addRow(new Object[]{
                "AgeLevel deviation: ", Metrics.calculateAgeLevelDeviation(oldPairs), "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "",
                "| AgeLevel deviation: ", Metrics.calculateAgeLevelDeviation(pairs), "", "", "", "", ""
        });
        tableComparison.addRow(new Object[]{
                "SexDiversity deviation: ", Metrics.calculateSexLevelDeviation(oldPairs), "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "",
                "| SexDiversity deviation: ", Metrics.calculateSexLevelDeviation(pairs), "", "", "", "", ""
        });

        return tableComparison;
    }

    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
    //--------------------------------------------------------------- Hilfsmethoden --------------------------------------------------------------------------------------------------------
    /**
     * Fügt Zeilen für eine bestimmte Runde in die Tabelle hinzu.
     *
     * @param round           Die Runde, für die die Zeilen hinzugefügt werden sollen.
     * @param oldGroupRound1  Die erste Liste von alten Gruppen für die erste Runde.
     * @param oldGroupRound2  Die zweite Liste von alten Gruppen für die zweite Runde.
     * @param oldGroupRound3  Die dritte Liste von alten Gruppen für die dritte Runde.
     * @param groupRound1     Die erste Liste von aktuellen Gruppen für die erste Runde.
     * @param groupRound2     Die zweite Liste von aktuellen Gruppen für die zweite Runde.
     * @param groupRound3     Die dritte Liste von aktuellen Gruppen für die dritte Runde.
     * @param tableComparison Das DefaultTableModel, dem die Zeilen hinzugefügt werden sollen.
     */
    public void addRowGroupRound(int round, List<Group> oldGroupRound1, List<Group> oldGroupRound2, List<Group> oldGroupRound3, List<Group> groupRound1, List<Group> groupRound2, List<Group> groupRound3, DefaultTableModel tableComparison) {

        List<Group> oldGroups = switch (round) { // Alte Gruppen für die gegebene Runde
            case 1 -> oldGroupRound1;
            case 2 -> oldGroupRound2;
            default -> oldGroupRound3;
        };

        List<Group> currentGroups = switch (round) { // Aktuelle Gruppen für die gegebene Runde
            case 1 -> groupRound1;
            case 2 -> groupRound2;
            default -> groupRound3;
        };

        // Daten für den Vergleich der beiden Gruppen hinzufügen (für jede Gruppe in der alten und aktuellen Liste)
        for (int i = 0; i < Math.max(oldGroups.size(), currentGroups.size()); i++) {
            Group oldGroup = i < oldGroups.size() ? oldGroups.get(i) : null;
            Group currentGroup = i < currentGroups.size() ? currentGroups.get(i) : null;

            Object[] row = new Object[36];
            int index = 0;

            // Daten der alten Gruppe hinzufügen
            if (oldGroup != null) {

                row[index++] = round; // Runde der alten Gruppe
                row[index++] = oldGroup.getGroupId(); // Gruppen-ID der alten Gruppe
                row[index++] = oldGroup.getGroup().get(0).getPairId(); // Paar-ID des Chef-Paares der alten Gruppe
                row[index++] = calculateNextDistance(oldGroup, round)[0]; // Distanz zum nächsten Paar für das Chef-Paar der alten Gruppe
                row[index++] = oldGroup.getGroup().get(0).getGenderDiversity(); // Geschlechtervielfalt des Chef-Paares der alten Gruppe
                row[index++] = oldGroup.getGroup().get(0).getAgeDifference(); // Altersunterschied der Teilnehmer des Chef-Paares der alten Gruppe
                row[index++] = oldGroup.getGroup().get(0).getFoodPreference().toString(); // Essenspräferenz des Chef-Paares der alten Gruppe
                row[index++] = oldGroup.getGroup().get(1).getPairId(); // Paar-ID des ersten Gast-Paares der alten Gruppe
                row[index++] = calculateNextDistance(oldGroup, round)[1]; // Distanz zum nächsten Paar für das erste Gast-Paar der alten Gruppe
                row[index++] = oldGroup.getGroup().get(1).getGenderDiversity(); // Geschlechtervielfalt des ersten Gast-Paares der alten Gruppe
                row[index++] = oldGroup.getGroup().get(1).getAgeDifference(); // Altersunterschied der Teilnehmer des ersten Gast-Paares der alten Gruppe
                row[index++] = oldGroup.getGroup().get(1).getFoodPreference().toString(); // Essenspräferenz des ersten Gast-Paares der alten Gruppe
                row[index++] = oldGroup.getGroup().get(2).getPairId(); // Paar-ID des zweiten Gast-Paares der alten Gruppe
                row[index++] = calculateNextDistance(oldGroup, round)[2]; // Distanz zum nächsten Paar für das zweite Gast-Paar der alten Gruppe
                row[index++] = oldGroup.getGroup().get(2).getGenderDiversity(); // Geschlechtervielfalt des zweiten Gast-Paares der alten Gruppe
                row[index++] = oldGroup.getGroup().get(2).getAgeDifference(); // Altersunterschied der Teilnehmer des zweiten Gast-Paares der alten Gruppe
                row[index++] = oldGroup.getGroup().get(2).getFoodPreference().toString(); // Essenspräferenz des zweiten Gast-Paares der alten Gruppe
                row[index++] = oldGroup.getRouteLength(); // Länge der Route der alten Gruppe

            } else { // Wenn keine alte Gruppe vorhanden ist, leere Felder hinzufügen
                for (int j = 0; j < 18; j++) row[index++] = "";
            }

            // Daten der aktuellen Gruppe hinzufügen
            if (currentGroup != null) {
                row[index++] = " | " + round; // Runde der aktuellen Gruppe
                row[index++] = currentGroup.getGroupId(); // Gruppen-ID der aktuellen Gruppe
                row[index++] = currentGroup.getGroup().get(0).getPairId(); // Paar-ID des Chef-Paares der aktuellen Gruppe
                row[index++] = calculateNextDistance(currentGroup, round)[0]; // Distanz zum nächsten Paar für das Chef-Paar der aktuellen Gruppe
                row[index++] = currentGroup.getGroup().get(0).getGenderDiversity(); // Geschlechtervielfalt des Chef-Paares der aktuellen Gruppe
                row[index++] = currentGroup.getGroup().get(0).getAgeDifference(); // Altersunterschied der Teilnehmer des Chef-Paares der aktuellen Gruppe
                row[index++] = currentGroup.getGroup().get(0).getFoodPreference().toString(); // Essenspräferenz des Chef-Paares der aktuellen Gruppe
                row[index++] = currentGroup.getGroup().get(1).getPairId(); // Paar-ID des ersten Gast-Paares der aktuellen Gruppe
                row[index++] = calculateNextDistance(currentGroup, round)[1]; // Distanz zum nächsten Paar für das erste Gast-Paar der aktuellen Gruppe
                row[index++] = currentGroup.getGroup().get(1).getGenderDiversity(); // Geschlechtervielfalt des ersten Gast-Paares der aktuellen Gruppe
                row[index++] = currentGroup.getGroup().get(1).getAgeDifference(); // Altersunterschied der Teilnehmer des ersten Gast-Paares der aktuellen Gruppe
                row[index++] = currentGroup.getGroup().get(1).getFoodPreference().toString(); // Essenspräferenz des ersten Gast-Paares der aktuellen Gruppe
                row[index++] = currentGroup.getGroup().get(2).getPairId(); // Paar-ID des zweiten Gast-Paares der aktuellen Gruppe
                row[index++] = calculateNextDistance(currentGroup, round)[2]; // Distanz zum nächsten Paar für das zweite Gast-Paar der aktuellen Gruppe
                row[index++] = currentGroup.getGroup().get(2).getGenderDiversity(); // Geschlechtervielfalt des zweiten Gast-Paares der aktuellen Gruppe
                row[index++] = currentGroup.getGroup().get(2).getAgeDifference(); // Altersunterschied der Teilnehmer des zweiten Gast-Paares der aktuellen Gruppe
                row[index++] = currentGroup.getGroup().get(2).getFoodPreference().toString(); // Essenspräferenz des zweiten Gast-Paares der aktuellen Gruppe
                row[index] = currentGroup.getRouteLength(); // Länge der Route der aktuellen Gruppe

            } else { // Wenn keine aktuelle Gruppe vorhanden ist, leere Felder hinzufügen
                for (int j = 0; j < 18; j++) row[index++] = "";
            }
            tableComparison.addRow(row);
        }
    }
    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
    /**
     * Berechnet die Distanz zum nächsten Paar für die gegebene Gruppe und Runde.
     *
     * @param group       Die Gruppe, für die die Distanz berechnet werden soll.
     * @param round       Die Runde, für die die Distanz berechnet werden soll.
     * @return Ein Array mit den Distanzen zum nächsten Paar für das Chef-Paar und die beiden Gast-Paare.
     */
    public double[] calculateNextDistance(Group group, int round) {

        double chefNextDistance, guestNextDistance1, guestNextDistance2; // Distanzen zum nächsten Paar für das Chef-Paar und die beiden Gast-Paare

        if (round == 1) { // Distanzen für die erste Runde berechnen (Distanz zum nächsten Paar für das Chef-Paar und die beiden Gast-Paare)
            chefNextDistance = Math.abs(group.getGroup().get(0).getPairProcessingData().getPathLengthGroups().get(0) - group.getGroup().get(0).getPairProcessingData().getPathLengthGroups().get(1));
            guestNextDistance1 = Math.abs(group.getGroup().get(1).getPairProcessingData().getPathLengthGroups().get(0) - group.getGroup().get(0).getPairProcessingData().getPathLengthGroups().get(1));
            guestNextDistance2 = Math.abs(group.getGroup().get(2).getPairProcessingData().getPathLengthGroups().get(0) - group.getGroup().get(0).getPairProcessingData().getPathLengthGroups().get(1));
            return new double[]{chefNextDistance, guestNextDistance1, guestNextDistance2};

        } else if (round == 2) { // Distanzen für die zweite Runde berechnen (Distanz zum nächsten Paar für das Chef-Paar und die beiden Gast-Paare)
            chefNextDistance = Math.abs(group.getGroup().get(0).getPairProcessingData().getPathLengthGroups().get(1) - group.getGroup().get(0).getPairProcessingData().getPathLengthGroups().get(2));
            guestNextDistance1 = Math.abs(group.getGroup().get(1).getPairProcessingData().getPathLengthGroups().get(1) - group.getGroup().get(0).getPairProcessingData().getPathLengthGroups().get(2));
            guestNextDistance2 = Math.abs(group.getGroup().get(2).getPairProcessingData().getPathLengthGroups().get(0) - group.getGroup().get(0).getPairProcessingData().getPathLengthGroups().get(2));
            return new double[]{chefNextDistance, guestNextDistance1, guestNextDistance2};
        }
        return new double[]{0, 0, 0};
    }
    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
}
