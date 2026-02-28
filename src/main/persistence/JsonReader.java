package persistence;

import model.Concept;
import model.ConceptMap;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

// Represents a reader that reads concept map from JSON data stored in file
// Based on JsonSerializationDemo: https://github.students.cs.ubc.ca/CPSC210-2025W-T2/JsonSerializationDemo
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads concept map from file and returns it;
    // throws IOException if an error occurs reading data from file
    public ConceptMap read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseConceptMap(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses concept map from JSON object and returns it
    private ConceptMap parseConceptMap(JSONObject jsonObject) {
        ConceptMap cm = new ConceptMap();
        addConcepts(cm, jsonObject);
        linkPrerequisites(cm, jsonObject);
        return cm;
    }

    // MODIFIES: cm
    // EFFECTS: parses concepts from JSON object and adds them to concept map
    private void addConcepts(ConceptMap cm, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("concepts");
        for (Object json : jsonArray) {
            JSONObject nextConcept = (JSONObject) json;
            addConcept(cm, nextConcept);
        }
    }

    // MODIFIES: cm
    // EFFECTS: parses concept from JSON object and adds it to concept map
    private void addConcept(ConceptMap cm, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        int confidence = jsonObject.getInt("confidence");
        Concept concept = new Concept(name, confidence);
        cm.addConcept(concept);
    }

    // MODIFIES: cm
    // EFFECTS: links prerequisites for all concepts based on JSON data
    private void linkPrerequisites(ConceptMap cm, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("concepts");
        for (Object json : jsonArray) {
            JSONObject nextConcept = (JSONObject) json;
            String conceptName = nextConcept.getString("name");
            JSONArray prereqs = nextConcept.getJSONArray("prerequisites");

            for (Object prereqName : prereqs) {
                cm.linkConcepts(conceptName, (String) prereqName);
            }
        }
    }
}