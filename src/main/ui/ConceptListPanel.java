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
        buttonPanel.add(addButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    // EFFECTS: handles button click events based on the action command
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("Add Concept")) {
            handleAddConcept();
        }
    }

    // MODIFIES: parent's concept map
    // EFFECTS: prompts user for a concept name and confidence level,
    //          then adds the new concept to the concept map and refreshes the display
    private void handleAddConcept() {
        String name = JOptionPane.showInputDialog(parent, "Enter concept name:");
        if (name == null || name.trim().isEmpty()) {
            return;
        }
        String[] levels = {"1", "2", "3", "4", "5"};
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

    // MODIFIES: this
    // EFFECTS: clears and refill the list from the current concept map
    public void refresh() {
        listModel.clear();
        for (Concept c : parent.getConceptMap().getAllConcepts()) {
            listModel.addElement(c.getName());
        }
    }

    // EFFECTS: returns the currently selected concept name, or null if none selected
    public String getSelectedConcept() {
        return conceptList.getSelectedValue();
    }
}
