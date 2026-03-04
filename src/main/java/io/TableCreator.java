package io;

import controller.SystemApplication;
import model.calculation.Metrics;
import model.Group;
import model.Pair;
import model.Participant;

import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Die Klasse TableCreator erstellt Tabellen für die Paar- und Gruppensicht.
 * Die Klasse enthält Methoden zum Erstellen von Tabellen für die Paar- und Gruppensicht,
 * die die erforderlichen Spaltennamen und Daten enthalten.
 * Die Tabellen enthalten auch zusätzliche statistische Informationen.
 */
public class TableCreator {
    /**
     * Die SystemApplication-Instanz, die die Anwendung enthält.
     */
    private final SystemApplication application;
    /**
     * Die DefaultTableModel-Instanz für die Paar sicht.
     */
    private DefaultTableModel tablePairs;
    /**
     * Die DefaultTableModel-Instanz für den Export von Paaren.
     */
    private DefaultTableModel tablePairsExport;

    /**
     * Erstellt eine neue TableCreator-Instanz mit der angegebenen SystemApplication.
     *
     * @param application Die SystemApplication-Instanz, die die Anwendung enthält.
     */
    public TableCreator(SystemApplication application) {
        this.application = application;
    }

    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
    //--------------------------------------------------------------- Pair View Table ------------------------------------------------------------------------------------------------------
    /**
     * Erstellt eine Tabelle für die Paar sicht.
     * Die Methode erstellt eine DefaultTableModel-Instanz mit den erforderlichen Spaltennamen
     * und fügt dann die Daten für jedes Paar sowie zusätzliche Statistiken hinzu.
     *
     * @return Die erstellte DefaultTableModel-Instanz.
     */
    public DefaultTableModel createTablePairsView() {

        // Spaltennamen für die Tabelle
        String[] columnNames = {
                "participant1_name", "participant2_name", "is_successor", "gender_diversity", "age_difference", "food_preference"
        };
        // neue Tabelle erstellen mit den Spaltennamen
        tablePairs = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Alle Zellen sind nicht bearbeitbar
            }
        };

        // Daten für jedes Paar hinzufügen
        for (Pair pair : application.getPairs()) {
            String participant1Name = pair.getParticipant1().getName(); //Name des ersten Teilnehmers
            String participant2Name = pair.getParticipant2().getName(); //Name des zweiten Teilnehmers
            boolean isSuccessor = false; //ist kein Nachfolger
            double gender_diversity = pair.getGenderDiversity(); //Geschlechterdiversität des Paares
            double age_difference = pair.getAgeDifference(); //Altersunterschied des Paares
            String foodPreference = pair.getFoodPreference().toString(); //Lebensmittelpräferenz des Paares

            tablePairs.addRow(new Object[]{ //Zeile zur Tabelle hinzufügen
                    participant1Name, participant2Name, isSuccessor, gender_diversity, age_difference, foodPreference,
            });
        }

        // Trennlinie und Nachfolger hinzufügen
        tablePairs.addRow(new Object[]{"-----------------------", "----------------------", "-----------------------", "----------------------", "----------------------", "----------------------"});
        tablePairs.addRow(new Object[]{"successors:"});
        addRowSuccessors(); // Daten für die Nachfolger hinzufügen
        tablePairs.addRow(new Object[]{"-----------------------", "----------------------", "-----------------------", "----------------------", "----------------------", "----------------------"});

        // Zusätzliche Statistiken hinzufügen (Anzahl der Paare, Nachfolger, Nachfolgerpaare, Geschlechterdiversität, Altersunterschied, Präferenzabweichung)
        tablePairs.addRow(new Object[]{
                "Pair quantity: ", application.getPairs().size()
        });
        tablePairs.addRow(new Object[]{
                "Successor quantity: ", (application.getSuccessors().size())
        });
        tablePairs.addRow(new Object[]{
                "Successor pair quantity: ", (application.getSuccessorPairs().size())
        });
        tablePairs.addRow(new Object[]{
                "Gender diversity: ", Metrics.calculateGenderDiversity(application.getPairs())
        });
        tablePairs.addRow(new Object[]{
                "Age difference: ", Metrics.calculateAverageAgeDifference(application.getPairs())
        });
        tablePairs.addRow(new Object[]{
                "Preference deviation: ", Metrics.calculatePreferenceDeviation(application.getPairs())
        });
        tablePairs.addRow(new Object[]{"-----------------------", "----------------------", "-----------------------", "----------------------", "----------------------", "----------------------"});
        return tablePairs;
    }

    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
    //--------------------------------------------------------------- Group View Table -----------------------------------------------------------------------------------------------------
    /**
     * Erstellt eine Tabelle für die Gruppensicht.
     * Die Methode erstellt eine DefaultTableModel-Instanz mit den erforderlichen Spaltennamen
     * und fügt dann die Daten für die verschiedenen Runden und zusätzliche Statistiken hinzu.
     *
     * @return Die erstellte DefaultTableModel-Instanz.
     */
    public DefaultTableModel createTableGroupsView() {

        // Spaltennamen für die Tabelle
        String[] columnNames = {
                "Round", "group_ID", "pair_chef", "sex_diversity", "age_difference", "preference_deviation", "next_distance",
                "pair_guest1", "sex_diversity", "age_difference", "preference_deviation", "next_distance",
                "pair_guest2", "sex_diversity", "age_difference", "preference_deviation", "next_distance", "path_length"
        };
        // Neue Tabelle erstellen
        tablePairs = new DefaultTableModel(columnNames, 0) {
        @Override
        public boolean isCellEditable(int row, int column) { // Alle Zellen nicht bearbeitbar machen
            return false;
        }
    };
        // Daten für jede Runde hinzufügen
        addRowGroupRound(1); //Runde 1
        addRowGroupRound(2); //Runde 2
        addRowGroupRound(3); //Runde 3

        // Trennlinie und Nachfolger hinzufügen
        tablePairs.addRow(new Object[]{"----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------"," ----------------", "----------------", "----------------", "----------------", "----------------", "----------------"});
        tablePairs.addRow(new Object[]{"successors:"});
        addRowSuccessors(); // Daten für die Nachfolger hinzufügen
        tablePairs.addRow(new Object[]{"----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------"," ----------------", "----------------", "----------------", "----------------", "----------------", "----------------"});

        // Statistiken für die Gruppen hinzufügen
        // (Anzahl der Gruppen, Gruppenlänge, Standardabweichung der Gruppenlänge, Anzahl der Nachfolgerpaare, Präferenzabweichung)
        List<Pair> pairs = new ArrayList<>();
        for (Group group : application.getGroups()) {
            pairs.addAll(group.getGroup());
        }
        tablePairs.addRow(new Object[]{
                "Groups in each", " Round: ", application.getGroups().size() / 3,
        });
        tablePairs.addRow(new Object[]{
                "Number of ", "successor pairs: ", application.getSuccessorPairs().size(),
        });
        tablePairs.addRow(new Object[]{
                "Group Length Mean", "Value: ", Metrics.calculateMeanLengthGroup(application.getGroups()),
        });
        tablePairs.addRow(new Object[]{
                "Group Standard", "Deviation Length: ", Metrics.calculateDeviationLengthGroup(application.getGroups()),
        });
        tablePairs.addRow(new Object[]{
                "Preference deviation: ", Metrics.calculatePreferenceDeviation(pairs),
        });
        tablePairs.addRow(new Object[]{
                "AgeLevel deviation: ", Metrics.calculateAgeLevelDeviation(pairs),
        });
        tablePairs.addRow(new Object[]{
                "SexDiversity deviation: ", Metrics.calculateSexLevelDeviation(pairs),
        });
        tablePairs.addRow(new Object[]{"----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------", "----------------"," ----------------", "----------------", "----------------", "----------------", "----------------", "----------------"});
        return tablePairs;
    }

    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
    //-------------------------------------------------------------------- Export Table ----------------------------------------------------------------------------------------------------
    /**
     * Erstellt eine Tabelle für den Export von Paaren.
     * Die Methode erstellt eine DefaultTableModel-Instanz mit den erforderlichen Spaltennamen
     * und fügt dann die Daten für die Paare hinzu, die nach ihrer Essenvorliebe gruppiert sind.
     *
     * @return Die erstellte DefaultTableModel-Instanz.
     */
    public DefaultTableModel createTablePairsExport() {

        // Spaltennamen für die Tabelle
        String[] columnNames = {"participant1_name", "participant2_name", "pair_registration",
                "kitchen_longitude", "kitchen_latitude", "food_preference", "pair_id", "round1_group", "round2_group",
                "round3_group", "kitchen_provider", "chef_round"
        };
        // Neue Tabelle erstellen
        tablePairsExport = new DefaultTableModel(columnNames, 0);

        // Daten für jede Gruppe von Paaren hinzufügen, die nach ihrer Lebensmittelpräferenz gruppiert sind
        addRowDivideFoodPreference(0); //Fleischi oder egali
        addRowDivideFoodPreference(1); //Vegetarisch
        addRowDivideFoodPreference(2); //Vegan

        /*
        tablePairsExport.addRow(new Object[]{});
        List<Pair> pairs = new ArrayList<>();
        for (Group group : application.getGroups()) {
            pairs.addAll(group.getGroup());
        }

        // Anzahl der Gruppen und Nachfolger sowie statistische Informationen hinzufügen
        // (Anzahl der Gruppen, Gruppenlänge, Standardabweichung der Gruppenlänge, Anzahl der Nachfolgerpaare, Präferenzabweichung)
        tablePairsExport.addRow(new Object[]{"-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------", "-------------------"});
        // Statistiken für die Gruppen hinzufügen
        tablePairsExport.addRow(new Object[]{
                "Pairs", " Quantity: ", application.getPairs().size(),
        });
        tablePairsExport.addRow(new Object[]{
                "Number of ", "successor: ", application.getSuccessors().size(),
        });
        tablePairsExport.addRow(new Object[]{
                "Number of ", "successor pairs: ", application.getSuccessorPairs().size(),
        });
        tablePairsExport.addRow(new Object[]{
                "Group Length Mean", "Value: ", Metrics.calculateMeanLengthGroup(application.getGroups()),
        });
        tablePairsExport.addRow(new Object[]{
                "Group Standard", "Deviation Length: ", Metrics.calculateDeviationLengthGroup(application.getGroups()),
        });
        tablePairsExport.addRow(new Object[]{
                "Preference deviation: ", Metrics.calculatePreferenceDeviation(pairs),
        });
        tablePairsExport.addRow(new Object[]{
                "AgeLevel deviation: ", Metrics.calculateAgeLevelDeviation(pairs),
        });
        tablePairsExport.addRow(new Object[]{
                "SexDiversity deviation: ", Metrics.calculateSexLevelDeviation(pairs),
        });
        */
        
        return tablePairsExport;
    }

    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
    //------------------------------------------------------- Hilfsmethoden ----------------------------------------------------------------------------------------------------------------
    /**
     * Fügt Zeilen in die Tabelle für den Export von Paaren basierend auf der Lebensmittelpräferenz hinzu.
     *
     * @param preference Die Lebensmittelpräferenz, nach der die Paare gruppiert sind.
     */
    public void addRowDivideFoodPreference(int preference) {

        Set<Pair> groupPairs;

        if (preference == 0) {
            groupPairs = new HashSet<>(application.getMeatOrNoneGroupPairs());
        } else if (preference == 1) {
            groupPairs = new HashSet<>(application.getVeggieGroupPairs());
        } else {
            groupPairs = new HashSet<>(application.getVeganGroupPairs());
        }

        // Daten für jedes Paar in der Gruppe hinzufügen
        for (Pair pair : groupPairs) {
            String participant1Name = pair.getParticipant1().getName(); //Name des ersten Teilnehmers
            String participant2Name = pair.getParticipant2().getName(); //Name des zweiten Teilnehmers
            boolean pair_registration = pair.isPairedRegistered(); //ist das Paar registriert
            double kitchen_longitude = pair.getKitchen().longitude(); //Längengrad der Küche
            double kitchen_latitude = pair.getKitchen().latitude(); //Breitengrad der Küche
            String food_preference = pair.getFoodPreference().toString(); //Lebensmittelpräferenz des Paares
            int pair_id = pair.getPairId(); //ID des Paares
            int groupIdRound1 = pair.getPairProcessingData().getGroupIdRound1(); //Gruppen-ID in Runde 1
            int groupIdRound2 = pair.getPairProcessingData().getGroupIdRound2(); //Gruppen-ID in Runde 2
            int groupIdRound3 = pair.getPairProcessingData().getGroupIdRound3(); //Gruppen-ID in Runde 3
            int groupIdRoundChef = pair.getPairProcessingData().getGroupIdChefRound(); //Gruppen-ID des Kochs
            boolean kitchenProvider = pair.getKitchenProvider() == 2; //Welcher Teilnehmer die Küche zur Verfügung stellt

            System.out.printf("Adding row: %s, %s, %b, %f, %f, %s, %d, %d, %d, %d, %b, %d%n",
                    participant1Name, participant2Name, pair_registration, kitchen_longitude, kitchen_latitude,
                    food_preference, pair_id, groupIdRound1, groupIdRound2, groupIdRound3, kitchenProvider, groupIdRoundChef);

            // Zeile zur Tabelle hinzufügen
            tablePairsExport.addRow(new Object[]{participant1Name, participant2Name, pair_registration, kitchen_longitude,
                    kitchen_latitude, food_preference, pair_id, groupIdRound1, groupIdRound2, groupIdRound3, kitchenProvider,
                    groupIdRoundChef});
        }
    }
    //------------------------------------------------------------------------------------------------------------------
    /**
     * Fügt Zeilen für Nachfolger hinzu.
     * Die Methode iteriert über die Nachfolger paare und Nachfolger-Teilnehmer,
     * um sie der Tabelle hinzuzufügen.
     */
    public void addRowSuccessors() {
        // Iteriere über die Nachfolger paare und füge sie der Tabelle hinzu
        for (Pair pair : application.getSuccessorPairs()) {
            String participant1Name = pair.getParticipant1().getName(); //Name des ersten Teilnehmers des Nachfolgerpaares
            String participant2Name = pair.getParticipant2().getName(); //Name des zweiten Teilnehmers des Nachfolgerpaares
            boolean isSuccessor = true; //ist ein Nachfolger
            double gender_diversity = pair.getGenderDiversity(); //Geschlechterdiversität des Paares des Nachfolgers
            double age_difference = pair.getAgeDifference(); //Altersunterschied des Paares des Nachfolgers
            String foodPreference = pair.getFoodPreference().toString(); //Lebensmittelpräferenz des Paares des Nachfolgers

            tablePairs.addRow(new Object[]{ //Zeile zur Tabelle hinzufügen
                    participant1Name, participant2Name, isSuccessor, gender_diversity, age_difference, foodPreference,
            });
        }
        // Iteriere über die Nachfolger-Teilnehmer und füge sie der Tabelle hinzu
        for (Participant participant : application.getSuccessors()) {
            String participant1Name = participant.getName(); //Name des Nachfolgers
            String participant2Name = ""; //leerer Name
            boolean isSuccessor = true; //ist ein Nachfolger
            double gender_diversity = 0; //Geschlechterdiversität des Nachfolgers
            double age_difference = 0; //Altersunterschied des Nachfolgers
            String foodPreference = participant.getFoodPreference().toString(); //Lebensmittelpräferenz des Nachfolgers

            tablePairs.addRow(new Object[]{ //Zeile zur Tabelle hinzufügen
                    participant1Name, participant2Name, isSuccessor, gender_diversity, age_difference, foodPreference,
            });
        }
    }
    //------------------------------------------------------------------------------------------------------------------
    /**
     * Fügt Zeilen für eine bestimmte Runde in die Tabelle hinzu.
     *
     * @param round Die Runde, für die die Zeilen hinzugefügt werden sollen.
     */
    public void addRowGroupRound(int round) {

        List<Group> groups;
        if (round == 1) {
            groups = application.getGroupRound1();
        } else if (round == 2) {
            groups = application.getGroupRound2();
        } else {
            groups = application.getGroupRound3();
        }

        for (Group group : groups) { //Iteriere über die Gruppen und füge sie der Tabelle hinzu
            int groupId = group.getGroupId(); //ID der Gruppe
            int chefId = group.getGroup().get(0).getPairId(); //ID des Kochs
            int guestId1 = group.getGroup().get(1).getPairId(); //ID des ersten Gastes
            int guestId2 = group.getGroup().get(2).getPairId(); //ID des zweiten Gastes
            double chefGenderDiversity = group.getGroup().get(0).getGenderDiversity(); //Geschlechterdiversität des Kochs
            double guestGenderDiversity1 = group.getGroup().get(1).getGenderDiversity(); //Geschlechterdiversität des ersten Gastes
            double guestGenderDiversity2 = group.getGroup().get(2).getGenderDiversity(); //Geschlechterdiversität des zweiten Gastes
            double chefAgeDifference = group.getGroup().get(0).getAgeDifference(); //Altersunterschied des Kochs
            double guestAgeDifference1 = group.getGroup().get(1).getAgeDifference(); //Altersunterschied des ersten Gastes
            double guestAgeDifference2 = group.getGroup().get(2).getAgeDifference(); //Altersunterschied des zweiten Gastes
            String chefPreference = group.getGroup().get(0).getFoodPreference().toString(); //Lebensmittelpräferenz des Kochs
            String guestPreference1 = group.getGroup().get(1).getFoodPreference().toString(); //Lebensmittelpräferenz des ersten Gastes
            String guestPreference2 = group.getGroup().get(2).getFoodPreference().toString(); //Lebensmittelpräferenz des zweiten Gastes
            double pathLength = group.getRouteLength(); //Pfadlänge der Gruppe
            double chefNextDistance = 0.0; //Nächste Distanz des Kochs
            double guestNextDistance1 = 0.0; //Nächste Distanz des ersten Gastes
            double guestNextDistance2 = 0.0; //Nächste Distanz des zweiten Gastes

            // Berechnung der nächsten Distanzen je nach Runde
            if (round == 1) {
                chefNextDistance = Math.abs(group.getGroup().get(0).getPairProcessingData().getPathLengthGroups().get(0) - group.getGroup().get(0).getPairProcessingData().getPathLengthGroups().get(1));
                guestNextDistance1 = Math.abs(group.getGroup().get(1).getPairProcessingData().getPathLengthGroups().get(0) - group.getGroup().get(0).getPairProcessingData().getPathLengthGroups().get(1));
                guestNextDistance2 = Math.abs(group.getGroup().get(2).getPairProcessingData().getPathLengthGroups().get(0) - group.getGroup().get(0).getPairProcessingData().getPathLengthGroups().get(1));
            } else if (round == 2) {
                chefNextDistance = Math.abs(group.getGroup().get(0).getPairProcessingData().getPathLengthGroups().get(1) - group.getGroup().get(0).getPairProcessingData().getPathLengthGroups().get(2));
                guestNextDistance1 = Math.abs(group.getGroup().get(1).getPairProcessingData().getPathLengthGroups().get(1) - group.getGroup().get(0).getPairProcessingData().getPathLengthGroups().get(2));
                guestNextDistance2 = Math.abs(group.getGroup().get(2).getPairProcessingData().getPathLengthGroups().get(0) - group.getGroup().get(0).getPairProcessingData().getPathLengthGroups().get(2));
            }

            // Zeile zur Tabelle hinzufügen
            tablePairs.addRow(new Object[]{round, groupId, chefId, chefGenderDiversity, chefAgeDifference, chefPreference, chefNextDistance,
                    guestId1, guestGenderDiversity1, guestAgeDifference1, guestPreference1, guestNextDistance1,
                    guestId2, guestGenderDiversity2, guestAgeDifference2, guestPreference2, guestNextDistance2, pathLength
            });
        }
    }
    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
}
