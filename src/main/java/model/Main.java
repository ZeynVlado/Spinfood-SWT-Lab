package model;

import controller.SystemApplication;
import view.ApplicationGui;

import java.io.IOException;

/**
 * Main Klasse des Programms. Hier wird die Anwendung gestartet.
 * Die Main Klasse liest die CSV Dateien ein und gibt die Anzahl der eingelesenen Teilnehmer und Paare aus.
 * Die Main Klasse erstellt ein Partyobjekt und gibt die Party Location aus.
 * Main Klasse erstellt ein ApplicationGui Objekt und zeigt das GUI an.
 * Main Klasse fängt Fehler ab und gibt eine Fehlermeldung aus.
 */
public class Main {

    /**
     * Main Methode des Programms. Hier wird die Anwendung gestartet.
     *
     * @param args Argumente, die beim Start des Programms übergeben werden können.
     */
    public static void main(String[] args) throws IOException {

        // Erstellen eines ApplicationGui Objekts und Anzeigen des GUI
        ApplicationGui applicationGui;
        try {
            applicationGui = new ApplicationGui();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        applicationGui.setVisible(true);


        SystemApplication application = new SystemApplication("src/main/resources/teilnehmerliste.csv", "src/main/resources/partylocation.csv",
                Criteria.MINIMIZE_PREFERENCE_DEVIATION,
                Criteria.MINIMIZE_AGE_DIFFERENCE,
                Criteria.MINIMIZE_SEX_DIVERSITY,
                Criteria.ZERO_SUCCESSORS);


        for (Pair pair : application.getPairs()) {
            System.out.println(pair);
            System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------------------");
        }

        for (Pair pair : application.getSuccessorPairs()) {
            System.out.println(pair);
            System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------------------");
        }

        for (Participant participant : application.getSuccessors()) {
            System.out.println(participant);
            System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------------------");
        }
        for (Participant participant : application.getParticipants()) {
            if (participant.isPaired()) continue;
            System.out.println(participant);
            System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------------------");
        }

        System.out.println("Anzahl der eingelesenen Teilnehmer: " + application.getParticipants().size());
        System.out.println("Anzahl der eingelesenen Paare: " + application.getPairs().size());
        System.out.println("Anzahl der eingelesenen Nachfolger: " + application.getSuccessors().size());
        System.out.println("Anzahl der eingelesenen Paarungen Nachfolger: " + application.getSuccessorPairs().size());
        System.out.println("Anzahl der eingelesenen Teilnehmer mit Paarungsstatus: " + application.getParticipants().stream().filter(Participant::isPaired).count());
    }
}
