package ui;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Concept;

import javax.swing.*;
import java.awt.*;

// Left panel displays a scrollable list of all concepts in the concept map
// List structure based on ListDemo: https://docs.oracle.com/javase/tutorial/uiswing/examples/components/index.html

@ExcludeFromJacocoGeneratedReport
public class ConceptListPanel extends JPanel {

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
    // EFFECTS: clears and repopulates the list from the current concept map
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
