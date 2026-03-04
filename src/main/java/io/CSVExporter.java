package io;

import javax.swing.table.DefaultTableModel;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Diese Klasse exportiert Daten aus einem DefaultTableModel in eine CSV-Datei.
 */
public class CSVExporter {

    /**
     * Exportiert die Daten eines DefaultTableModel in eine CSV-Datei.
     *
     * @param tableModel das DefaultTableModel, das die zu exportierenden Daten enthält
     * @param filePath   der Pfad zur CSV-Datei. Wenn der Pfad ein Verzeichnis ist, wird ein Standard-Dateiname verwendet.
     * @throws FileNotFoundException wenn die Datei nicht geschrieben werden kann
     */
    public static void exportTableToCSV(DefaultTableModel tableModel, String filePath) throws FileNotFoundException {
        // Erstellen eines File-Objekts für den angegebenen Pfad
        File file = new File(filePath);

        // Wenn der angegebene Pfad ein Verzeichnis ist, wird ein Standard-Dateiname verwendet.
        if (file.isDirectory()) {
            file = new File(filePath, "export.csv");
        } else {
            // Überprüfen, ob die Datei die Erweiterung .csv hat, wenn nicht, hinzufügen
            if (!file.getName().toLowerCase().endsWith(".csv")) {
                file = new File(file.getAbsolutePath() + ".csv");
            }
        }

        // Extrahieren des Basis-Dateinamens und der Erweiterung
        String baseFileName = file.getName();
        String fileDirectory = file.getParent();
        String fileExtension = "";
        int dotIndex = baseFileName.lastIndexOf('.');
        if (dotIndex > 0) {
            fileExtension = baseFileName.substring(dotIndex);
            baseFileName = baseFileName.substring(0, dotIndex);
        }
        // Generieren eines neuen Dateinamens, wenn die Datei bereits existiert
        int counter = 1;
        while (file.exists()) {
            String newFileName = baseFileName + "_" + counter + fileExtension;
            file = new File(fileDirectory, newFileName);
            counter++;
        }

        // Schreiben der Daten in die CSV-Datei
        try (FileWriter csvWriter = new FileWriter(file)) {
            int rowCount = tableModel.getRowCount();
            int colCount = tableModel.getColumnCount();
            // Schreiben der Zeilen und Spalten in die Datei
            for (int i = 0; i < rowCount; i++) {
                for (int j = 0; j < colCount; j++) {
                    Object cellValue = tableModel.getValueAt(i, j);
                    csvWriter.write(cellValue != null ? cellValue.toString() : "");
                    if (j < colCount - 1) {
                        csvWriter.write(";");
                    }
                }
                csvWriter.write("\n");
            }
        } catch (IOException e) {
            throw new FileNotFoundException("Die Datei konnte nicht geschrieben werden." + e.getMessage());
        }
    }
}
