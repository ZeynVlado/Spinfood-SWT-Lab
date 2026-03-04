package view;

import model.Criteria;

import javax.swing.*;

/**
 * Die GUI-Klasse zur Konfiguration der Kriterien für die Spinfood-Anwendung.
 * Diese Klasse ermöglicht es dem Benutzer, die Reihenfolge der Kriterien festzulegen und die Nachfolgerkriterien auszuwählen.
 */
public class CriteriaGui extends JDialog {

    /**
     * Die Haupt-GUI-Anwendung.
     */
    private final ApplicationGui source;
    /**
     * Das Modell für die Kriterienliste.
     */
    private final DefaultListModel<String> criteriaModel;
    /**
     * Die Liste der Kriterien.
     */
    private JList<String> criteriaList;
    /**
     * Die Kontrollkästchen für die Nachfolgerkriterien.
     */
    private JCheckBox zeroSuccessorsCheckbox;
    /**
     * Die Kontrollkästchen für die Nachfolgerkriterien.
     */
    private JCheckBox restSuccessorsCheckbox;
    /**
     * Die gespeicherte Kriterien reihenfolge.
     */
    private String[] savedCriteriaOrder = {"MINIMIZE_AGE_DIFFERENCE", "MINIMIZE_SEX_DIVERSITY", "MINIMIZE_PREFERENCE_DEVIATION"};
    /**
     * Die gespeicherten Nachfolgerkriterien.
     */
    private Criteria savedSuccessorCriteria = Criteria.ZERO_SUCCESSORS;
    /**
     * Die Schaltflächen zum Verschieben der Kriterien.
     */
    private JButton moveUpButton;
    /**
     * Die Schaltflächen zum Verschieben der Kriterien.
     */
    private JButton moveDownButton;
    /**
     * Die Schaltfläche zum Speichern der Einstellungen.
     */
    private JButton saveButton;
    /**
     * Das Label für die Kriterien.
     */
    private JLabel criteriaLabel;

    /**
     * Konstruktor für die Configurations-GUI.
     *
     * @param source Die Haupt-GUI-Anwendung.
     */
    public CriteriaGui(ApplicationGui source) {
        this.source = source;
        setTitle("Configure Criteria");
        setSize(500, 400);
        setLocationRelativeTo(source);
        setModal(true);
        setLayout(null);
        criteriaModel = new DefaultListModel<>();
        addGuiComponents();
        loadSettings();
    }

    /**
     * Fügt die GUI-Komponenten hinzu.
     */
    private void addGuiComponents() {
        addCriteriaList();
        addMoveButtons();
        addCheckboxes();
        addSaveButton();
    }

    /**
     * Fügt die Liste der Kriterien hinzu.
     */
    private void addCriteriaList() {
        criteriaModel.addElement("MINIMIZE_AGE_DIFFERENCE");
        criteriaModel.addElement("MINIMIZE_SEX_DIVERSITY");
        criteriaModel.addElement("MINIMIZE_PREFERENCE_DEVIATION");
        criteriaList = new JList<>(criteriaModel);

        criteriaLabel = new JLabel("Criteria");
        criteriaLabel.setBounds(50, 20, 250, 20);
        add(criteriaLabel);

        JScrollPane criteriaScrollPane = new JScrollPane(criteriaList);
        criteriaScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        criteriaScrollPane.setBounds(50, 50, 250, 200);
        add(criteriaScrollPane);
    }

    /**
     * Fügt die Schaltflächen zum Verschieben der Kriterien hinzu.
     */
    private void addMoveButtons() {
        moveUpButton = new JButton("Move Up");
        moveUpButton.setBounds(320, 50, 120, 30);
        moveUpButton.addActionListener(_ -> moveUp());
        add(moveUpButton);

        moveDownButton = new JButton("Move Down");
        moveDownButton.setBounds(320, 90, 120, 30);
        moveDownButton.addActionListener(_ -> moveDown());
        add(moveDownButton);
    }

