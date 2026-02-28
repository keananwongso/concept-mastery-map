package persistence;

import model.Concept;
import model.ConceptMap;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;

@ExcludeFromJacocoGeneratedReport
public class JsonReaderTest {

    @Test
    public void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            ConceptMap cm = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
        }
    }

    @Test
    public void testReaderEmptyConceptMap() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyConceptMap.json");
        try {
            ConceptMap cm = reader.read();
            assertEquals(0, cm.getNumberOfConcepts());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    public void testReaderGeneralConceptMap() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralConceptMap.json");
        try {
            ConceptMap cm = reader.read();
            assertEquals(3, cm.getNumberOfConcepts());
            
            Concept derivatives = cm.findConceptByName("Derivatives");
            assertNotNull(derivatives);
            assertEquals(2, derivatives.getConfidence());
            assertEquals(1, derivatives.getPrerequisites().size());
            assertEquals("Limits", derivatives.getPrerequisites().get(0).getName());
            
            Concept limits = cm.findConceptByName("Limits");
            assertNotNull(limits);
            assertEquals(4, limits.getConfidence());
            assertEquals(0, limits.getPrerequisites().size());
            
            Concept functions = cm.findConceptByName("Functions");
            assertNotNull(functions);
            assertEquals(5, functions.getConfidence());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}