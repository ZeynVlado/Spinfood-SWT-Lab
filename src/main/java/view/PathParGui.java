package view;

import javax.swing.*;
import java.io.IOException;

/**
 * Die Klasse PathParGui ermöglicht es dem Benutzer, den Pfad zur Teilnehmerliste-CSV-Datei anzugeben und zu speichern.
 */
public class PathParGui extends JDialog {

    /**
     * Die Haupt-GUI-Anwendung.
     */
    private final ApplicationGui source;

    /**
     * Das Textfeld zur Eingabe des Dateipfads.
     */
    private JTextField pathTextField;

    /**
     * Der zuletzt gespeicherte Dateipfad.
     */
    private String savedPath = "src/main/resources/teilnehmerliste.csv";

    /**
     * Das Label für den Dateipfad.
     */
    private JLabel pathLabel;
    /**
     * Die Schaltfläche zum Speichern des Dateipfads.
     */
    private JButton saveButton;

    /**
     * Konstruktor für die PathParGui.
     *
     * @param source Die Haupt-GUI-Anwendung.
     */
    public PathParGui(ApplicationGui source) {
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
            source.getApplication().setFilePathParticipants(savedPath);
            try {
                source.getApplication().readParticipants();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            System.out.println(source.getApplication().getFilePathParticipants());

            setVisible(false);
        });
        add(saveButton);
    }

    /**
     * Zeigt den Dialog an und setzt den aktuellen Dateipfad im Textfeld.
     */
    public void showDialog() {
        pathTextField.setText(savedPath); // Setzt das letzte gespeicherte Pfad in das Textfeld
        setVisible(true); // Zeigt das Dialogfenster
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
