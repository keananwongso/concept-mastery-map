package persistence;

import model.Concept;
import model.ConceptMap;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.io.FileNotFoundException;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;

@ExcludeFromJacocoGeneratedReport
public class JsonWriterTest {

    @Test
    public void testWriterInvalidFile() {
        try {
            ConceptMap cm = new ConceptMap();
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (FileNotFoundException e) {
            // expected
        }
    }

    @Test
    public void testWriterEmptyConceptMap() {
        try {
            ConceptMap cm = new ConceptMap();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyConceptMap.json");
            writer.open();
            writer.write(cm);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyConceptMap.json");
            cm = reader.read();
            assertEquals(0, cm.getNumberOfConcepts());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    public void testWriterGeneralConceptMap() {
        try {
            ConceptMap cm = new ConceptMap();
            cm.addConcept(new Concept("Derivatives", 2));
            cm.addConcept(new Concept("Limits", 4));
            cm.addConcept(new Concept("Functions", 5));
            cm.linkConcepts("Derivatives", "Limits");
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralConceptMap.json");
            writer.open();
            writer.write(cm);
            writer.close();
            assertWriterGeneralConceptMap();
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    private void assertWriterGeneralConceptMap() throws IOException {
        JsonReader reader = new JsonReader("./data/testWriterGeneralConceptMap.json");
        ConceptMap cm = reader.read();
        assertEquals(3, cm.getNumberOfConcepts());
        Concept loadedDerivatives = cm.findConceptByName("Derivatives");
        assertNotNull(loadedDerivatives);
        assertEquals(2, loadedDerivatives.getConfidence());
        assertEquals(1, loadedDerivatives.getPrerequisites().size());
        Concept loadedLimits = cm.findConceptByName("Limits");
        assertNotNull(loadedLimits);
        assertEquals(4, loadedLimits.getConfidence());
    }
}