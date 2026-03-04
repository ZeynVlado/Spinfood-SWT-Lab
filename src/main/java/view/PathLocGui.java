package view;

import javax.swing.*;
import java.io.IOException;

/**
 * Die Klasse PathLocGui ermöglicht es dem Benutzer, den Pfad zur Party-Location-CSV-Datei anzugeben und zu speichern.
 */
public class PathLocGui extends JDialog {

    /**
     * Die Haupt-GUI-Anwendung.
     */
    private final ApplicationGui source;
    /**
     * Das Textfeld zur Eingabe des Dateipfads.
     */
    private JTextField pathTextField;
    /**
     * Der gespeicherte Dateipfad.
     */
    private String savedPath = "src/main/resources/partylocation.csv";
    /**
     * Das Label für den Dateipfad.
     */
    private JLabel pathLabel;
    /**
     * Die Schaltfläche zum Speichern des Dateipfads.
     */
    private JButton saveButton;

    /**
     * Konstruktor für die PathLocGui.
     *
     * @param source Die Haupt-GUI-Anwendung.
     */
    public PathLocGui(ApplicationGui source) {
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
            savedPath = pathTextField.getText();
            source.getApplication().setFilePathLocation(savedPath);
            try {
                source.getApplication().readLocations();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            setVisible(false);
        });
        add(saveButton);
    }

    /**
     * Zeigt den Dialog an und setzt den aktuellen Dateipfad im Textfeld.
     */
    public void showDialog() {
        pathTextField.setText(savedPath);
        setVisible(true);
    }

    /**
     * Methode, die die Texte der GUI aktualisiert.
     */
    public void updateTexts() {
        setTitle(source.getMessages().getString("specifyPathTitle"));
        pathLabel.setText(source.getMessages().getString("path"));
        saveButton.setText(source.getMessages().getString("save"));
    }
}
