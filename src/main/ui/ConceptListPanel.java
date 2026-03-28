package ui;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Concept;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Left panel displays a scrollable list of all concepts in the concept map
// List structure based on ListDemo: https://docs.oracle.com/javase/tutorial/uiswing/examples/components/index.html
// ActionListener pattern based on LabelChanger: https://stackoverflow.com/questions/6578205

@ExcludeFromJacocoGeneratedReport
public class ConceptListPanel extends JPanel implements ActionListener {

    private ConceptMapUI parent;
    private DefaultListModel<String> listModel;
    private JList<String> conceptList;

    // EFFECTS: constructs a concept list panel with a reference to the parent frame
    public ConceptListPanel(ConceptMapUI parent) {
        this.parent = parent;
        setPreferredSize(new Dimension(250, 0));
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Concepts"));
        initializeList();
        initializeButtons();
        refresh();
    }

    // MODIFIES: this
    // EFFECTS: creates the JList and wraps it in a scroll pane
    private void initializeList() {
        listModel = new DefaultListModel<>();
        conceptList = new JList<>(listModel);
        conceptList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(conceptList);
        add(scrollPane, BorderLayout.CENTER);
    }

    // MODIFIES: this
    // EFFECTS: creates and adds the button panel to the south of the panel
    private void initializeButtons() {
        JPanel buttonPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        JButton addButton = new JButton("Add Concept");
        addButton.addActionListener(this);
        JButton linkButton = new JButton("Link Concepts");
        linkButton.addActionListener(this);
        JButton viewPrereqButton = new JButton("View Prerequisites");
        viewPrereqButton.addActionListener(this);
        JButton deleteButton = new JButton("Delete Concept");
        deleteButton.addActionListener(this);
        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(this);
        JButton saveQuitButton = new JButton("Save & Quit");
        saveQuitButton.addActionListener(this);
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(linkButton);
        buttonPanel.add(viewPrereqButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(saveQuitButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    // EFFECTS: handles button click events based on the action command
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("Add Concept")) {
            handleAddConcept();
        } else if (e.getActionCommand().equals("Link Concepts")) {
            handleLinkConcepts();
        } else if (e.getActionCommand().equals("View Prerequisites")) {
            handleViewPrerequisites();
        } else if (e.getActionCommand().equals("Delete Concept")) {
            handleDeleteConcept();
        } else if (e.getActionCommand().equals("Save")) {
            parent.save();
        } else if (e.getActionCommand().equals("Save & Quit")) {
            parent.saveAndQuit();
        }
    }

    // MODIFIES: parent's concept map
    // EFFECTS: prompts user for a concept name and confidence level,
    // then adds the new concept to the concept map and refreshes the display
    private void handleAddConcept() {
        String name = JOptionPane.showInputDialog(parent, "Enter concept name:");
        if (name == null || name.trim().isEmpty()) {
            return;
        }
        String[] levels = { "1", "2", "3", "4", "5" };
        String levelStr = (String) JOptionPane.showInputDialog(parent,
                "Select confidence level (1-5):",
                "Confidence Level", JOptionPane.QUESTION_MESSAGE,
                null, levels, levels[0]);
        if (levelStr == null) {
            return;
        }
        Concept concept = new Concept(name.trim(), Integer.parseInt(levelStr));
        parent.getConceptMap().addConcept(concept);
        parent.refresh();
    }

    // MODIFIES: parent's concept map
    // EFFECTS: removes the selected concept from the concept map and refreshes;
    //          warns the user if no concept is selected;
    //          notes that the concept may still be referenced as a prerequisite elsewhere
    private void handleDeleteConcept() {
        String selected = getSelectedConcept();
        if (selected == null) {
            JOptionPane.showMessageDialog(parent, "Please select a concept from the list first.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(parent,
                "Delete \"" + selected + "\"?\nNote: it may still be referenced as a prerequisite elsewhere.",
                "Delete Concept", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            parent.getConceptMap().removeConcept(selected);
            parent.refresh();
        }
    }

    // MODIFIES: parent's concept map
    // EFFECTS: shows a single dialog with two dropdowns to select a concept and
    //          its prerequisite, then links them in the concept map and refreshes;
    //          does nothing if fewer than 2 concepts exist or user cancels
    private void handleLinkConcepts() {
        if (parent.getConceptMap().getNumberOfConcepts() < 2) {
            JOptionPane.showMessageDialog(parent, "Need at least 2 concepts to link.");
            return;
        }
        JComboBox<String> conceptBox = new JComboBox<>(getConceptNames());
        JComboBox<String> prereqBox = new JComboBox<>(getConceptNames());
        int result = showLinkDialog(conceptBox, prereqBox);
        if (result != JOptionPane.OK_OPTION) {
            return;
        }
        String conceptName = (String) conceptBox.getSelectedItem();
        String prereqName = (String) prereqBox.getSelectedItem();
        if (prereqName.equals(conceptName)) {
            JOptionPane.showMessageDialog(parent, "A concept cannot be its own prerequisite.");
            return;
        }
        parent.getConceptMap().linkConcepts(conceptName, prereqName);
        parent.refresh();
    }

    // EFFECTS: builds and shows the link concepts dialog with two dropdowns;
    //          returns the option the user selected (OK or CANCEL)
    private int showLinkDialog(JComboBox<String> conceptBox, JComboBox<String> prereqBox) {
        JPanel panel = new JPanel(new GridLayout(2, 2, 5, 5));
        panel.add(new JLabel("Concept:"));
        panel.add(conceptBox);
        panel.add(new JLabel("Prerequisite:"));
        panel.add(prereqBox);
        return JOptionPane.showConfirmDialog(parent, panel,
                "Link Concepts", JOptionPane.OK_CANCEL_OPTION);
    }

    // EFFECTS: shows a dialog listing all prerequisites of the selected concept;
    // shows a warning if no concept is selected in the list
    private void handleViewPrerequisites() {
        String selected = getSelectedConcept();
        if (selected == null) {
            JOptionPane.showMessageDialog(parent, "Please select a concept from the list first.");
            return;
        }
        Concept concept = parent.getConceptMap().findConceptByName(selected);
        StringBuilder sb = new StringBuilder();
        sb.append(concept.getName()).append(" (confidence: ").append(concept.getConfidence()).append(")\n\n");
        if (concept.getPrerequisites().isEmpty()) {
            sb.append("No prerequisites.");
        } else {
            sb.append("Prerequisites:\n");
            for (model.Concept prereq : concept.getPrerequisites()) {
                sb.append("- ").append(prereq.getName())
                        .append(" (confidence: ").append(prereq.getConfidence()).append(")\n");
            }
        }
        JOptionPane.showMessageDialog(parent, sb.toString(), "Prerequisites", JOptionPane.INFORMATION_MESSAGE);
    }

    // EFFECTS: returns an array of all concept names in the current concept map
    private String[] getConceptNames() {
        int size = parent.getConceptMap().getNumberOfConcepts();
        String[] names = new String[size];
        for (int i = 0; i < size; i++) {
            names[i] = parent.getConceptMap().getAllConcepts().get(i).getName();
        }
        return names;
    }

    // MODIFIES: this
    // EFFECTS: clears and refill the list from the current concept map
    public void refresh() {
        listModel.clear();
        for (Concept c : parent.getConceptMap().getAllConcepts()) {
            listModel.addElement(c.getName());
        }
    }

    // EFFECTS: returns the currently selected concept name, or null if none
    // selected
    public String getSelectedConcept() {
        return conceptList.getSelectedValue();
    }
}
