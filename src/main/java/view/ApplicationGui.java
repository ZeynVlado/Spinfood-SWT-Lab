package view;

import controller.HistoryManager;
import controller.SystemApplication;
import io.TableCreator;
import model.Group;
import model.Pair;
import model.Participant;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.util.*;
import java.util.Locale;
import java.util.Objects;
import java.util.ResourceBundle;

/**
 * Die Hauptklasse für die grafische Benutzeroberfläche der Spinfood-Anwendung.
 * Diese Klasse erstellt und verwaltet das Hauptfenster der Anwendung, einschließlich der Menüs und Toolbars.
 */
public class ApplicationGui extends JFrame {

    private JTable table; // Tabelle für die Anzeige der Daten
    private final SystemApplication application; // Systemanwendung für die Verarbeitung der Daten
    private final TableCreator tableCreator; // Hilfsklasse zum Erstellen von Tabellen
    private OpenGui openGui; // Dialog zum Öffnen von Dateien
    private SaveAsGui saveAsGui; // Dialog zum Speichern von Dateien
    private CriteriaGui configureGui; // Dialog zum Konfigurieren der Kriterien
    private PathLocGui pathLocGui; // Dialog zum Festlegen von Pfaden für die Standorte
    private PathParGui pathParGui; // Dialog zum Festlegen von Pfaden für die Teilnehmer
    private PairGroupGui pairGroupGui; // Dialog zum Festlegen von Paaren und Gruppen
    private CancelParticipantsGui cancelParticipantsGui; // Dialog zum Absagen von Teilnehmern
    private JScrollPane scrollPane; // ScrollPane für die Tabelle
    private ResourceBundle messages; // Ressourcenbündel für die Texte
    private PairComparisonGui pairComparisonGUI; // Dialog zum Vergleichen von Paaren
    private GroupComparisonGui groupComparisonGui; // Dialog zum Vergleichen von Gruppen
    private JMenu fileMenu; // Menü für Dateioperationen
    private JMenu settingsMenu; // Menü für Einstellungen
    private JMenu editMenu; // Menü für Bearbeitungsoptionen
    private JMenu compareMenu; // Menü für Vergleichsoptionen
    private JMenuItem openMenuItem; // Menüeintrag zum Öffnen von Dateien
    private JMenuItem saveAsMenuItem; // Menüeintrag zum Speichern von Dateien
    private JMenuItem pathParticipantsMenuItem; // Menüeintrag zum Festlegen der Teilnehmerpfade
    private JMenuItem pathLocationMenuItem; // Menüeintrag zum Festlegen der Standortpfade
    private JMenuItem configureMenuItem; // Menüeintrag zum Konfigurieren der Kriterien
    private JMenuItem pairGroupMenuItem; // Menüeintrag zum Festlegen von Paaren und Gruppen
    private JMenuItem cancelParticipantsMenuItem; // Menüeintrag zum Absagen von Teilnehmern
    private JMenuItem comparePairsMenuItem; // Menüeintrag zum Vergleichen von Paaren
    private JMenuItem compareGroupsMenuItem; // Menüeintrag zum Vergleichen von Gruppen
    private final HistoryManager<Pair> pairHistoryManager; // Historie-Manager für Paare
    private final HistoryManager<Participant> successorHistoryManager; // Historie-Manager für Nachfolger
    private final HistoryManager<Group> groupHistoryManager; // Historie-Manager für Gruppen
    private final HistoryManager<Pair> successorPairsHistoryManager; // Historie-Manager für Nachfolger-Paare


