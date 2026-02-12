package model;

import java.util.ArrayList;

// Represents a collection of concepts forming a learning progression map
public class ConceptMap {
    private ArrayList<Concept> concepts;

    // EFFECTS: constructs an empty concept map
    public ConceptMap() {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: adds the given concept to the map
    public void addConcept(Concept concept) {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: removes the concept with the given name from the map
    public void removeConcept(String name) {
        // stub
    }

    // EFFECTS: returns the list of all concepts in the map
    public ArrayList<Concept> getAllConcepts() {
        return null; // stub
    }

    // EFFECTS: returns the concept with the given name, or null if not found
    public Concept findConceptByName(String name) {
        return null; // stub
    }

    // EFFECTS: returns a list of all concepts with confidence less than 3
    public ArrayList<Concept> getLowConfidenceConcepts() {
        return null; // stub
    }

    // MODIFIES: this
    // EFFECTS: finds the concept with conceptName and the concept with prereqName,
    // then adds prereqName as a prerequisite to conceptName;
    // if either concept is not found, does nothing
    public void linkConcepts(String conceptName, String prereqName) {
        // stub
    }

    // EFFECTS: returns the number of concepts in the map
    public int getNumberOfConcepts() {
        return 0; // stub
    }
}
