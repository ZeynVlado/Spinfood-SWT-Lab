package model.algorithm;

import controller.SystemApplication;
import model.*;
import model.calculation.Metrics;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Erstellt Paare basierend auf den Teilnehmern und deren Präferenzen.
 * Fügt zuerst konstante Paare hinzu (bereits erstellte Paare). Erstellt dann Paare basierend auf den Präferenzen der Teilnehmer.
 * Schließlich werden Paare aus den übrigen nichtgepaarten Teilnehmern erstellt.
 * Legt anschließend Paar-IDs fest.
 * Teilt die Paare in reguläre Paare und Nachfolgepaare auf.
 */
public class PairBuilder {
    /**
     * Die Instanz der Systemanwendung, die die Teilnehmerdaten und die Paare bereitstellt.
     */
    private final SystemApplication system;
    /**
     * Der Zähler für die Paar-IDs.
     */
    private int counterG;
    /**
     * Die Instanz der CriteriaChecker-Klasse, die die Kriterien für die Paarbildung überprüft.
     */
    private final CriteriaChecker criteriaChecker;

    /**
     * Konstruktor für die PairBuilder-Klasse.
     *
     * @param system Die Instanz der Systemanwendung, die die Teilnehmerdaten und die Paare bereitstellt.
     */
    public PairBuilder(SystemApplication system) {
        this.system = system;
        this.criteriaChecker = new CriteriaChecker(system);
        this.counterG = 0;
    }

    /**
     * Baut Paare basierend auf den Teilnehmern und deren Präferenzen.
     * Fügt zuerst konstante Paare hinzu und erstellt dann Paare basierend auf den Präferenzen der Teilnehmer.
     * Schließlich werden Paare aus den übrigen nichtgepaarten Teilnehmern erstellt.
     * Legt anschließend Paar-IDs fest.
     * Teilt die Paare in reguläre Paare und Nachfolgepaare auf.
     */
    public void buildPairs() {

        //TODO:
        // Entfernt Teilnehmer, die in WGs mit mehr als 3 Teilnehmern leben
        removeParticipantsWithSameKitchen(system.getParticipants());

        // Fügt konstante Paare hinzu
        system.getPairs().addAll(system.getPairsConstant());
        // Erstellt Paare basierend auf den Präferenzen der Teilnehmer
        createPairs("yes", "no");
        createPairs("yes", "maybe");
        createPairs("yes", "yes");
        createPairs("maybe", "no");
        createPairs("maybe", "maybe");
        // Erstellt Paare aus den übrigen nichtgepaarten Teilnehmern
        buildPairsFromRest(getUnpairedParticipants(system.getParticipants()));
        // Legt Paar-IDs fest
        setPairIds();
    }

    /**
     * Legt die Paar-IDs basierend auf dem Index der Paare im Paar-Array fest.
     */
    public void setPairIds() {
        for (int i = 0; i < system.getPairs().size(); i++) {
            system.getPairs().get(i).setPairID(i);
        }
    }

    /**
     * Erstellt Paare basierend auf den Küchenzuständen der Teilnehmer.
     * Durchläuft die Liste der Teilnehmer und überprüft, ob sie bereits gepaart sind.
     * Überprüft dann die Küchenzustände der Teilnehmer und erstellt ein Paar, wenn sie sich ergänzen und die Kriterien erfüllt sind.
     * Fügt das erstellte Paar zur Liste der Paare hinzu.
     * Setzt die Paarungsstatus der beteiligten Teilnehmer auf "gepaart".
     *
     * @param kitchenStatus1 Der Küchenstatus des ersten Teilnehmers.
     * @param kitchenStatus2 Der Küchenstatus des zweiten Teilnehmers.
     */
    public void createPairs(String kitchenStatus1, String kitchenStatus2) {

        for (int i = 0; i < system.getParticipants().size(); i++) {
            if (system.getParticipants().get(i).isPaired()) continue;

            for (int j = 0; j < system.getParticipants().size(); j++) {
                if (i == j) continue;
                if (system.getParticipants().get(j).isPaired() ) continue;

                if ((system.getParticipants().get(i).getKitchenStatus().getValue().equals(kitchenStatus1) &&
                        system.getParticipants().get(j).getKitchenStatus().getValue().equals(kitchenStatus2)) ||
                        (system.getParticipants().get(i).getKitchenStatus().getValue().equals(kitchenStatus2) &&
                                system.getParticipants().get(j).getKitchenStatus().getValue().equals(kitchenStatus1))) {

                    if (criteriaChecker.checkCriteriaConformancePair(system.getParticipants().get(i), system.getParticipants().get(j), counterG)) {

                        Pair pair = new Pair(system.getParticipants().get(i), system.getParticipants().get(j));

                        system.getPairs().add(pair);

                        counterG++;
                        system.getParticipants().get(i).setPaired(true);
                        system.getParticipants().get(j).setPaired(true);
                        break;
                    }
                }
            }
        }
    }

