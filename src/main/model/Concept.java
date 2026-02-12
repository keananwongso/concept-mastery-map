package model;

import java.util.ArrayList;

// Represents a concept (topic or subtopic) with a name, confidence level,
// and links to prerequisite concepts

public class Concept {
    private String name;
    private int confidence; // scale of 1-5
    private ArrayList<Concept> prerequisites;

    // EFFECTS: constructs a concept with given name and confidence level (1-5);
    // initializes empty list of prerequisites
    public Concept(String name, int confidence) {
        // TODO
    }

    // EFFECTS: returns the name of this concept
    public String getName() {
        return null; // stub
    }

    // EFFECTS: returns the confidence level of this concept
    public int getConfidence() {
        return 0; // stub
    }

    // REQUIRES: confidence is between 1 and 5 inclusive
    // MODIFIES: this
    // EFFECTS: sets the confidence level of this concept
    public void setConfidence(int confidence) {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: adds prereq to the list of prerequisites for this concept
    public void addPrerequisite(Concept prereq) {
        // stub
    }

    // EFFECTS: returns the list of prerequisite concepts
    public ArrayList<Concept> getPrerequisites() {
        return null; // stub
    }

    // EFFECTS: returns true if confidence is less than 3, false otherwise
    public boolean isLowConfidence() {
        return false; // stub
    }

    // EFFECTS: returns true if confidence is greater than or equal to 3, false
    // otherwise
    public boolean isHighConfidence() {
        return false; // stub
    }

}
