package ui;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.ConceptMap;
import model.Event;
import model.EventLog;
import persistence.JsonReader;
import persistence.JsonWriter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.FileNotFoundException;
import java.io.IOException;

// Main JFrame for the Concept Mastery Map GUI application
// WindowAdapter pattern based on AlarmSystem: https://github.students.cs.ubc.ca/CPSC210/AlarmSystem
@ExcludeFromJacocoGeneratedReport
public class ConceptMapUI extends JFrame {

    private static final String JSON_STORE = "./data/conceptmap.json";
    private static final int WIDTH = 1100;
    private static final int HEIGHT = 700;

    private ConceptMap conceptMap;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private ConceptListPanel conceptListPanel;
    private GraphPanel graphPanel;

    // EFFECTS: constructs and displays the Concept Mastery Map GUI
    public ConceptMapUI() {
        super("Concept Mastery Map");
        conceptMap = new ConceptMap();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        promptLoad();
        initializeFrame();
        initializePanels();
        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: configures the main JFrame properties and layout;
    //          adds a window listener to prompt save on close
    private void initializeFrame() {
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(WIDTH, HEIGHT);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                promptSave();
                printLog();
                System.exit(0);
            }
        });
    }

    // MODIFIES: this
    // EFFECTS: prompts user to load concept map from file on startup;
    //          if confirmed, loads from JSON_STORE and updates the concept map
    private void promptLoad() {
        int choice = JOptionPane.showConfirmDialog(null,
                "Would you like to load your saved concept map?",
                "Load Concept Map", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            try {
                conceptMap = jsonReader.read();
                JOptionPane.showMessageDialog(null, "Concept map loaded successfully!");
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Could not load from: " + JSON_STORE);
            }
        }
    }

    // EFFECTS: prompts user to save concept map to file on exit;
    //          if confirmed, writes concept map to JSON_STORE
    private void promptSave() {
        int choice = JOptionPane.showConfirmDialog(this,
                "Would you like to save your concept map?",
                "Save Concept Map", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            save();
        }
    }

    // EFFECTS: saves the concept map to JSON_STORE;
    //          shows a success or error message
    public void save() {
        try {
            jsonWriter.open();
            jsonWriter.write(conceptMap);
            jsonWriter.close();
            JOptionPane.showMessageDialog(this, "Concept map saved successfully!");
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Could not save to: " + JSON_STORE);
        }
    }

    // EFFECTS: saves the concept map, prints the event log, and exits
    public void saveAndQuit() {
        save();
        printLog();
        System.exit(0);
    }

    // MODIFIES: this
    // EFFECTS: creates and adds all panels to the frame
    private void initializePanels() {
        conceptListPanel = new ConceptListPanel(this);
        graphPanel = new GraphPanel(conceptMap);
        add(conceptListPanel, BorderLayout.WEST);
        add(graphPanel, BorderLayout.CENTER);
    }

    // MODIFIES: this
    // EFFECTS: refreshes all panels to reflect current concept map state
    public void refresh() {
        conceptListPanel.refresh();
        graphPanel.refresh();
    }

    // EFFECTS: returns the current concept map
    public ConceptMap getConceptMap() {
        return conceptMap;
    }

    // EFFECTS: prints all events in the event log to the console
    private void printLog() {
        System.out.println("\nEvent Log:");
        for (Event event : EventLog.getInstance()) {
            System.out.println(event);
            System.out.println();
        }
    }
}
