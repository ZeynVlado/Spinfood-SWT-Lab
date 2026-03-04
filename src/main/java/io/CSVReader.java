package io;

import controller.SystemApplication;
import model.Kitchen;
import model.Pair;
import model.Participant;
import model.Party;

import javax.swing.table.DefaultTableModel;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

/**
 * Diese Klasse liest Daten aus CSV-Dateien und fügt sie in die Anwendung ein.
 */
public class CSVReader {

    /**
     * Die Anwendung, die die CSV-Datei liest.
     */
    private final SystemApplication application;

    /**
     * Konstruktor für die CSVReader-Klasse.
     *
     * @param application Die Instanz der SystemApplication, die die Teilnehmerdaten und den Dateipfad bereitstellt.
     */
    public CSVReader(SystemApplication application) {
        this.application = application;
    }

    /**
     * Liest Teilnehmerdaten aus einer CSV-Datei und lädt sie ein.
     *
     * @throws IOException wenn ein Fehler beim Lesen der Datei auftritt.
     */
    public void readCsvParticipants() throws IOException {
        String line;
        DefaultTableModel model = new DefaultTableModel();

        //Versuche, die CSV-Datei zu lesen
        try (BufferedReader br = new BufferedReader(new FileReader(application.getFilePathParticipants()))) {
            // Wenn die Datei nicht leer ist, füge Spaltenüberschriften hinzu
            if ((line = br.readLine()) != null) {
                String[] headers = line.split(",");
                for (String header : headers) {
                    model.addColumn(header);
                }
            }
            // Lese die Zeilen der CSV-Datei und füge die Daten der Tabellenansicht hinzu
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                readParticipantFromData(data);
                model.addRow(data);
            }
        }
    }

    /**
     * Diese Methode liest die Standortdaten aus einer CSV-Datei und erstellt eine {@link Party}.
     *
     * @throws IOException wenn ein Fehler beim Lesen der Datei auftritt.
     */
    public void readCsvLocation() throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(application.getFilePathLocation()))) {
            br.readLine(); // Überspringe die erste Zeile (Header)
            String[] values = br.readLine().split(",");
            Party partyLocation = new Party(Double.parseDouble(values[0]), Double.parseDouble(values[1]));
            application.setParty(partyLocation.partyLongitude(), partyLocation.partyLatitude());
        }
    }

    /**
     * Liest Teilnehmerinformationen aus einem Array von Strings und erstellt {@link Participant} oder {@link Pair}.
     *
     * @param arr Ein Array von Strings, das die Teilnehmerinformationen enthält.
     */
    public void readParticipantFromData(String[] arr) {

        Participant participant; // Der Teilnehmer, der erstellt wird

        if (arr[6].equals("yes") || arr[6].equals("maybe")) { // Überprüfe, ob der Teilnehmer eine Küche hat und erstelle ihn
            participant = new Participant(arr[1], arr[2], arr[3], Integer.parseInt(arr[4]), arr[5], arr[6],
                    new Kitchen(parseDoubleOrZero(arr[7]), Double.parseDouble(arr[8]), Double.parseDouble(arr[9])));

            if (arr.length > 10) { // Überprüfe, ob zusätzliche Informationen über gepaarte Teilnehmer vorhanden sind
                readPairFromData(participant, Arrays.copyOfRange(arr, 10, arr.length));
            } else { // Füge den Teilnehmer der Liste der Teilnehmer hinzu
                application.getParticipants().add(participant);
            }

        } else { // Falls der Teilnehmer keine Küche hat, füge ihn der Liste der Teilnehmer mit einer leeren Küche hinzu
            participant = new Participant(arr[1], arr[2], arr[3], Integer.parseInt(arr[4]), arr[5], "no", null);
            application.getParticipants().add(participant);
        }
    }

    /**
     * Parsed einen String in eine double-Zahl oder gibt 0.0 zurück, wenn der String null oder leer ist.
     * (Falls keine Etage zugewiesen ist, soll Etage 0 angenommen werden).
     *
     * @param s Der zu parsende String.
     * @return Der geparste double-Wert oder 0.0, wenn der String null oder leer ist.
     */
    public double parseDoubleOrZero(String s) {
        return s == null || s.isEmpty() ? 0.0 : Double.parseDouble(s);
    }

    /**
     * Liest die Paarinformationen aus einem Array von Strings und erstellt ein {@link Pair}.
     *
     * @param participant1 Der erste Teilnehmer des Paares.
     * @param arr Ein Array von Strings, das die Informationen des zweiten Teilnehmers enthält.
     */
    public void readPairFromData(Participant participant1, String[] arr) {
        Pair pair = new Pair(participant1, new Participant(arr[0], arr[1], "none", Double.parseDouble(arr[2]), arr[3], "no", null));
        pair.setPairedRegistered(true);
        application.getPairsConstant().add(pair);
    }
}
