package io;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.swing.table.DefaultTableModel;
import java.io.*;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Diese Klasse testet die Funktionalitäten des CSVExporters.
 */
public class CSVExporterTest {

    /**
     * Ein TableModel mit Testdaten.
     */
    private DefaultTableModel tableModel;
    /**
     * Der Pfad zur Testdatei.
     */
    private String filePathTest;

    /**
     * Initialisiert das TableModel mit Beispieldaten vor jedem Test.
     * Die Testdatei wird auf "test_export.csv" gesetzt.
     */
    @BeforeEach
    public void setUp() {
        String[] columnNames = {"ID", "Name", "FoodPreference", "Age", "Sex", "Kitchen", "Kitchen_Story", "Kitchen_Longitude", "Kitchen_Latitude"}; // Spaltennamen
        Object[][] data = { // Testdaten
                {"004670cb-47f5-40a4-87d8-5276c18616ec", "Person1", "veggie", 21, "male", "maybe", 3.0, 8.673368271555807, 50.5941282715558}, // Zeile 1
                {"01a099db-22e1-4fc3-bbf5-db738bc2c10b", "Person2", "none", 26, "male", "yes", 1.0, 8.718914539788807, 50.590899839788804}, // Zeile 2
                {"01be5c1f-4aa1-458d-a530-b1c109ffbb55", "Person3", "vegan", 22, "male", "yes", 3.0, 8.681372017093311, 50.5820794170933}, // Zeile 3
                {"01d7c33d-1cbb-4b5b-b3a2-1e02bd5f6e9e", "Person4", "meat", 24, "female", "maybe", 1.0, 8.688428785207052, 50.58700385820764}, // Zeile 4
                {"025fe4e8-1d2b-4e6c-bcf2-c0e1c9f64a6b", "Person5", "vegan", 21, "female", "yes", 3.0, 8.77666008768752, 50.599423987687545} // Zeile 5
        };
        tableModel = new DefaultTableModel(data, columnNames); // TableModel mit Testdaten
        filePathTest = "test_export.csv"; // Testdatei
    }

    /**
     * Löscht die Testdateien nach jedem Test, falls sie existieren.
     */
    @AfterEach
    public void deleteTestFile() {
        File file = new File(filePathTest); // test_export.csv
        if (file.exists()) {
            assertTrue(file.delete(), "Die Testdatei sollte gelöscht werden.");
        }
        File newFile = new File("test_export_1.csv"); // test_export_1.csv
        if (newFile.exists()) {
            assertTrue(newFile.delete(), "Die zusätzliche Testdatei sollte gelöscht werden.");
        }
        File directory = new File("test_directory"); // test_directory
        if (directory.exists()) {
            for (File f : Objects.requireNonNull(directory.listFiles())) { // test_directory/export.csv
                assertTrue(f.delete(), "Die Dateien im Verzeichnis sollten gelöscht werden.");
            }
            assertTrue(directory.delete(), "Das Testverzeichnis sollte gelöscht werden.");
        }
        File nonCsvFile = new File("test_export.txt.csv"); // test_export.txt.csv
        if (nonCsvFile.exists()) {
            assertTrue(nonCsvFile.delete(), "Die zusätzliche CSV-Datei sollte gelöscht werden.");
        }
        File fileWithNulls = new File("test_export_with_nulls.csv"); // test_export_with_nulls.csv
        if (fileWithNulls.exists()) {
            assertTrue(fileWithNulls.delete(), "Die CSV-Datei mit Nullwerten sollte gelöscht werden.");
        }
    }