    /**
     * Konstruktor für das Hauptfenster der Spinfood-Anwendung.
     * Initialisiert die GUI-Komponenten und erstellt die Systemanwendung.
     *
     * @throws IOException wenn ein Fehler beim Laden der Ressourcen auftritt.
     */
    public ApplicationGui() throws IOException {
        super("Spinfood Application");
        initialize();
        application = new SystemApplication();
        tableCreator = new TableCreator(application);
        initializeGuis(); // Initialisiere GUI-Komponenten
        setLocale(Locale.GERMANY); // Setze die Sprache auf Deutsch
        pairHistoryManager = new HistoryManager<>();
        successorHistoryManager = new HistoryManager<>();
        groupHistoryManager = new HistoryManager<>();
        successorPairsHistoryManager = new HistoryManager<>();
        addGuiComponents(); // Füge GUI-Komponenten hinzu
    }

    /**
     * Initialisiert das Hauptfenster der Anwendung.
     */
    private void initialize() {
        setSize(1000, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    /**
     * Initialisiert die GUI-Komponenten.
     */
    private void initializeGuis() {
        openGui = new OpenGui(this);
        saveAsGui = new SaveAsGui(this);
        configureGui = new CriteriaGui(this);
        pathLocGui = new PathLocGui(this);
        pathParGui = new PathParGui(this);
        pairGroupGui = new PairGroupGui(this);
        cancelParticipantsGui = new CancelParticipantsGui(this, application);
        pairComparisonGUI = new PairComparisonGui(this, application);
        groupComparisonGui = new GroupComparisonGui(this, application);
    }

    /**
     * Fügt die GUI-Komponenten zum Hauptfenster hinzu.
     */
    private void addGuiComponents() {
        addToolBar();
        refreshPairTable();
    }

    /**
     * Fügt die Toolbar zum Hauptfenster hinzu.
     */
    private void addToolBar() {
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);
        JMenuBar menuBar = new JMenuBar();
        toolBar.add(menuBar);

        fileMenu = addFileMenu();
        menuBar.add(fileMenu);

        settingsMenu = addSettingsMenu();
        menuBar.add(settingsMenu);

        editMenu = addEditMenu();
        menuBar.add(editMenu);

        compareMenu = addCompareMenu();
        menuBar.add(compareMenu);

        toolBar.add(addUnDoButton());
        toolBar.add(addReDoButton());
        toolBar.add(addApplyButton());

        add(toolBar, BorderLayout.NORTH);
    }

    /**
     * Erstellt und fügt das Datei-Menü hinzu.
     *
     * @return Das Datei-Menü.
     */
    private JMenu addFileMenu() {
        ImageIcon fileIcon = new ImageIcon(Objects.requireNonNull(getClass().getResource("/MenuIcons/files-and-folders.png")));
        JMenu fileMenu = new JMenu(messages.getString("file"));
        fileMenu.setIcon(resizeIcon(fileIcon));

        openMenuItem = new JMenuItem(messages.getString("open"));
        openMenuItem.addActionListener(_ -> openGui.setVisible(true));
        fileMenu.add(openMenuItem);

        saveAsMenuItem = new JMenuItem(messages.getString("saveAs"));
        saveAsMenuItem.addActionListener(_ -> saveAsGui.setVisible(true));
        fileMenu.add(saveAsMenuItem);

        return fileMenu;
    }

    /**
     * Erstellt und fügt das Einstellungen-Menü hinzu, einschließlich der Sprachauswahl.
     *
     * @return Das Einstellungen-Menü.
     */
    private JMenu addSettingsMenu() {
        ImageIcon settingsIcon = new ImageIcon(Objects.requireNonNull(getClass().getResource("/MenuIcons/settings.png")));
        JMenu settingsMenu = new JMenu(messages.getString("settings"));
        settingsMenu.setIcon(resizeIcon(settingsIcon));

        JMenu languageMenu = new JMenu(messages.getString("language"));
        JMenuItem german = new JMenuItem("Deutsch");
        german.addActionListener(_ -> setLocale(Locale.GERMANY));
        languageMenu.add(german);

        JMenuItem english = new JMenuItem("English");
        english.addActionListener(_ -> setLocale(Locale.US));
        languageMenu.add(english);

        settingsMenu.add(languageMenu);

        return settingsMenu;
    }

    /**
     * Erstellt und fügt das Bearbeiten-Menü hinzu.
     *
     * @return Das Bearbeiten-Menü.
     */
    private JMenu addEditMenu() {
        ImageIcon editIcon = new ImageIcon(Objects.requireNonNull(getClass().getResource("/MenuIcons/edit-tools.png")));
        JMenu editMenu = new JMenu(messages.getString("edit"));
        editMenu.setIcon(resizeIcon(editIcon));

        pathParticipantsMenuItem = new JMenuItem(messages.getString("pathParticipants"));
        pathParticipantsMenuItem.addActionListener(_ -> pathParGui.showDialog());
        editMenu.add(pathParticipantsMenuItem);

        pathLocationMenuItem = new JMenuItem(messages.getString("pathLocation"));
        pathLocationMenuItem.addActionListener(_ -> pathLocGui.showDialog());
        editMenu.add(pathLocationMenuItem);

        configureMenuItem = new JMenuItem(messages.getString("criteria"));
        configureMenuItem.addActionListener(_ -> configureGui.setVisible(true));
        editMenu.add(configureMenuItem);

        pairGroupMenuItem = new JMenuItem(messages.getString("pairsGroups"));
        pairGroupMenuItem.addActionListener(_ -> pairGroupGui.setVisible(true));
        editMenu.add(pairGroupMenuItem);

        cancelParticipantsMenuItem = new JMenuItem(messages.getString("cancelParticipants"));
        cancelParticipantsMenuItem.addActionListener(_ -> cancelParticipantsGui.setVisible(true));
        editMenu.add(cancelParticipantsMenuItem);

        return editMenu;
    }

    /**
     * Erstellt und fügt das Vergleichen-Menü hinzu.
     *
     * @return Das Vergleichen-Menü.
     */
    private JMenu addCompareMenu() {
        ImageIcon compareIcon = new ImageIcon(Objects.requireNonNull(getClass().getResource("/MenuIcons/compare.png")));
        JMenu compareMenu = new JMenu(messages.getString("compare"));
        compareMenu.setIcon(resizeIcon(compareIcon));

        comparePairsMenuItem = new JMenuItem(messages.getString("comparePairs"));
        comparePairsMenuItem.addActionListener(_ -> {
            PairComparisonGui pairComparisonGUI = new PairComparisonGui(this, application);
            pairComparisonGUI.setVisible(true);
        });
        compareMenu.add(comparePairsMenuItem);

        compareGroupsMenuItem = new JMenuItem(messages.getString("compareGroups"));
        compareGroupsMenuItem.addActionListener(_ -> {
            GroupComparisonGui groupComparisonGUI = new GroupComparisonGui(this, application);
            groupComparisonGUI.setVisible(true);
        });
        compareMenu.add(compareGroupsMenuItem);

        return compareMenu;
    }

    /**
     * Erstellt und fügt den Undo-Button hinzu.
     *
     * @return Der Undo-Button.
     */
    private JButton addUnDoButton() {
        ImageIcon unDoIcon = new ImageIcon("src/main/resources/MenuIcons/undo.png");
        JButton undoButton = new JButton();
        undoButton.addActionListener(_ -> {
            if (pairHistoryManager.canUndo() && successorHistoryManager.canUndo()) {
                if(application.isBuildMode()) {
                    application.setPairs(pairHistoryManager.undo());
                    application.setSuccessors(successorHistoryManager.undo());
                    refreshPairTable();
                } else {
                    application.setGroupRound1(groupHistoryManager.undo());
                    application.setGroupRound2(groupHistoryManager.undo());
                    application.setGroupRound3(groupHistoryManager.undo());
                    application.setSuccessorPairsGroup(successorPairsHistoryManager.undo());
                    refreshGroupTable();
                }
            }
        });
        undoButton.setIcon(resizeIcon(unDoIcon));
        return undoButton;
    }

    /**
     * Erstellt und fügt den Redo-Button hinzu.
     *
     * @return Der Redo-Button.
     */
    private JButton addReDoButton() {
        ImageIcon reDoIcon = new ImageIcon("src/main/resources/MenuIcons/redo.png");
        JButton reDoButton = new JButton();
        reDoButton.addActionListener(_ -> {
            if (pairHistoryManager.canRedo() && successorHistoryManager.canRedo()) {
                if (application.isBuildMode()) {
                    application.setPairs(pairHistoryManager.redo());
                    application.setSuccessors(successorHistoryManager.redo());
                    refreshPairTable();
                } else {
                    application.setGroupRound1(groupHistoryManager.redo());
                    application.setGroupRound2(groupHistoryManager.redo());
                    application.setGroupRound3(groupHistoryManager.redo());
                    application.setSuccessorPairsGroup(successorPairsHistoryManager.redo());
                    refreshGroupTable();
                }
            }
        });
        reDoButton.setIcon(resizeIcon(reDoIcon));
        return reDoButton;
    }

    /**
     * Erstellt und fügt den Apply-Button hinzu.
     *
     * @return Der Apply-Button.
     */
    private JButton addApplyButton() {
        ImageIcon applyIcon = new ImageIcon(Objects.requireNonNull(getClass().getResource("/MenuIcons/submit.png")));
        JButton applyButton = new JButton();
        applyButton.addActionListener(_ -> {
            application.updateOldPairs();
            application.updateOldSuccessors();
            application.updateOldSuccessorPairs();
            application.updateOldGroups();
            application.updateOldGroupRound1();
            application.updateOldGroupRound2();
            application.updateOldGroupRound3();
            processApplyButton();
        });
        applyButton.setIcon(resizeIcon(applyIcon));
        applyButton.setPreferredSize(new Dimension(30, 30));
        return applyButton;
    }

    /**
     * Verarbeitet die Aktion des Apply-Buttons.
     */
    private void processApplyButton() {
        try {
            if (scrollPane != null) {
                if (application.isBuildMode()) {
                    remove(scrollPane);
                    application.clearPairBuildingData();
                    application.buildPairs();
                    table = new JTable(tableCreator.createTablePairsView());
                    addTableWithScrollPane(table);
                } else {
                    remove(scrollPane);
                    application.clearGroupBuildingData();
                    application.buildGroups();
                    table = new JTable(tableCreator.createTableGroupsView());
                    addTableWithScrollPane(table);
                }
            } else {
                if (application.isBuildMode()) {
                    application.buildPairs();
                    table = new JTable(tableCreator.createTablePairsView());
                    addTableWithScrollPane(table);
                } else {
                    application.buildGroups();
                    table = new JTable(tableCreator.createTableGroupsView());
                    addTableWithScrollPane(table);
                }
            }
            addTableWithScrollPane(table);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Fügt eine Tabelle mit einem ScrollPane zum Hauptfenster hinzu.
     *
     * @param t Die Tabelle, die hinzugefügt werden soll.
     */
    public void addTableWithScrollPane(JTable t) {
        table = t;

        // Fügen Sie hier den MouseListener hinzu, um das Kontextmenü anzuzeigen
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (SwingUtilities.isRightMouseButton(e)) {
                    if (application.isBuildMode()) {
                        handleContextMenu(e, true);
                    } else {
                        handleContextMenu(e, false);
                    }
                }
            }
        });

        if (scrollPane != null) {
            remove(scrollPane);
        }
        scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    /**
     * Zeigt das Kontextmenü an der angegebenen Position an.
     *
     * @param e Das Mausereignis.
     * @param isBuildMode Der Modus, in dem sich die Anwendung befindet.
     */
    private void handleContextMenu(MouseEvent e, boolean isBuildMode) {
        int[] selectedRows = table.getSelectedRows();
        if (selectedRows.length > 0) {
            if (isBuildMode) {
                showContextMenuPair(e.getComponent(), e.getX(), e.getY());
            } else {
                showContextMenuGroup(e.getComponent(), e.getX(), e.getY());
            }
        } else {
            int row = table.rowAtPoint(e.getPoint());
            table.setRowSelectionInterval(row, row);
            if (isBuildMode) {
                showContextMenuPair(e.getComponent(), e.getX(), e.getY());
            } else {
                showContextMenuGroup(e.getComponent(), e.getX(), e.getY());
            }
        }
    }

    /**
     * Zeigt das Kontextmenü für Paare an der angegebenen Position an.
     *
     * @param component Das Komponenten objekt.
     * @param x         Die X-Position.
     * @param y         Die Y-Position.
     */
    private void showContextMenuPair(Component component, int x, int y) {
        JPopupMenu contextMenu = new JPopupMenu();

        // Menüeinträge für Paare
        JMenuItem dissolveMenuItem = new JMenuItem(messages.getString("dissolve"));
        JMenuItem reassignMenuItem = new JMenuItem(messages.getString("reassign"));

        dissolveMenuItem.addActionListener(_ -> dissolveSelectedPair());
        reassignMenuItem.addActionListener(_ -> reassignSelectedPair());

        contextMenu.add(dissolveMenuItem);
        contextMenu.add(reassignMenuItem);
        contextMenu.show(component, x, y);
    }

    /**
     * Zeigt das Kontextmenü für Gruppen an der angegebenen Position an.
     *
     * @param component Das Komponenten objekt.
     * @param x         Die X-Position.
     * @param y         Die Y-Position.
     */
    private void showContextMenuGroup(Component component, int x, int y) {
        JPopupMenu contextMenu = new JPopupMenu();

        // Menüeinträge für Gruppen
        JMenuItem dissolveGroupMenuItem = new JMenuItem(messages.getString("dissolveGroup"));
        JMenuItem reassignGroupMenuItem = new JMenuItem(messages.getString("reassignGroup"));

        dissolveGroupMenuItem.addActionListener(_ -> dissolveSelectedGroup());
        //reassignGroupMenuItem.addActionListener(_ -> reassignSelectedGroup());

        contextMenu.add(dissolveGroupMenuItem);
        contextMenu.add(reassignGroupMenuItem);
        contextMenu.show(component, x, y);
    }

    /**
     * Löst das ausgewählte Paar aus der Tabelle auf und aktualisiert den Anwendungszustand entsprechend.
     * Wenn eine Zeile in der Tabelle ausgewählt ist, wird der aktuelle Zustand der Paare und Nachfolger gespeichert,
     * das ausgewählte Paar wird aufgelöst und die Paartabelle wird aktualisiert.
     */
    private void dissolveSelectedPair() {
        int[] selectedRows = table.getSelectedRows();
        if (selectedRows.length > 0) {
            pairHistoryManager.save("pairs", application.getPairs());
            successorHistoryManager.save("successors", application.getSuccessors());

            // Sortierung von ausgewählten Zeilen in absteigender Reihenfolge
            Arrays.sort(selectedRows);
            for (int i = selectedRows.length - 1; i >= 0; i--) {
                int selectedRow = selectedRows[i];
                if (selectedRow < application.getPairs().size()) {
                    Pair pair = application.getPairs().get(selectedRow);
                    application.dissolvePair(pair);
                }
            }
            refreshPairTable();
        }
    }

    /**
     * Löst die ausgewählte Gruppe aus der Tabelle auf und aktualisiert den Anwendungszustand entsprechend.
     * Wenn eine Zeile in der Tabelle ausgewählt ist, wird der aktuelle Zustand der Gruppen gespeichert,
     * die ausgewählte Gruppe wird aufgelöst und die Gruppentabelle wird aktualisiert.
     */
    private void dissolveSelectedGroup() {
        int[] selectedRows = table.getSelectedRows();
        if (selectedRows.length > 0) {
            groupHistoryManager.save("groupRound1", application.getGroupRound1());
            groupHistoryManager.save("groupRound2", application.getGroupRound2());
            groupHistoryManager.save("groupRound3", application.getGroupRound3());
            successorPairsHistoryManager.save("successorPairs", application.getSuccessorPairs());

            // Sortierung von ausgewählten Zeilen in absteigender Reihenfolge
            Arrays.sort(selectedRows);
            for (int i = selectedRows.length - 1; i >= 0; i--) {
                int selectedRow = selectedRows[i];
                if (selectedRow < application.getGroups().size()) {
                    Group group = application.getGroups().get(selectedRow);
                    application.dissolveGroup(group);
                }
            }
            refreshGroupTable();
        }
    }

    /**
     * Methode zum Neu-Zusammenstellen eines ausgewählten Paares aus (nachrückenden) Liste.
     */
    private void reassignSelectedPair() {
        int[] selectedRows = table.getSelectedRows();
        int pairsCount = application.getPairs().size();
        int separatorIndex = pairsCount + 1;

        if (selectedRows.length == 2) {
            // Überprüfung, ob beide ausgewählten Zeilen Nachrücker sind
            if (selectedRows[0] > separatorIndex && selectedRows[1] > separatorIndex) {
                // Teilnehmernamen aus der Tabelle extrahieren
                String participant1Name = (String) table.getValueAt(selectedRows[0], 0);
                String participant2Name = (String) table.getValueAt(selectedRows[1], 0);

                Participant p1 = findParticipantByName(participant1Name);
                Participant p2 = findParticipantByName(participant2Name);

                if (p1 != null && p2 != null) {
                    pairHistoryManager.save("pairs", application.getPairs());
                    successorHistoryManager.save("successors", application.getSuccessors());

                    // Neuzuweisung der ausgewählten Teilnehmer
                    application.reassignPair(p1, p2);

                    refreshPairTable();
                } else {
                    JOptionPane.showMessageDialog(this, messages.getString("invalidSelection"), messages.getString("invalidSelectionTitle"), JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, messages.getString("selectSuccessors"), messages.getString("invalidSelectionTitle"), JOptionPane.ERROR_MESSAGE);
            }
        } else if (selectedRows.length == 1) {
            String pairName = (String) table.getValueAt(selectedRows[0], 0);

            Pair pair = findPairByParticipant(pairName);

            if (pair != null){
                pairHistoryManager.save("pairs", application.getPairs());
                successorPairsHistoryManager.save("successorPairs", application.getSuccessorPairs());

                application.reassignPair(pair);
                refreshPairTable();
            } else {
                JOptionPane.showMessageDialog(this, messages.getString("invalidSelection"), messages.getString("invalidSelectionTitle"), JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, messages.getString("selectSuccessors"), messages.getString("invalidSelectionTitle"), JOptionPane.ERROR_MESSAGE);
        }
    }

//    /**
//     * Methode zum Neu-Zusammenstellen einer ausgewählten Gruppe aus der Nachrückenden Liste.
//     */
//    private void reassignSelectedGroup() {
//        // Erhalte die Indizes der aktuell in der Tabelle ausgewählten Zeilen
//        int[] selectedRows = table.getSelectedRows();
//
//        // Berechne die Anzahl der vorhandenen Gruppen
//        int groupsCount = application.getGroups().size();
//
//        // Der Index, der die Gruppen von den Nachrückern in der Tabelle trennt
//        int separatorIndex = groupsCount + 2;
//
//        // Überprüfen, ob genau drei Zeilen ausgewählt wurden
//        if (selectedRows.length == 3) {
//            // Überprüfen, ob alle drei ausgewählten Zeilen Nachrücker sind
//            if (selectedRows[0] > separatorIndex && selectedRows[1] > separatorIndex && selectedRows[2] > separatorIndex) {
//                // Extrahiere die Teilnehmernamen aus der ersten Spalte der ausgewählten Zeilen
//                String participant1Name = (String) table.getValueAt(selectedRows[0], 0);
//                String participant2Name = (String) table.getValueAt(selectedRows[1], 0);
//                String participant3Name = (String) table.getValueAt(selectedRows[2], 0);
//
//                // Finde die Teilnehmerobjekte anhand der extrahierten Namen
//                Participant p1 = findParticipantByName(participant1Name);
//                Participant p2 = findParticipantByName(participant2Name);
//                Participant p3 = findParticipantByName(participant3Name);
//
//                // Überprüfen, ob alle Teilnehmerobjekte erfolgreich gefunden wurden
//                if (p1 != null && p2 != null && p3 != null) {
//                    // Speichere den aktuellen Zustand der Gruppenliste zur Historie
//                    groupHistoryManager.save("groups", application.getGroups());
//
//                    // Neuzuweisung der ausgewählten Teilnehmer zu einer neuen Gruppe
//                    application.reassignGroup(p1, p2, p3);
//
//                    // Aktualisiere die Tabelle, um die Änderungen widerzuspiegeln
//                    refreshGroupTable();
//                } else {
//                    // Zeige eine Fehlermeldung an, wenn die Teilnehmer nicht gefunden wurden
//                    JOptionPane.showMessageDialog(this, "Ausgewählte Teilnehmer konnten nicht gefunden werden.", "Ungültige Auswahl", JOptionPane.ERROR_MESSAGE);
//                }
//            } else {
//                // Zeige eine Fehlermeldung an, wenn nicht alle ausgewählten Zeilen Nachrücker sind
//                JOptionPane.showMessageDialog(this, "Bitte wählen Sie drei Nachrücker aus der Nachrückerliste aus.", "Ungültige Auswahl", JOptionPane.ERROR_MESSAGE);
//            }
//        } else {
//            // Zeige eine Fehlermeldung an, wenn nicht genau drei Zeilen ausgewählt wurden
//            JOptionPane.showMessageDialog(this, "Bitte wählen Sie genau drei Nachrücker aus.", "Ungültige Auswahl", JOptionPane.ERROR_MESSAGE);
//        }
//    }

    /**
     * Findet einen Teilnehmer anhand seines Namens in der Liste der Nachrücker.
     *
     * @param name Der Name des Teilnehmers.
     * @return Der gefundene Teilnehmer oder null, wenn kein Teilnehmer gefunden wurde.
     */
    private Participant findParticipantByName(String name) {
        for (Participant participant : application.getSuccessors()) {
            if (participant.getName().equals(name)) {
                return participant;
            }
        }
        return null;
    }

    /**
     * Findet ein Paar anhand eines Teilnehmernamens in der Liste der Nachrücker-Paare.
     *
     * @param name Der Name des Teilnehmers.
     * @return Das gefundene Paar oder null, wenn kein Paar gefunden wurde.
     */
    private Pair findPairByParticipant(String name) {
        for(Pair pair : application.getSuccessorPairs()) {
            if(pair.getParticipant1().getName().equals(name) || pair.getParticipant2().getName().equals(name)) {
                return pair;
            }
        }
        return null;
    }

    /**
     * Aktualisiert die Paartabelle, indem sie neu erstellt und das Scrollpane aktualisiert wird.
     * Diese Methode entfernt das vorhandene Scrollpane, wenn es existiert, erstellt eine neue Tabelle
     * mit den aktualisierten Paardaten und fügt die neue Tabelle in ein neues Scrollpane ein.
     * Das Scrollpane wird dann zur Mitte des Layouts hinzugefügt, und das Layout wird
     * neu validiert und neu gezeichnet, um die Änderungen widerzuspiegeln.
     */
    private void refreshPairTable() {
        if (scrollPane != null) {
            remove(scrollPane);
        }
        table = new JTable(tableCreator.createTablePairsView());
        table.setDefaultEditor(Object.class, null); // Macht die Tabelle nicht bearbeitbar
        addTableWithScrollPane(table);
    }

    /**
     * Aktualisiert die Gruppentabelle, indem sie neu erstellt und das Scrollpane aktualisiert wird.
     * Diese Methode entfernt das vorhandene Scrollpane, wenn es existiert, erstellt eine neue Tabelle
     * mit den aktualisierten Gruppendaten und fügt die neue Tabelle in ein neues Scrollpane ein.
     * Das Scrollpane wird dann zur Mitte des Layouts hinzugefügt, und das Layout wird
     * neu validiert und neu gezeichnet, um die Änderungen widerzuspiegeln.
     */
    private void refreshGroupTable() {
        if (scrollPane != null) {
            remove(scrollPane);
        }
        table = new JTable(tableCreator.createTableGroupsView());
        table.setDefaultEditor(Object.class, null); // Macht die Tabelle nicht bearbeitbar
        addTableWithScrollPane(table);
    }

    /**
     * Gibt die Systemanwendung zurück.
     *
     * @return Die Systemanwendung.
     */
    public SystemApplication getApplication() {
        return application;
    }

    /**
     * Gibt das Ressourcenbündel für die Texte zurück.
     *
     * @return Das Ressourcenbündel für die Texte.
     */
    public ResourceBundle getMessages() {
        return messages;
    }

    /**
     * Hilfsmethode zum Ändern der Icon-Größe.
     *
     * @param icon Das ursprüngliche Icon.
     * @return Das angepasste Icon.
     */
    private ImageIcon resizeIcon(ImageIcon icon) {
        Image img = icon.getImage();
        Image newImg = img.getScaledInstance(30, 30, java.awt.Image.SCALE_SMOOTH);
        return new ImageIcon(newImg);
    }

    /**
     * Setzt die aktuelle Sprache der Anwendung und lädt die entsprechenden Ressourcen.
     *
     * @param locale Die Spracheinstellung der Anwendung.
     */
    public void setLocale(Locale locale) {
        Locale.setDefault(locale);
        messages = ResourceBundle.getBundle("MessagesBundle", locale);
        setTitle(messages.getString("title"));
        updateTexts();
        updateDialogTexts();
        revalidate();
        repaint();
    }

    /**
     * Aktualisiert die Texte der GUI-Komponenten.
     */
    private void updateTexts() {
        if (fileMenu != null) {
            fileMenu.setText(messages.getString("file"));
            openMenuItem.setText(messages.getString("open"));
            saveAsMenuItem.setText(messages.getString("saveAs"));
            settingsMenu.setText(messages.getString("settings"));
            pathParticipantsMenuItem.setText(messages.getString("pathParticipants"));
            pathLocationMenuItem.setText(messages.getString("pathLocation"));
            configureMenuItem.setText(messages.getString("criteria"));
            editMenu.setText(messages.getString("edit"));
            pairGroupMenuItem.setText(messages.getString("pairsGroups"));
            cancelParticipantsMenuItem.setText(messages.getString("cancelParticipants"));
            compareMenu.setText(messages.getString("compare"));
            comparePairsMenuItem.setText(messages.getString("comparePairs"));
            compareGroupsMenuItem.setText(messages.getString("compareGroups"));
        }
    }

    /**
     * Aktualisiert die Texte der Dialog-Komponenten.
     */
    private void updateDialogTexts() {
        if (openGui != null) openGui.updateTexts();
        if (saveAsGui != null) saveAsGui.updateTexts();
        if (configureGui != null) configureGui.updateTexts();
        if (pathLocGui != null) pathLocGui.updateTexts();
        if (pathParGui != null) pathParGui.updateTexts();
        if (pairGroupGui != null) pairGroupGui.updateTexts();
        if (cancelParticipantsGui != null) cancelParticipantsGui.updateTexts();
        if (pairComparisonGUI != null) pairComparisonGUI.updateTexts();
        if (groupComparisonGui != null) groupComparisonGui.updateTexts();
    }
}
