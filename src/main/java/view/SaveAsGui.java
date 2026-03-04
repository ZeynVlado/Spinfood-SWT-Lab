package view;

import io.CSVExporter;
import io.TableCreator;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.FileNotFoundException;

/**
 * Die Klasse SaveAsGui ermöglicht es dem Benutzer, eine CSV-Datei zu speichern.
 */
public class SaveAsGui extends JDialog {

    /**
     * Die Haupt-GUI-Anwendung.
     */
    private final ApplicationGui source;
    /**
     * Das Textfeld zur Eingabe des Dateipfads.
     */
    private JTextField pathTextField;
    /**
     * Das Label für den Dateipfad.
     */
    private JLabel pathLabel;
    /**
     * Die Schaltfläche zum Speichern des Dateipfads.
     */
    private JButton saveButton;

    /**
     * Konstruktor für die SaveAsGui.
     *
     * @param source Die Haupt-GUI-Anwendung.
     */
    public SaveAsGui(ApplicationGui source) {
        this.source = source;
        setTitle("Specify Path");
        setSize(300, 150);
        setLocationRelativeTo(source);
        setModal(true);
        setLayout(null);
        addGuiComponents();
    }

    /**
     * Fügt die GUI-Komponenten hinzu.
     */
    private void addGuiComponents() {
        addFilePathTextField();
        addSaveButton();
    }

    /**
     * Fügt das Textfeld zur Eingabe des Dateipfads hinzu.
     */
    private void addFilePathTextField() {
        pathLabel = new JLabel("Path:");
        pathLabel.setBounds(10, 45, 100, 20);
        add(pathLabel);
        pathTextField = new JTextField();
        pathTextField.setBounds(45, 45, 230, 20);
        add(pathTextField);
    }

    /**
     * Fügt die Schaltfläche zum Speichern des Dateipfads hinzu.
     */
    private void addSaveButton() {
        saveButton = new JButton("Save");
        saveButton.setBounds(200, 90, 80, 20);

        saveButton.addActionListener(_ -> {
            TableCreator tableCreator = new TableCreator(source.getApplication());
            DefaultTableModel tableModel = tableCreator.createTablePairsExport();
            if (tableModel.getRowCount() == 0) {
                JOptionPane.showMessageDialog(SaveAsGui.this, "The table is empty. Please check the data.");
            } else {
                try {
                    CSVExporter.exportTableToCSV(tableModel, pathTextField.getText());
                } catch (FileNotFoundException e) {
                    throw new RuntimeException(e);
                }
                setVisible(false);
            }
        });
        add(saveButton);
    }

    /**
     * Methode zum Aktualisieren der Texte der GUI.
     */
    public void updateTexts() {
        setTitle(source.getMessages().getString("specifyPathTitle"));
        pathLabel.setText(source.getMessages().getString("path"));
        saveButton.setText(source.getMessages().getString("save"));
    }
}
