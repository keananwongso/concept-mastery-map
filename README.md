# Concept Mastery Map

![Concept Mastery Map Demo](conceptmasterymap_demo.png)

## Overview


Concept Mastery Map is a Java desktop application that helps users track their understanding of concepts within a subject as part of a learning progression. Each concept represents a topic or subtopic and allows users to record how confident they feel about it. Concepts can be linked to their prerequisites to reflect how topics build on one another, forming a structured map of learning dependencies.

This application is intended for students who want to better understand their strengths and weaknesses when studying. I'm interested in this project because I often find that struggles with later topics are caused by weak understanding of earlier foundational concepts. 

I want to explore how representing learning as a connected progression can help identify root problems and guide more intentional revision.

## User Stories

- As a user, I want to add a concept to my map with a name and confidence level
- As a user, I want to view a list of all concepts in my map
- As a user, I want to update a concept's confidence level
- As a user, I want to link a concept to its prerequisite concepts
- As a user, I want to identify concepts with low confidence so I know what to review
- As a user, I want to view a concept's prerequisites so I can see what topics it builds on
- As a user, I want to be able to save my concept map to file so I can preserve my progress
- As a user, I want to be able to load my concept map from file so I can continue from where I left off

## Instructions for End User

- You can view the panel that displays the concepts that have already been added to the
  concept map by looking at the "Concepts" panel on the left side of the application.
- You can generate the first required action related to the user story "adding multiple
  concepts to a concept map" by clicking the "Add Concept" button in the left panel,
  then entering a name and selecting a confidence level (1-5).
- You can generate the second required action related to the user story "adding multiple
  concepts to a concept map" by selecting a concept from the list and clicking
  "View Prerequisites" to see all prerequisites of that concept.
- You can locate the visual component by looking at the "Concept Graph" panel on the
  right side of the application. Concepts are displayed as colour-coded circles
  (red = low confidence, green = high confidence) arranged hierarchically, with lines
  connecting concepts to their prerequisites.
- You can save the state of my application by closing the application window, then
  clicking "Yes" when prompted to save.
- You can reload the state of my application by launching the application and clicking
  "Yes" when prompted to load your saved concept map.

## Phase 4: Task 2

Sample event log output from a session:

```
Event Log:
Thu Mar 26 17:23:03 PDT 2026
Concept added: algebra

Thu Mar 26 17:23:06 PDT 2026
Concept added: calc

Thu Mar 26 17:23:09 PDT 2026
Concept added: integrals

Thu Mar 26 17:23:13 PDT 2026
Linked calc to prerequisite algebra

Thu Mar 26 17:23:17 PDT 2026
Linked integrals to prerequisite calc

Thu Mar 26 17:23:25 PDT 2026
Concept removed: algebra
```

## Phase 4: Task 3

If I had more time, I would extract a `ConceptMapManager` class to handle the `ConceptMap` and all persistence operations. Currently, both `ConceptMapUI` and `ConceptMapApp` duplicate this logic, each has its own `ConceptMap`, `JsonReader`, and `JsonWriter`. A shared manager class would eliminate this duplication and improve testability. The tradeoff is adding another layer to a small project, but the cleaner separation would be worth it.

I would also reduce the coupling between `ConceptListPanel` and `ConceptMapUI`. Right now, the panel depends directly on its parent frame and calls methods such as `getConceptMap()` and `refresh()`. If I had more time, I would change this so the panel only depends on a small interface with the few methods it actually needs. This would make the panel easier to reuse, easier to test, and would make the overall design cleaner.