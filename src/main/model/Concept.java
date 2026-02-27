package model;

import java.util.ArrayList;
import org.json.JSONObject;
import org.json.JSONArray;

// Represents a concept (topic or subtopic) with a name, confidence level,
// and links to prerequisite concepts
public class Concept {
    private String name;
    private int confidence; // scale of 1-5
    private ArrayList<Concept> prerequisites;

    // EFFECTS: constructs a concept with given name and confidence level (1-5);
    // initializes empty list of prerequisites
    public Concept(String name, int confidence) {
        this.name = name;
        this.confidence = confidence;
        this.prerequisites = new ArrayList<>();
    }

    // EFFECTS: returns the name of this concept
    public String getName() {
        return name;
    }

    // EFFECTS: returns the confidence level of this concept
    public int getConfidence() {
        return confidence;
    }

    // REQUIRES: confidence is between 1 and 5 inclusive
    // MODIFIES: this
    // EFFECTS: sets the confidence level of this concept
    public void setConfidence(int confidence) {
        this.confidence = confidence;
    }

    // MODIFIES: this
    // EFFECTS: adds prereq to the list of prerequisites for this concept
    public void addPrerequisite(Concept prereq) {
        prerequisites.add(prereq);
    }

    // EFFECTS: returns the list of prerequisite concepts
    public ArrayList<Concept> getPrerequisites() {
        return prerequisites;
    }

    // EFFECTS: returns true if confidence is less than 3, false otherwise
    public boolean isLowConfidence() {
        return confidence < 3;
    }

    // EFFECTS: returns true if confidence is greater than or equal to 3, false
    // otherwise
    public boolean isHighConfidence() {
        return confidence >= 3;
    }

    // EFFECTS: returns this concept as a JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("confidence", confidence);
        json.put("prerequisites", prerequisitesToJson());
        return json;
    }

    // EFFECTS: returns prerequisites as a JSON array of names
    public JSONArray prerequisitesToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Concept prereq : prerequisites) {
            jsonArray.put(prereq.getName());
        }
        return jsonArray;
    }
}