    /**
     * Erstellt Paare aus den restlichen nichtgepaarten Teilnehmern basierend auf den Konfigurationskriterien.
     * Je nach Konfiguration werden Nachfolger hinzugefügt, zufällige Paare erstellt oder die Kriterien für die Paarbildung herabgesetzt.
     *
     * @param rest Die Liste der nichtgepaarten Teilnehmer.
     */
    public void buildPairsFromRest(List<Participant> rest) {

        if (system.getSuccessorCriteria() == Criteria.REST_SUCCESSORS) {
            system.getSuccessors().addAll(rest);
        } else if (system.getSuccessorCriteria() == Criteria.ZERO_SUCCESSORS) {
            buildRandomPairs(rest);
        }
    }

    /**
     * Erstellt zufällige Paare aus den restlichen nichtgepaarten Teilnehmern.
     * Durchläuft die Liste der nichtgepaarten Teilnehmer und bildet zufällige Paare.
     * Paare werden gebildet, wenn mindestens einer der Teilnehmer Küchenbesitzer ist und der Altersunterschied innerhalb bestimmter Grenzen liegt.
     * Setzt den Paarungsstatus der beteiligten Teilnehmer auf "gepaart".
     * Fügt die erstellten Paare zur Liste der Paare hinzu.
     * Bestimmt die Nachfolger aus den nichtgepaarten Teilnehmern und fügt sie der Liste der Nachfolger hinzu.
     *
     * @param rest Die Liste der nichtgepaarten Teilnehmer.
     */
    public void buildRandomPairs(List<Participant> rest) {

        for (int i = 0; i < rest.size(); i++) {
            if (rest.get(i).isPaired()) continue;

            for (int j = 0; j < rest.size(); j++) {
                if (i == j) continue;
                if (rest.get(j).isPaired()) continue;

                if (criteriaChecker.checkKitchen(rest.get(i), rest.get(j)) &&
                        (rest.get(i).isKitchenOwner() || rest.get(j).isKitchenOwner()) &&
                        Metrics.calculateAgeDifferencePair(rest.get(i), rest.get(j)) <= 2) {

                    rest.get(i).setPaired(true);
                    rest.get(j).setPaired(true);
                    system.getPairs().add(new Pair(rest.get(i), rest.get(j)));
                    break;
                }
            }
        }
        system.getSuccessors().addAll(getUnpairedParticipants(rest));
    }


    /**
     * Gibt eine Liste der nichtgepaarten Teilnehmer zurück.
     * Durchläuft die Liste der Teilnehmer und fügt diejenigen, die nicht gepaart sind, zu einer separaten Liste hinzu.
     *
     * @param participants Die Liste der Teilnehmer.
     * @return Eine Liste der nichtgepaarten Teilnehmer.
     */
    public List<Participant> getUnpairedParticipants(List<Participant> participants) {
        List<Participant> unPaired = new ArrayList<>();
        for (Participant participant : participants) {
            if (!participant.isPaired()) {
                unPaired.add(participant);
            }
        }
        return unPaired;
    }

    /**
     * Entfernt Teilnehmer, die in WGs mit mehr als 3 Teilnehmern leben.
     */
    public void removeParticipantsWithSameKitchen(List<Participant> participants) {
        Map<String, List<Participant>> kitchenGroups = participants.stream() // Gruppiere Teilnehmer nach Küche.
                .filter(Participant::isKitchenOwner) // Filtere Teilnehmer, die keine Küche haben raus (wg. Überbelegung).
                .collect(Collectors.groupingBy(PairBuilder::getKitchenCoordinates)); // Gruppiere Teilnehmer nach Küche (Koordinaten) in einer Map.

        kitchenGroups.values().stream() // Iteriere über die Gruppen.
                .filter(group -> group.size() > 3) // Filtere Gruppen, die mehr als 3 Teilnehmer enthalten.
                .forEach(participants::removeAll); // Entferne alle Teilnehmer aus der Gruppe.
    }

    //Hilfsmethoden
    private static String getKitchenCoordinates(Participant participant) {
        return participant.getKitchen().latitude() + "," + participant.getKitchen().longitude();
    }
}
