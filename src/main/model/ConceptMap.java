package model;

import java.util.ArrayList;
import org.json.JSONObject;
import org.json.JSONArray;

// Represents a collection of concepts forming a learning progression map
public class ConceptMap {
    private ArrayList<Concept> concepts;

    // EFFECTS: constructs an empty concept map
    public ConceptMap() {
        this.concepts = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: adds the given concept to the map
    public void addConcept(Concept concept) {
        concepts.add(concept);
        EventLog.getInstance().logEvent(new Event("Concept added: " + concept.getName()));
    }

    // MODIFIES: this
    // EFFECTS: removes the concept with the given name from the map
    public void removeConcept(String name) {
        Concept toRemove = findConceptByName(name);
        if (toRemove != null) {
            concepts.remove(toRemove);
            EventLog.getInstance().logEvent(new Event("Concept removed: " + name));
        }
    }

    // EFFECTS: returns the list of all concepts in the map
    public ArrayList<Concept> getAllConcepts() {
        return concepts;
    }

    // EFFECTS: returns the concept with the given name, or null if not found
    public Concept findConceptByName(String name) {
        for (Concept c : concepts) {
            if (c.getName().equals(name)) {
                return c;
            }
        }
        return null;
    }

    // EFFECTS: returns a list of all concepts with confidence less than 3
    public ArrayList<Concept> getLowConfidenceConcepts() {
        ArrayList<Concept> lowConfConcepts = new ArrayList<>();
        for (Concept c : concepts) {
            if (c.isLowConfidence()) {
                lowConfConcepts.add(c);
            }
        }
        return lowConfConcepts;
    }

    // MODIFIES: this
    // EFFECTS: finds the concept with conceptName and the concept with prereqName,
    // then adds prereqName as a prerequisite to conceptName;
    // if either concept is not found, does nothing
    public void linkConcepts(String conceptName, String prereqName) {
        Concept concept = findConceptByName(conceptName);
        Concept prereq = findConceptByName(prereqName);

        if (concept != null && prereq != null) {
            concept.addPrerequisite(prereq);
            EventLog.getInstance().logEvent(new Event("Linked " + conceptName + " to prerequisite " + prereqName));
        }
    }

    // EFFECTS: returns the number of concepts in the map
    public int getNumberOfConcepts() {
        return concepts.size();
    }

    // EFFECTS: returns this concept map as a JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("concepts", conceptsToJson());
        return json;
    }

    // EFFECTS: returns concepts in this map as a JSON array
    private JSONArray conceptsToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Concept c : concepts) {
            jsonArray.put(c.toJson());
        }
        return jsonArray;
    }
}