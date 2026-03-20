package ui;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.ConceptMap;
import persistence.JsonReader;
import persistence.JsonWriter;

import javax.swing.*;
import java.awt.*;

// Main JFrame for the Concept Mastery Map GUI application
@ExcludeFromJacocoGeneratedReport
public class ConceptMapUI extends JFrame {

    private static final String JSON_STORE = "./data/conceptmap.json";
    private static final int WIDTH = 1100;
    private static final int HEIGHT = 700;

    private ConceptMap conceptMap;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: constructs and displays the Concept Mastery Map GUI
    public ConceptMapUI() {
        super("Concept Mastery Map");
        conceptMap = new ConceptMap();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        initializeFrame();
        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: configures the main JFrame properties and layout
    private void initializeFrame() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(WIDTH, HEIGHT);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
    }

    // EFFECTS: returns the current concept map
    public ConceptMap getConceptMap() {
        return conceptMap;
    }
}
