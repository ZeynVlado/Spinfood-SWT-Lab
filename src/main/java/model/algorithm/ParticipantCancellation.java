package model.algorithm;

import controller.SystemApplication;
import model.Criteria;
import model.Pair;
import model.Participant;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Diese Klasse implementiert die Funktionalität, um Teilnehmende aus dem Matching-Algorithmus zu entfernen.
 */
public class ParticipantCancellation {

    /**
     * Das System, in dem die Teilnehmenden und Paare gespeichert sind.
     */
    private final SystemApplication system;

    /**
     * Erzeugt eine neue Instanz der Klasse ParticipantCancellation.
     *
     * @param system Das System, in dem die Teilnehmenden und Paare gespeichert sind.
     */
    public ParticipantCancellation(SystemApplication system) {
        this.system = system;
    }

    /**
     * Entfernt die Teilnehmenden mit den angegebenen Namen oder IDs aus dem Matching-Algorithmus.
     *
     * @param participantNamesOrIDs Die Namen oder IDs der Teilnehmenden, die entfernt werden sollen.
     * @return true, wenn mindestens ein Teilnehmender entfernt wurde, ansonsten false.
     */
    public boolean removeParticipants(String[] participantNamesOrIDs) {
        boolean success = false;
        List<Participant> toRemove = new ArrayList<>();
        for (String name : participantNamesOrIDs) {
            List<Participant> participants = findParticipantByNameOrID(name);
            toRemove.addAll(participants);
            if (!participants.isEmpty()) {
                success = true;
            }
        }

        handlePairedCancellation(toRemove);
        handleSingleCancellation(toRemove);
        handleCancellationPairedRegistered(toRemove);
        handleCancellationSuccessors(toRemove);

        return success;
    }

    /*TODO:
       Ablauf: Es wird geprüft, ob sich eine Teilnehmende, die abgesagt hat, allein angemeldet hat.
       Dann wird sie durch eine Teilnehmende aus der Nachrückerliste ersetzt, falls möglich.
    */
    /**
     * Behandelt die Absage von Teilnehmenden, die sich allein angemeldet haben.
     * Wenn möglich, wird die abgesagte Teilnehmende durch eine Teilnehmende aus der Nachrückerliste ersetzt.
     * @param participants Die Liste der abgesagten Teilnehmenden.
     *                     Diese Liste enthält nur Teilnehmende, die sich allein angemeldet haben.
     */
    public void handleSingleCancellation(List<Participant> participants) {
        for (Participant participant : participants) {

            Pair pair = findPairByParticipant(participant);

            if (pair != null && !system.getSuccessors().isEmpty() && !pair.isPairedRegistered()) {

                if (participants.contains(pair.getParticipant1()) && !participants.contains(pair.getParticipant2())) {
                    system.getParticipants().remove(pair.getParticipant1());
                    pair.setParticipant1(system.getSuccessors().getFirst()); //FIFO: First in First out
                    system.getSuccessors().removeFirst(); //FIFO: First in First out

                } else if (participants.contains(pair.getParticipant2()) && !participants.contains(pair.getParticipant1())) {
                    system.getParticipants().remove(pair.getParticipant2());
                    pair.setParticipant2(system.getSuccessors().getFirst()); //FIFO: First in First out
                    system.getSuccessors().removeFirst(); //FIFO: First in First out
                }
            }
        }
    }

    /*TODO:
       Ablauf: Wenn zwei Teilnehmende, die sich als Pärchen angemeldet haben, zusammen absagen,
       wird dieses Pärchen durch ein nachrückendes Pärchen oder zwei einzelne Teilnehmende ersetzt, wenn möglich.
    */
    /**
     * Behandelt die Absage von Teilnehmenden, die sich als Pärchen angemeldet haben.
     * Wenn möglich, wird das abgesagte Pärchen durch ein nachrückendes Pärchen oder zwei einzelne Teilnehmende ersetzt.
     * @param participants Die Liste der abgesagten Teilnehmenden.
     *                     Diese Liste enthält nur Teilnehmende, die sich als Pärchen angemeldet haben.
     */
    public void handlePairedCancellation(List<Participant> participants) {
        for (Participant participant : participants) {

            Pair pair = findPairByParticipant(participant);

            if (pair != null && participants.contains(pair.getParticipant1()) && participants.contains(pair.getParticipant2()) && !pair.isPairedRegistered()) {

                system.getParticipants().remove(pair.getParticipant1());
                system.getParticipants().remove(pair.getParticipant2());

                if (!system.getSuccessorPairs().isEmpty()) {
                    pair.setParticipant1(system.getSuccessorPairs().getFirst().getParticipant1()); //FIFO: First in First out
                    pair.setParticipant2(system.getSuccessorPairs().getFirst().getParticipant2()); //FIFO: First in First out
                    system.getSuccessorPairs().removeFirst();

                } else if (system.getSuccessors().size() >= 2) {
                    pair.setParticipant1(system.getSuccessors().getFirst()); //FIFO: First in First out
                    system.getSuccessors().removeFirst();
                    pair.setParticipant2(system.getSuccessors().getFirst()); //FIFO: First in First out
                    system.getSuccessors().removeFirst();

                } else {
                    system.getPairs().remove(pair);
                }
            }
        }
    }

