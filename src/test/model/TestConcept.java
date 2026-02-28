package model;

import static org.junit.Assert.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class TestConcept {
    private Concept testConcept;
    private Concept prereq1;
    private Concept prereq2;

    @BeforeEach
    public void setup() {
        testConcept = new Concept("Derivatives", 3);
        prereq1 = new Concept("Limits", 4);
        prereq2 = new Concept("Functions", 5);
    }

    @Test
    public void testConstructor() {
        assertEquals("Derivatives", testConcept.getName());
        assertEquals(3, testConcept.getConfidence());
        assertEquals(0, testConcept.getPrerequisites().size());
    }

    @Test
    public void testSetConfidenceLow() {
        testConcept.setConfidence(1);
        assertEquals(1, testConcept.getConfidence());
    }

    @Test
    public void testSetConfidenceHigh() {
        testConcept.setConfidence(5);
        assertEquals(5, testConcept.getConfidence());
    }

    @Test
    public void testSetConfidenceMid() {
        testConcept.setConfidence(3);
        assertEquals(3, testConcept.getConfidence());
    }

    @Test
    public void testAddPrerequisiteSingle() {
        testConcept.addPrerequisite(prereq1);
        assertEquals(1, testConcept.getPrerequisites().size());
        assertTrue(testConcept.getPrerequisites().contains(prereq1));
    }

    @Test
    public void testAddPrerequisiteMultiple() {
        testConcept.addPrerequisite(prereq1);
        testConcept.addPrerequisite(prereq2);
        assertEquals(2, testConcept.getPrerequisites().size());
        assertTrue(testConcept.getPrerequisites().contains(prereq1));
        assertTrue(testConcept.getPrerequisites().contains(prereq2));
    }

    @Test
    public void testGetPrerequisitesEmpty() {
        assertEquals(0, testConcept.getPrerequisites().size());
    }

    @Test
    public void testGetPrerequisitesNonEmpty() {
        testConcept.addPrerequisite(prereq1);
        testConcept.addPrerequisite(prereq2);
        assertEquals(2, testConcept.getPrerequisites().size());
    }

    @Test
    public void testIsLowConfidenceTrue() {
        Concept lowConcept = new Concept("Hard Topic", 2);
        assertTrue(lowConcept.isLowConfidence());
    }

    @Test
    public void testIsLowConfidenceFalse() {
        Concept highConcept = new Concept("Easy Topic", 3);
        assertFalse(highConcept.isLowConfidence());
    }

    @Test
    public void testIsLowConfidenceBoundary() {
        Concept boundaryConcept = new Concept("Boundary", 3);
        assertFalse(boundaryConcept.isLowConfidence());
    }

    @Test
    public void testIsHighConfidenceTrue() {
        Concept highConcept = new Concept("Easy Topic", 4);
        assertTrue(highConcept.isHighConfidence());
    }

    @Test
    public void testIsHighConfidenceFalse() {
        Concept lowConcept = new Concept("Hard Topic", 2);
        assertFalse(lowConcept.isHighConfidence());
    }

    @Test
    public void testIsHighConfidenceBoundary() {
        Concept boundaryConcept = new Concept("Boundary", 3);
        assertTrue(boundaryConcept.isHighConfidence());
    }
}