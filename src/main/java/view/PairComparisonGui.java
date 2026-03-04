package view;

import controller.SystemApplication;
import io.TableCreatorComparison;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Klasse zur Darstellung des Vergleichs von Paaren.
 */
public class PairComparisonGui extends JFrame {
    /**
     * Die Haupt-GUI-Anwendung.
     */
    private final ApplicationGui source;
    /**
     * Die Systemanwendung, auf die zugegriffen werden soll.
     */
    private final SystemApplication application;
    /**
     * Der TableCreator für den Vergleich von Paaren.
     */
    private final TableCreatorComparison tableCreatorComparison;

    /**
     * Konstruktor für die PairComparisonGui.
     *
     * @param source      Die Haupt-GUI-Anwendung.
     * @param application Die Systemanwendung, auf die zugegriffen werden soll.
     */
    public PairComparisonGui(ApplicationGui source, SystemApplication application) {
        this.source = source;
        this.application = application;
        this.tableCreatorComparison = new TableCreatorComparison(application);

        setupFrame();
        add(createComparisonPanel(), BorderLayout.CENTER);
    }

    /**
     * Methode zum Einrichten des Fensters.
     */
    private void setupFrame() {
        setTitle(source.getMessages().getString("pairComparison.title"));
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
    }

    /**
     * Methode zum Erstellen des Panels für den Paarvergleich.
     *
     * @return Das Panel für den Paarvergleich.
     */
    private JPanel createComparisonPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        DefaultTableModel model = tableCreatorComparison.createTablePairsComparison(application.getOldPairs(), application.getPairs());
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

    /**
     * Methode zum Aktualisieren der Texte.
     */
    public void updateTexts() {
        setTitle(source.getMessages().getString("pairComparison.title"));
    }
}