    /**
     * Sucht die Teilnehmenden mit dem angegebenen Namen oder der angegebenen ID.
     * @param name_ID Der Name oder die ID der Teilnehmenden.
     * @return Die Liste der Teilnehmenden mit dem angegebenen Namen oder der angegebenen ID.
     */
    public List<Participant> findParticipantByNameOrID(String name_ID) {
        List<Participant> participants = new ArrayList<>();
        for (Pair pair : system.getPairs()) {
            if (pair.getParticipant1().getName().equals(name_ID) || pair.getParticipant1().getId().equals(name_ID)) {
                participants.add(pair.getParticipant1());
            } else if (pair.getParticipant2().getName().equals(name_ID) || pair.getParticipant2().getId().equals(name_ID)) {
                participants.add(pair.getParticipant2());
            }
        }
        for (Participant participant : system.getSuccessors()) {
            if (participant.getName().equals(name_ID) || participant.getId().equals(name_ID)) {
                participants.add(participant);
            }
        }
        for (Participant participant : system.getParticipants()) {
            if (participant.getName().equals(name_ID) || participant.getId().equals(name_ID)) {
                participants.add(participant);
            }
        }
        return participants;
    }

    /**
     * Sucht das Pärchen, das die angegebene Teilnehmende enthält.
     * @param participant Die Teilnehmende.
     * @return Das Pärchen, das die angegebene Teilnehmende enthält.
     */
    public Pair findPairByParticipant(Participant participant) {
        for (Pair pair : system.getPairs()) {
            if (pair.getParticipant1().equals(participant) || pair.getParticipant2().equals(participant)) {
                return pair;
            }
        }
        return null;
    }

    /* TODO:
        Wenn sich eine einzelne absagende Teilnehmende im Pärchen angemeldet hat, wird die zweite Person dieses Pärchens
        in die Nachrückerliste für Teilnehmende aufgenommen und eine andere nachrückende Person gesucht,
        mit der sie ein gültiges Pärchen bilden kann
    */
    /**
     * Behandelt die Absage von Teilnehmenden, die sich als Pärchen angemeldet haben und die zweite Person des Pärchens in der Nachrückerliste aufnimmt.
     * @param participants Die Liste der abgesagten Teilnehmenden.
     *                     Diese Liste enthält nur Teilnehmende, die sich als Pärchen angemeldet haben.
     */
    public void handleCancellationPairedRegistered(List<Participant> participants) {
        List<Pair> pairsToRemove = new ArrayList<>();

        for (Pair pair : system.getPairsConstant()) {
            if (pair != null) {

                if (participants.contains(pair.getParticipant1()) && !participants.contains(pair.getParticipant2())) {

                    if (system.getSuccessors().isEmpty()) {
                        system.getSuccessors().add(pair.getParticipant2());
                    } else {
                        pairsToRemove.add(pair);
                        pair.setPairedRegistered(false);
                        Pair newPair = new Pair(system.getSuccessors().getFirst(), pair.getParticipant2());
                        system.getSuccessors().removeFirst();
                        system.getSuccessorPairs().add(newPair);
                    }

                } else if (participants.contains(pair.getParticipant2()) && !participants.contains(pair.getParticipant1())) {

                    if (system.getSuccessors().isEmpty()) {
                        system.getSuccessors().add(pair.getParticipant1());
                    } else {
                        pairsToRemove.add(pair);
                        pair.setPairedRegistered(false);
                        Pair newPair = new Pair(system.getSuccessors().getFirst(), pair.getParticipant1());
                        system.getSuccessors().removeFirst();
                        system.getSuccessorPairs().add(newPair);
                    }

                } else if (participants.contains(pair.getParticipant1()) && participants.contains(pair.getParticipant2())) {
                    pairsToRemove.add(pair);
                }
            }
        }

        for (Pair pair : pairsToRemove) {
            system.getPairs().remove(pair);
            system.getPairsConstant().remove(pair);
        }
    }

    /**
     * Behandelt die Absage von Teilnehmenden, die Nachrücker sind.
     * @param participants Die Liste der abgesagten Teilnehmenden.
     *                     Diese Liste enthält nur Teilnehmende, die Nachrücker sind.
     */
    public void handleCancellationSuccessors(List<Participant> participants) {
        List<Pair> pairsToRemove = new ArrayList<>();
        List<Participant> successorsToRemove = new ArrayList<>();

        for(Participant participant : system.getSuccessors()){
            if(participants.contains(participant)){
                successorsToRemove.add(participant);
            }
        }

        for (Pair pair : system.getSuccessorPairs()) {
            if (participants.contains(pair.getParticipant1()) && participants.contains(pair.getParticipant2())) {
                pairsToRemove.add(pair);
            } else if (participants.contains(pair.getParticipant1())) {
                system.getSuccessors().add(pair.getParticipant2());
                pairsToRemove.add(pair);
            } else if (participants.contains(pair.getParticipant2())) {
                system.getSuccessors().add(pair.getParticipant1());
                pairsToRemove.add(pair);
            }
        }
        system.getSuccessorPairs().removeAll(pairsToRemove);
        system.getSuccessors().removeAll(successorsToRemove);
    }
}
