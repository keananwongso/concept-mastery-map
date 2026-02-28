package model;

import static org.junit.Assert.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class TestConceptMap {
    private ConceptMap map;
    private Concept derivatives;
    private Concept limits;
    private Concept functions;

    @BeforeEach
    public void setup() {
        map = new ConceptMap();
        derivatives = new Concept("Derivatives", 2);
        limits = new Concept("Limits", 4);
        functions = new Concept("Functions", 5);
    }

    @Test
    public void testConstructor() {
        assertEquals(0, map.getNumberOfConcepts());
        assertEquals(0, map.getAllConcepts().size());
    }

    @Test
    public void testAddConceptSingle() {
        map.addConcept(derivatives);
        assertEquals(1, map.getNumberOfConcepts());
        assertTrue(map.getAllConcepts().contains(derivatives));
    }

    @Test
    public void testAddConceptMultiple() {
        map.addConcept(derivatives);
        map.addConcept(limits);
        map.addConcept(functions);
        assertEquals(3, map.getNumberOfConcepts());
        assertTrue(map.getAllConcepts().contains(derivatives));
        assertTrue(map.getAllConcepts().contains(limits));
        assertTrue(map.getAllConcepts().contains(functions));
    }

    @Test
    public void testRemoveConcept() {
        map.addConcept(derivatives);
        map.addConcept(limits);
        assertEquals(2, map.getNumberOfConcepts());

        map.removeConcept("Derivatives");
        assertEquals(1, map.getNumberOfConcepts());
        assertFalse(map.getAllConcepts().contains(derivatives));
        assertTrue(map.getAllConcepts().contains(limits));
    }

    @Test
    public void testRemoveConceptNotFound() {
        map.addConcept(derivatives);
        assertEquals(1, map.getNumberOfConcepts());

        map.removeConcept("NonExistent");
        assertEquals(1, map.getNumberOfConcepts());
        assertTrue(map.getAllConcepts().contains(derivatives));
    }

    @Test
    public void testRemoveConceptFromEmpty() {
        map.removeConcept("Derivatives");
        assertEquals(0, map.getNumberOfConcepts());
    }

    @Test
    public void testGetAllConceptsEmpty() {
        assertEquals(0, map.getAllConcepts().size());
    }

    @Test
    public void testGetAllConceptsNonEmpty() {
        map.addConcept(derivatives);
        map.addConcept(limits);
        assertEquals(2, map.getAllConcepts().size());
    }

    @Test
    public void testFindConceptByNameExists() {
        map.addConcept(limits);

        Concept found = map.findConceptByName("Limits");
        assertEquals("Limits", found.getName());
        assertEquals(4, found.getConfidence());
    }

    @Test
    public void testFindConceptByNameNotFound() {
        map.addConcept(derivatives);

        Concept found = map.findConceptByName("NonExistent");
        assertNull(found);
    }

    @Test
    public void testGetLowConfidenceConceptsNone() {
        map.addConcept(limits); // confidence 4
        map.addConcept(functions); // confidence 5

        assertEquals(0, map.getLowConfidenceConcepts().size());
    }

    @Test
    public void testGetLowConfidenceConceptsSome() {
        map.addConcept(derivatives); // confidence 2 (low)
        map.addConcept(limits); // confidence 4 (high)
        map.addConcept(functions); // confidence 5 (high)

        assertEquals(1, map.getLowConfidenceConcepts().size());
        assertTrue(map.getLowConfidenceConcepts().contains(derivatives));
    }

    @Test
    public void testGetLowConfidenceConceptsAll() {
        Concept concept1 = new Concept("Topic1", 1);
        Concept concept2 = new Concept("Topic2", 2);

        map.addConcept(concept1);
        map.addConcept(concept2);

        assertEquals(2, map.getLowConfidenceConcepts().size());
        assertTrue(map.getLowConfidenceConcepts().contains(concept1));
        assertTrue(map.getLowConfidenceConcepts().contains(concept2));
    }

    @Test
    public void testGetLowConfidenceConceptsBoundary() {
        Concept lowConcept = new Concept("Low", 2);
        Concept boundaryConcept = new Concept("Boundary", 3);

        map.addConcept(lowConcept);
        map.addConcept(boundaryConcept);

        assertEquals(1, map.getLowConfidenceConcepts().size());
        assertTrue(map.getLowConfidenceConcepts().contains(lowConcept));
        assertFalse(map.getLowConfidenceConcepts().contains(boundaryConcept));
    }

    @Test
    public void testLinkConcepts() {
        map.addConcept(derivatives);
        map.addConcept(limits);

        map.linkConcepts("Derivatives", "Limits");

        assertEquals(1, derivatives.getPrerequisites().size());
        assertTrue(derivatives.getPrerequisites().contains(limits));
    }

    @Test
    public void testLinkConceptsMultiplePrerequisites() {
        map.addConcept(derivatives);
        map.addConcept(limits);
        map.addConcept(functions);

        map.linkConcepts("Derivatives", "Limits");
        map.linkConcepts("Derivatives", "Functions");

        assertEquals(2, derivatives.getPrerequisites().size());
        assertTrue(derivatives.getPrerequisites().contains(limits));
        assertTrue(derivatives.getPrerequisites().contains(functions));
    }

    @Test
    public void testLinkConceptsConceptNotFound() {
        map.addConcept(limits);

        map.linkConcepts("NonExistent", "Limits");

        assertEquals(0, limits.getPrerequisites().size());
    }

    @Test
    public void testLinkConceptsPrereqNotFound() {
        map.addConcept(derivatives);

        map.linkConcepts("Derivatives", "NonExistent");

        assertEquals(0, derivatives.getPrerequisites().size());
    }

    @Test
    public void testLinkConceptsBothNotFound() {
        map.linkConcepts("NonExistent1", "NonExistent2");
        assertEquals(0, map.getNumberOfConcepts());
    }
}
