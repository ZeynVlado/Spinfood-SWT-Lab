package view;

import controller.SystemApplication;
import model.algorithm.ParticipantCancellation;

import javax.swing.*;
import java.awt.*;
import java.util.ResourceBundle;

/**
 * Dialogfenster zur Stornierung von Teilnehmern.
 */
public class CancelParticipantsGui extends JDialog {

    /**
     * Die Systemanwendung, auf die zugegriffen werden soll.
     */
    private final SystemApplication application;
    /**
     * Textfeld, in dem die zu stornierenden Teilnehmer eingegeben werden.
     */
    private JTextArea participantsTextArea;
    /**
     * Button zum Stornieren der Teilnehmer.
     */
    private JButton cancelButton;
    /**
     * Label, das den Benutzer auffordert, die zu stornierenden Teilnehmer einzugeben.
     */
    private JLabel label;
    /**
     * ResourceBundle für die Texte in der aktuellen Sprache.
     */
    private ResourceBundle messages;

    /**
     * Konstruktor für das Dialogfenster zur Stornierung von Teilnehmern.
     *
     * @param owner       Das übergeordnete Fenster (normalerweise die Hauptanwendung).
     * @param application Die Systemanwendung, auf die zugegriffen werden soll.
     */
    public CancelParticipantsGui(Frame owner, SystemApplication application) {
        super(owner, ((ApplicationGui) owner).getMessages().getString("cancelParticipants"), true);
        this.application = application;
        this.messages = ((ApplicationGui) owner).getMessages();
        setLayout(new BorderLayout());
        setSize(400, 300);
        setLocationRelativeTo(owner);
        addComponents();
    }

    /**
     * Fügt GUI-Komponenten zum Dialog hinzu.
     */
    private void addComponents() {
        label = new JLabel(messages.getString("cancelParticipantsLabel"));
        participantsTextArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(participantsTextArea);

        cancelButton = new JButton(messages.getString("cancelParticipants"));
        cancelButton.addActionListener(_ -> cancelParticipants());

        add(label, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(cancelButton, BorderLayout.SOUTH);
    }

    /**
     * Storniert die eingegebenen Teilnehmer.
     */
    private void cancelParticipants() {
        String[] participants = participantsTextArea.getText().split("\n");
        ParticipantCancellation participantCancellation = new ParticipantCancellation(application);
        boolean success = participantCancellation.removeParticipants(participants);

        if (success) {
            JOptionPane.showMessageDialog(this, messages.getString("participantsCancelled"));
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, messages.getString("participantsNotFound"));
            dispose();
        }
    }

    /**
     * Aktualisiert die Texte der GUI-Komponenten basierend auf der aktuellen Spracheinstellung.
     */
    public void updateTexts() {
        messages = ((ApplicationGui) getOwner()).getMessages();
        setTitle(messages.getString("cancelParticipants"));
        label.setText(messages.getString("cancelParticipantsLabel"));
        cancelButton.setText(messages.getString("cancelParticipants"));
    }
}