    /**
     * Testet die Methode exportTableToCSV.
     * @throws IOException falls ein Fehler beim Lesen oder Schreiben der Datei auftritt.
     */
    @Test
    public void testExportTableToCSV() throws IOException {
        // Exportiert das TableModel in eine CSV-Datei
        CSVExporter.exportTableToCSV(tableModel, filePathTest);

        // Überprüft, ob die Datei erstellt wurde und existiert
        File file = new File(filePathTest);
        assertTrue(file.exists(), "Die CSV-Datei sollte erstellt werden.");

        // Überprüft, ob die Daten in der CSV-Datei korrekt sind
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int rowIndex = 0;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(";");
                for (int colIndex = 0; colIndex < values.length; colIndex++) {
                    assertEquals(tableModel.getValueAt(rowIndex, colIndex).toString(), values[colIndex]);
                }
                rowIndex++;
            }
            // Überprüft, ob die Anzahl der Zeilen in der CSV-Datei mit dem TableModel übereinstimmt
            assertEquals(tableModel.getRowCount(), rowIndex, "Die Anzahl der Zeilen in der CSV-Datei sollte mit dem TableModel übereinstimmen.");
        }
    }

    /**
     * Testet die Methode exportTableToCSV, wenn bereits eine Datei mit demselben Namen existiert.
     * @throws IOException falls ein Fehler beim Erstellen oder Lesen der Datei auftritt.
     */
    @Test
    public void testExportTableToCSVWhenFileExists() throws IOException {
        // Erstellt eine Datei mit demselben Namen wie die Testdatei (test_export.csv) und überprüft, ob sie erstellt wurde (existiert)
        File file = new File(filePathTest);
        if (!file.exists()) {
            assertTrue(file.createNewFile(), "Die Datei sollte erstellt werden.");
        }
        // Exportiert das TableModel in eine CSV-Datei mit demselben Namen
        CSVExporter.exportTableToCSV(tableModel, filePathTest);

        // Überprüft, ob die Datei erstellt wurde und eine neue Datei mit einem anderen Namen erstellt wurde
        assertTrue(file.exists(), "Die ursprüngliche CSV-Datei sollte existieren.");
        File newFile = new File("test_export_1.csv");
        // Überprüft, ob die neue Datei erstellt wurde und die alte Datei nicht überschrieben wurde (neuer Name)
        assertTrue(newFile.exists(), "Eine neue CSV-Datei mit einem anderen Namen sollte erstellt werden.");
    }

    /**
     * Testet die Methode exportTableToCSV, wenn der Pfad ein Verzeichnis ist.
     * @throws FileNotFoundException falls der Pfad ungültig ist.
     */
    @Test
    public void testExportTableToCSVWhenPathIsDirectory() throws FileNotFoundException {
        // Erstellt ein Verzeichnis und überprüft, ob es erstellt wurde
        File directory = new File("test_directory");
        if (!directory.exists()) {
            assertTrue(directory.mkdir(), "Das Verzeichnis sollte erstellt werden.");
        }
        // Exportiert das TableModel in eine CSV-Datei im Verzeichnis
        CSVExporter.exportTableToCSV(tableModel, "test_directory");

        // Überprüft, ob die Datei im Verzeichnis erstellt wurde
        File file = new File("test_directory/export.csv");
        assertTrue(file.exists(), "Die CSV-Datei sollte im Verzeichnis erstellt werden.");
    }

    /**
     * Testet die Methode exportTableToCSV, wenn der Dateiname keine .csv-Erweiterung hat.
     * @throws FileNotFoundException falls der Pfad ungültig ist.
     */
    @Test
    public void testExportTableToCSVWhenFileNameHasNoCsvExtension() throws FileNotFoundException {
        // Exportiert das TableModel in eine CSV-Datei mit einem Dateinamen ohne .csv-Erweiterung
        String filePath = "test_export.txt";
        CSVExporter.exportTableToCSV(tableModel, filePath);

        // Überprüft, ob die Datei mit der .csv-Erweiterung erstellt wurde
        File file = new File(filePath + ".csv");
        assertTrue(file.exists(), "Die CSV-Datei sollte mit einer .csv-Erweiterung erstellt werden.");
    }

    /**
     * Testet die Methode exportTableToCSV mit null Werten im TableModel.
     * @throws IOException falls ein Fehler beim Lesen oder Schreiben der Datei auftritt.
     */
    @Test
    public void testExportTableToCSVWithNullValues() throws IOException {
        String[] columnNames = {"ID", "Name", "FoodPreference", "Age", "Sex", "Kitchen", "Kitchen_Story", "Kitchen_Longitude", "Kitchen_Latitude"}; // Spaltennamen
        Object[][] data = { // Testdaten mit null Werten
                {null, "Person1", "veggie", 21, "male", "maybe", 3.0, 8.673368271555807, 50.5941282715558}, // Zeile 1
                {"01a099db-22e1-4fc3-bbf5-db738bc2c10b", null, "none", 26, "male", "yes", 1.0, 8.718914539788807, 50.590899839788804}, // Zeile 2
                {"01be5c1f-4aa1-458d-a530-b1c109ffbb55", "Person3", null, 22, "male", "yes", 3.0, 8.681372017093311, 50.5820794170933}, // Zeile 3
                {"01d7c33d-1cbb-4b5b-b3a2-1e02bd5f6e9e", "Person4", "meat", null, "female", "maybe", 1.0, 8.688428785207052, 50.58700385820764}, // Zeile 4
                {"025fe4e8-1d2b-4e6c-bcf2-c0e1c9f64a6b", "Person5", "vegan", 21, null, "yes", 3.0, 8.77666008768752, 50.599423987687545} // Zeile 5
        };
        tableModel = new DefaultTableModel(data, columnNames); // TableModel mit Testdaten mit null Werten
        String filePath = "test_export_with_nulls.csv"; // Testdatei
        CSVExporter.exportTableToCSV(tableModel, filePath); // Exportiert das TableModel in eine CSV-Datei

        // Überprüft, ob die Datei erstellt wurde
        File file = new File(filePath);
        assertTrue(file.exists(), "Die CSV-Datei sollte erstellt werden.");

        // Überprüft, ob die Daten in der CSV-Datei korrekt gespeichert wurden (mit null Werten)
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int rowIndex = 0;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(";");
                for (int colIndex = 0; colIndex < values.length; colIndex++) {
                    assertEquals(tableModel.getValueAt(rowIndex, colIndex) != null ? tableModel.getValueAt(rowIndex, colIndex).toString() : "", values[colIndex]);
                }
                rowIndex++;
            }
            // Überprüft, ob die Anzahl der Zeilen in der CSV-Datei mit dem TableModel übereinstimmt
            assertEquals(tableModel.getRowCount(), rowIndex, "Die Anzahl der Zeilen in der CSV-Datei sollte mit dem TableModel übereinstimmen.");
        }
    }

    /**
     * Testet die Methode exportTableToCSV, um das Exception-Handling zu überprüfen.
     */
    @Test
    public void testExportTableToCSVExceptionHandling() {
        // Exportiert das TableModel in eine CSV-Datei mit einem ungültigen Pfad
        String invalidFilePath = "\0invalid_path/test_export.csv";
        // Überprüft, ob eine FileNotFoundException geworfen wird
        assertThrows(FileNotFoundException.class, () -> CSVExporter.exportTableToCSV(tableModel, invalidFilePath));
    }
}