    /**
     * Fügt die Kontrollkästchen für die Nachfolgerkriterien hinzu.
     */
    private void addCheckboxes() {
        ButtonGroup group = new ButtonGroup();

        zeroSuccessorsCheckbox = new JCheckBox("ZERO_SUCCESSORS");
        zeroSuccessorsCheckbox.setBounds(50, 270, 200, 20);
        group.add(zeroSuccessorsCheckbox);

        restSuccessorsCheckbox = new JCheckBox("REST_SUCCESSORS");
        restSuccessorsCheckbox.setBounds(50, 300, 200, 20);
        group.add(restSuccessorsCheckbox);

        add(zeroSuccessorsCheckbox);
        add(restSuccessorsCheckbox);
    }

    /**
     * Fügt die Speichern-Schaltfläche hinzu.
     */
    private void addSaveButton() {
        saveButton = new JButton("Save");
        saveButton.setBounds(360, 320, 100, 30);
        saveButton.addActionListener(_ -> {
            applySettings();
            setVisible(false);
        });
        add(saveButton);
    }

    /**
     * Verschiebt das ausgewählte Kriterium in der Liste nach oben.
     */
    private void moveUp() {
        int index = criteriaList.getSelectedIndex();
        if (index > 0) {
            String item = criteriaModel.remove(index);
            criteriaModel.add(index - 1, item);
            criteriaList.setSelectedIndex(index - 1);
        }
    }

    /**
     * Verschiebt das ausgewählte Kriterium in der Liste nach unten.
     */
    private void moveDown() {
        int index = criteriaList.getSelectedIndex();
        if (index < criteriaModel.size() - 1) {
            String item = criteriaModel.remove(index);
            criteriaModel.add(index + 1, item);
            criteriaList.setSelectedIndex(index + 1);
        }
    }

    /**
     * Wendet die aktuellen Einstellungen an und speichert sie.
     */
    private void applySettings() {
        savedCriteriaOrder = new String[criteriaModel.size()];
        criteriaModel.copyInto(savedCriteriaOrder);

        if (zeroSuccessorsCheckbox.isSelected()) {
            savedSuccessorCriteria = Criteria.ZERO_SUCCESSORS;
        } else if (restSuccessorsCheckbox.isSelected()) {
            savedSuccessorCriteria = Criteria.REST_SUCCESSORS;
        }

        source.getApplication().setFirstCriteria(convertCriteria(savedCriteriaOrder[0]));
        source.getApplication().setSecondCriteria(convertCriteria(savedCriteriaOrder[1]));
        source.getApplication().setThirdCriteria(convertCriteria(savedCriteriaOrder[2]));
        source.getApplication().setSuccessorCriteria(savedSuccessorCriteria);
    }

    /**
     * Lädt die gespeicherten Einstellungen.
     */
    private void loadSettings() {
        criteriaModel.clear();
        for (String criteria : savedCriteriaOrder) {
            criteriaModel.addElement(criteria);
        }

        zeroSuccessorsCheckbox.setSelected(savedSuccessorCriteria == Criteria.ZERO_SUCCESSORS);
        restSuccessorsCheckbox.setSelected(savedSuccessorCriteria == Criteria.REST_SUCCESSORS);
    }

    /**
     * Konvertiert einen Kriterien-String in ein Criteria-Objekt.
     *
     * @param criteria Der Kriterien-String.
     * @return Das entsprechende Criteria-Objekt.
     */
    private Criteria convertCriteria(String criteria) {
        return switch (criteria) {
            case "MINIMIZE_AGE_DIFFERENCE" -> Criteria.MINIMIZE_AGE_DIFFERENCE;
            case "MINIMIZE_SEX_DIVERSITY" -> Criteria.MINIMIZE_SEX_DIVERSITY;
            case "MINIMIZE_PREFERENCE_DEVIATION" -> Criteria.MINIMIZE_PREFERENCE_DEVIATION;
            default -> null;
        };
    }

    /**
     * Aktualisiert die Texte der GUI-Komponenten basierend auf der aktuellen Spracheinstellung.
     */
    public void updateTexts() {
        setTitle(source.getMessages().getString("configureCriteriaTitle"));
        criteriaLabel.setText(source.getMessages().getString("criteria"));
        moveUpButton.setText(source.getMessages().getString("moveUp"));
        moveDownButton.setText(source.getMessages().getString("moveDown"));
        saveButton.setText(source.getMessages().getString("save"));
        zeroSuccessorsCheckbox.setText(source.getMessages().getString("zeroSuccessors"));
        restSuccessorsCheckbox.setText(source.getMessages().getString("restSuccessors"));
    }
}
