package view;

import controller.SystemApplication;
import io.TableCreatorComparison;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Klasse zur Darstellung der Gruppenvergleiche.
 */
public class GroupComparisonGui extends JFrame {

    /**
     * Attribute der Klasse GroupComparisonGui.
     */
    private final ApplicationGui source;
    /**
     * Die Systemanwendung, auf die zugegriffen werden soll.
     */
    private final SystemApplication application;
    /**
     * Der TableCreator für den Gruppenvergleich.
     */
    private final TableCreatorComparison TableCreatorComparison;

    /**
     * Konstruktor für die Gruppenvergleichs-GUI.
     *
     * @param source      Die Haupt-GUI-Anwendung.
     * @param application Die Systemanwendung, auf die zugegriffen werden soll.
     */
    public GroupComparisonGui(ApplicationGui source, SystemApplication application) {
        this.source = source;
        this.application = application;
        this.TableCreatorComparison = new TableCreatorComparison(application);

        setupFrame();
        add(createComparisonPanel(), BorderLayout.CENTER);
    }

    /**
     * Methode zum Einrichten des Fensters.
     */
    private void setupFrame() {
        setTitle(source.getMessages().getString("groupComparison.title"));
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
    }

    /**
     * Methode zum Erstellen des Panels für den Gruppenvergleich.
     *
     * @return Das Panel für den Gruppenvergleich.
     */
    private JPanel createComparisonPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        DefaultTableModel model = TableCreatorComparison.createTableGroupComparison(application.getOldGroupRound1(), application.getOldGroupRound2(), application.getOldGroupRound3(), application.getGroupRound1(), application.getGroupRound2(), application.getGroupRound3());
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

    /**
     * Methode zum Aktualisieren der Texte.
     * Diese Methode wird aufgerufen, wenn die Sprache geändert wird.
     */
    public void updateTexts() {
        setTitle(source.getMessages().getString("groupComparison.title"));
    }
}
