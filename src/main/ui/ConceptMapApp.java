package ui;

import model.Concept;
import model.ConceptMap;
import model.Event;
import model.EventLog;

import java.util.Scanner;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import persistence.JsonReader;
import persistence.JsonWriter;
import java.io.FileNotFoundException;
import java.io.IOException;

@ExcludeFromJacocoGeneratedReport
// Console-based user interface for the Concept Mastery Map application
public class ConceptMapApp {
    private ConceptMap conceptMap;
    private Scanner input;
    private static final String JSON_STORE = "./data/conceptmap.json";
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: runs the concept map application
    public ConceptMapApp() {
        conceptMap = new ConceptMap();
        input = new Scanner(System.in);
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        runApp();
    }

    // MODIFIES: this
    // EFFECTS: processes user commands
    private void runApp() {
        boolean keepGoing = true;

        while (keepGoing) {
            displayMenu();
            String command = input.nextLine().toLowerCase();

            if (command.equals("q")) {
                keepGoing = false;
            } else {
                processCommand(command);
            }
        }

        printLog();
        System.out.println("\nGoodbye!");
    }

    // EFFECTS: displays menu of options to user
    private void displayMenu() {
        System.out.println("\nSelect from:");
        System.out.println("a -> add concept");
        System.out.println("v -> view all concepts");
        System.out.println("p -> view concept prerequisites");
        System.out.println("u -> update confidence");
        System.out.println("l -> link concepts");
        System.out.println("s -> show low confidence concepts");
        System.out.println("save -> save concept map to file");
        System.out.println("load -> load concept map from file");
        System.out.println("q -> quit");
    }

    // MODIFIES: this
    // EFFECTS: processes user command
    private void processCommand(String command) {
        if (command.equals("a")) {
            addConcept();
        } else if (command.equals("v")) {
            viewConcepts();
        } else if (command.equals("p")) {
            viewPrerequisites();
        } else if (command.equals("u")) {
            updateConfidence();
        } else if (command.equals("l")) {
            linkConcepts();
        } else if (command.equals("s")) {
            showLowConfidence();
        } else if (command.equals("save")) {
            saveConceptMap();
        } else if (command.equals("load")) {
            loadConceptMap();
        } else {
            System.out.println("Invalid selection.");
        }
    }

    // MODIFIES: this
    // EFFECTS: prompts user for concept details and adds it to the map
    private void addConcept() {
        System.out.print("Enter concept name: ");
        String name = input.nextLine();

        System.out.print("Enter confidence level (1-5): ");
        int confidence = Integer.parseInt(input.nextLine());

        Concept concept = new Concept(name, confidence);
        conceptMap.addConcept(concept);

        System.out.println("Concept added!");
    }

    // EFFECTS: displays all concepts in the map
    private void viewConcepts() {
        if (conceptMap.getNumberOfConcepts() == 0) {
            System.out.println("No concepts in your map yet.");
        } else {
            System.out.println("Your concepts:");
            for (Concept c : conceptMap.getAllConcepts()) {
                System.out.println("- " + c.getName() + " (confidence: " + c.getConfidence() + ")");
            }
        }
    }

    // EFFECTS: displays a concept and its prerequisites
    private void viewPrerequisites() {
        System.out.print("Enter concept name: ");
        String name = input.nextLine();

        Concept concept = conceptMap.findConceptByName(name);
        if (concept == null) {
            System.out.println("Concept not found.");
        } else {
            System.out.println("\n" + concept.getName() + " (confidence: " + concept.getConfidence() + ")");

            if (concept.getPrerequisites().isEmpty()) {
                System.out.println("No prerequisites");
            } else {
                System.out.println("Prerequisites:");
                for (Concept prereq : concept.getPrerequisites()) {
                    System.out.println("- " + prereq.getName() + " (confidence: " + prereq.getConfidence() + ")");
                }
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: updates the confidence level of a concept
    private void updateConfidence() {
        System.out.print("Enter concept name: ");
        String name = input.nextLine();

        Concept concept = conceptMap.findConceptByName(name);
        if (concept == null) {
            System.out.println("Concept not found.");
        } else {
            System.out.print("Enter new confidence level (1-5): ");
            int confidence = Integer.parseInt(input.nextLine());
            concept.setConfidence(confidence);
            System.out.println("Confidence updated!");
        }
    }

    // MODIFIES: this
    // EFFECTS: links two concepts together
    private void linkConcepts() {
        System.out.print("Enter concept name: ");
        String conceptName = input.nextLine();

        System.out.print("Enter prerequisite name: ");
        String prereqName = input.nextLine();

        conceptMap.linkConcepts(conceptName, prereqName);
        System.out.println("Concepts linked!");
    }

    // EFFECTS: displays all low confidence concepts
    private void showLowConfidence() {
        if (conceptMap.getLowConfidenceConcepts().isEmpty()) {
            System.out.println("No low confidence concepts!");
        } else {
            System.out.println("\nLow confidence concepts:");
            for (Concept c : conceptMap.getLowConfidenceConcepts()) {
                System.out.println("- " + c.getName() + " (confidence: " + c.getConfidence() + ")");
            }
        }
    }

    // EFFECTS: saves the concept map to file
    private void saveConceptMap() {
        try {
            jsonWriter.open();
            jsonWriter.write(conceptMap);
            jsonWriter.close();
            System.out.println("Saved concept map to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads concept map from file
    private void loadConceptMap() {
        try {
            conceptMap = jsonReader.read();
            System.out.println("Loaded concept map from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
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
