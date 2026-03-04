package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Die Klasse OpenGui ermöglicht es dem Benutzer, eine CSV-Datei auszuwählen und deren Inhalt in einer Tabelle anzuzeigen.
 */
public class OpenGui extends JDialog {

    /**
     * Die Haupt-GUI-Anwendung.
     */
    private final ApplicationGui source;
    /**
     * Das Textfeld zur Eingabe des Dateipfads.
     */
    private JTextField pathTextField;
    /**
     * Das Label für das Textfeld zur Eingabe des Dateipfads.
     */
    private JLabel pathLabel;
    /**
     * Die Schaltfläche zum Öffnen der Datei.
     */
    private JButton openButton;

    /**
     * Konstruktor für die OpenGui.
     *
     * @param source Die Haupt-GUI-Anwendung.
     */
    public OpenGui(ApplicationGui source) {
        this.source = source;
        setTitle("Open .csv file");
        setSize(300, 150);
        setLocationRelativeTo(source);
        setModal(true);
        setLayout(null);
        addOpenGuiComponents();
    }

    /**
     * Fügt die GUI-Komponenten hinzu.
     *
     */
    private void addOpenGuiComponents() {
        addFilePathTextField();
        addOpenButton();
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
     * Fügt die Schaltfläche zum Öffnen der Datei hinzu.
     *
     */
    private void addOpenButton(){
        openButton = new JButton("Open");
        openButton.setBounds(200, 90, 80, 20);

        openButton.addActionListener(_ -> {
            String path = pathTextField.getText();
            try {
                JTable table = readCSVToJTable(path);
                source.addTableWithScrollPane(table);

                // Dateipfad in das System einfügen
                source.getApplication().setFilePathParticipants(pathTextField.getText());
                setVisible(false);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        add(openButton);
    }

    /**
     * Liest eine CSV-Datei und konvertiert deren Inhalt in eine JTable.
     *
     * @param filePath Der Pfad zur CSV-Datei.
     * @return Eine JTable, die den Inhalt der CSV-Datei darstellt.
     * @throws IOException wenn ein Fehler beim Lesen der Datei auftritt.
     */
    public JTable readCSVToJTable(String filePath) throws IOException {
        JTable table = new JTable();
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        String line;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            if ((line = br.readLine()) != null) {
                String[] headers = line.split(",");
                for (String header : headers) {
                    model.addColumn(header);
                }
            }

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                model.addRow(data);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return new JTable();
        }
        return table;
    }

    /**
     * Aktualisiert die Texte der GUI-Komponenten basierend auf der aktuellen Spracheinstellung.
     */
    public void updateTexts() {
        setTitle(source.getMessages().getString("openTitle"));
        pathLabel.setText(source.getMessages().getString("path"));
        openButton.setText(source.getMessages().getString("open"));
    }
}
