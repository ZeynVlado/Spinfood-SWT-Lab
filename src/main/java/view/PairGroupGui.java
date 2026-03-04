package view;

import controller.SystemApplication;
import javax.swing.*;

/**
 * Die Klasse PairGroupGui ermöglicht es dem Benutzer, zwischen der Anzeige von Paaren und Gruppen zu wählen.
 */
public class PairGroupGui extends JDialog {

    /**
     * Die Haupt-GUI-Anwendung.
     */
    private final ApplicationGui source;
    /**
     * Die Systemanwendung.
     */
    private final SystemApplication application;
    /**
     * Die Checkbox für die Paarliste.
     */
    private JCheckBox pairListCheckBox;
    /**
     * Die Checkbox für die Gruppenliste.
     */
    private JCheckBox groupListCheckbox;
    /**
     * Der Speichern-Button.
     */
    private JButton saveButton;

    /**
     * Konstruktor für die PairGroupGui.
     *
     * @param source Die Haupt-GUI-Anwendung.
     */
    public PairGroupGui(ApplicationGui source) {
        this.source = source;
        application = source.getApplication();
        setTitle("Pairs/Groups");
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
        addCheckBoxes();
        addSaveButton();
    }

    /**
     * Fügt die Checkboxen hinzu.
     */
    private void addCheckBoxes() {
        ButtonGroup group = new ButtonGroup();
        pairListCheckBox = new JCheckBox("Pair List");
        pairListCheckBox.setBounds(10, 30, 100, 20);
        groupListCheckbox = new JCheckBox("Group List");
        groupListCheckbox.setBounds(10, 60, 120, 20);

        group.add(pairListCheckBox);
        group.add(groupListCheckbox);
        add(pairListCheckBox);
        add(groupListCheckbox);
    }

    /**
     * Fügt den Speichern-Button hinzu.
     */
    private void addSaveButton() {
        saveButton = new JButton("Save");
        saveButton.setBounds(200, 90, 80, 20);
        saveButton.addActionListener(_ -> applySettings());
        add(saveButton);
    }

    /**
     * Wendet die Einstellungen an.
     */
    private void applySettings() {
        if (groupListCheckbox.isSelected() && !application.isBuildMode()) {
            String errorMessage = source.getMessages().getString("errorBuildPairsFirst");
            JOptionPane.showMessageDialog(this, errorMessage, source.getMessages().getString("errorTitle"), JOptionPane.ERROR_MESSAGE);
            return;
        }
        application.setBuildMode(!pairListCheckBox.isSelected());
        setVisible(false);
    }

    /**
     * Methode, die die Texte der GUI aktualisiert.
     */
    public void updateTexts() {
        setTitle(source.getMessages().getString("pairsGroupsTitle"));
        pairListCheckBox.setText(source.getMessages().getString("pairList"));
        groupListCheckbox.setText(source.getMessages().getString("groupList"));
        saveButton.setText(source.getMessages().getString("save"));
    }
}
