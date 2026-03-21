package ui;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Concept;
import model.ConceptMap;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;

// Visual panel that draws concepts as a hierarchical node graph
// Prerequisites appear above the concepts that depend on them, connected by lines
// Painting approach based on Oracle Swing custom painting tutorial:
// https://docs.oracle.com/javase/tutorial/uiswing/painting/index.html
@ExcludeFromJacocoGeneratedReport
public class GraphPanel extends JPanel {

    private static final int NODE_RADIUS = 40;
    private static final int PADDING = 80;
    private static final int DEFAULT_WIDTH = 700;
    private static final int DEFAULT_HEIGHT = 500;
    private static final int LABEL_PADDING = 8;
    private static final int LABEL_NAME_OFFSET = 4;
    private static final int LABEL_CONF_OFFSET = 10;
    private static final int FONT_SIZE_LARGE = 14;
    private static final int FONT_SIZE_MEDIUM = 11;
    private static final int FONT_SIZE_SMALL = 10;
    private static final float STROKE_WIDTH = 2f;
    private static final Color BG_COLOR = new Color(240, 240, 240);
    private static final Color COLOR_1 = new Color(200, 50, 50);
    private static final Color COLOR_2 = new Color(220, 130, 50);
    private static final Color COLOR_3 = new Color(210, 200, 50);
    private static final Color COLOR_4 = new Color(100, 200, 100);
    private static final Color COLOR_5 = new Color(50, 180, 80);
    private static final Color EDGE_COLOR = new Color(100, 100, 180);

    private ConceptMap conceptMap;

    // EFFECTS: constructs a graph panel with a reference to the concept map
    public GraphPanel(ConceptMap conceptMap) {
        this.conceptMap = conceptMap;
        setBackground(BG_COLOR);
        setBorder(BorderFactory.createTitledBorder("Concept Graph"));
    }

    // MODIFIES: this
    // EFFECTS: repaints the graph to reflect the current concept map state
    public void refresh() {
        repaint();
    }

    // MODIFIES: this
    // EFFECTS: paints all concept nodes and connecting lines onto the panel
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        ArrayList<Concept> concepts = conceptMap.getAllConcepts();
        if (concepts.isEmpty()) {
            drawEmptyMessage(g2d);
            return;
        }
        HashMap<Concept, Integer> levels = computeLevels(concepts);
        HashMap<Concept, int[]> positions = computePositions(concepts, levels);
        drawEdges(g2d, concepts, positions);
        drawNodes(g2d, concepts, positions);
    }

    // EFFECTS: draws a centred message when there are no concepts in the map
    private void drawEmptyMessage(Graphics2D g2d) {
        g2d.setColor(Color.GRAY);
        g2d.setFont(new Font("SansSerif", Font.ITALIC, FONT_SIZE_LARGE));
        String msg = "No concepts yet. Add one to get started!";
        FontMetrics fm = g2d.getFontMetrics();
        g2d.drawString(msg, (getWidth() - fm.stringWidth(msg)) / 2, getHeight() / 2);
    }

    // EFFECTS: assigns a level (row) to each concept based on its prerequisites;
    //          concepts with no prerequisites are at level 0
    private HashMap<Concept, Integer> computeLevels(ArrayList<Concept> concepts) {
        HashMap<Concept, Integer> levels = new HashMap<>();
        for (Concept c : concepts) {
            if (c.getPrerequisites().isEmpty()) {
                levels.put(c, 0);
            }
        }
        for (Concept c : concepts) {
            assignLevel(c, levels);
        }
        return levels;
    }

    // MODIFIES: levels
    // EFFECTS: assigns a level to c based on the maximum level of its prerequisites;
    //          if c has no prerequisites, it is assigned level 0
    private void assignLevel(Concept c, HashMap<Concept, Integer> levels) {
        if (c.getPrerequisites().isEmpty()) {
            levels.put(c, 0);
            return;
        }
        int maxPrereqLevel = 0;
        for (Concept prereq : c.getPrerequisites()) {
            if (!levels.containsKey(prereq)) {
                assignLevel(prereq, levels);
            }
            maxPrereqLevel = Math.max(maxPrereqLevel, levels.getOrDefault(prereq, 0));
        }
        levels.put(c, maxPrereqLevel + 1);
    }

    // EFFECTS: computes (x, y) positions for each concept based on its level and
    //          its position within that level's row
    private HashMap<Concept, int[]> computePositions(ArrayList<Concept> concepts,
            HashMap<Concept, Integer> levels) {
        HashMap<Concept, int[]> positions = new HashMap<>();
        int maxLevel = 0;
        for (int lv : levels.values()) {
            maxLevel = Math.max(maxLevel, lv);
        }
        int w = getWidth() > 0 ? getWidth() : DEFAULT_WIDTH;
        int h = getHeight() > 0 ? getHeight() : DEFAULT_HEIGHT;
        int rowSpacing = (h - 2 * PADDING) / Math.max(maxLevel, 1);
        for (int lv = 0; lv <= maxLevel; lv++) {
            ArrayList<Concept> row = getConceptsAtLevel(concepts, levels, lv);
            int colSpacing = (w - 2 * PADDING) / Math.max(row.size(), 1);
            for (int i = 0; i < row.size(); i++) {
                int x = PADDING + i * colSpacing + colSpacing / 2;
                int y = PADDING + lv * rowSpacing;
                positions.put(row.get(i), new int[]{x, y});
            }
        }
        return positions;
    }

    // EFFECTS: returns all concepts assigned to the given level
    private ArrayList<Concept> getConceptsAtLevel(ArrayList<Concept> concepts,
            HashMap<Concept, Integer> levels, int level) {
        ArrayList<Concept> row = new ArrayList<>();
        for (Concept c : concepts) {
            if (levels.getOrDefault(c, 0) == level) {
                row.add(c);
            }
        }
        return row;
    }

    // EFFECTS: draws lines between each concept and its prerequisites
    private void drawEdges(Graphics2D g2d, ArrayList<Concept> concepts,
            HashMap<Concept, int[]> positions) {
        g2d.setColor(EDGE_COLOR);
        g2d.setStroke(new BasicStroke(STROKE_WIDTH));
        for (Concept c : concepts) {
            for (Concept prereq : c.getPrerequisites()) {
                if (positions.containsKey(prereq) && positions.containsKey(c)) {
                    g2d.drawLine(positions.get(prereq)[0], positions.get(prereq)[1],
                            positions.get(c)[0], positions.get(c)[1]);
                }
            }
        }
    }

    // EFFECTS: draws all concept nodes onto the panel
    private void drawNodes(Graphics2D g2d, ArrayList<Concept> concepts,
            HashMap<Concept, int[]> positions) {
        for (Concept c : concepts) {
            int[] pos = positions.get(c);
            drawNode(g2d, c, pos[0], pos[1]);
        }
    }

    // EFFECTS: draws a single concept node at (x, y) colour-coded by confidence level
    private void drawNode(Graphics2D g2d, Concept concept, int x, int y) {
        Color nodeColor = getConfidenceColor(concept.getConfidence());
        g2d.setColor(nodeColor);
        g2d.fillOval(x - NODE_RADIUS, y - NODE_RADIUS, NODE_RADIUS * 2, NODE_RADIUS * 2);
        g2d.setColor(Color.DARK_GRAY);
        g2d.setStroke(new BasicStroke(STROKE_WIDTH));
        g2d.drawOval(x - NODE_RADIUS, y - NODE_RADIUS, NODE_RADIUS * 2, NODE_RADIUS * 2);
        drawNodeLabel(g2d, concept, x, y);
    }

    // EFFECTS: draws the concept name and confidence level label inside the node
    private void drawNodeLabel(Graphics2D g2d, Concept concept, int x, int y) {
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("SansSerif", Font.BOLD, FONT_SIZE_MEDIUM));
        FontMetrics fm = g2d.getFontMetrics();
        String name = concept.getName();
        if (fm.stringWidth(name) > NODE_RADIUS * 2 - LABEL_PADDING) {
            name = name.substring(0, Math.max(1, NODE_RADIUS * 2 / fm.charWidth('a'))) + "..";
        }
        g2d.drawString(name, x - fm.stringWidth(name) / 2, y - LABEL_NAME_OFFSET);
        g2d.setFont(new Font("SansSerif", Font.PLAIN, FONT_SIZE_SMALL));
        fm = g2d.getFontMetrics();
        String conf = "Lv." + concept.getConfidence();
        g2d.drawString(conf, x - fm.stringWidth(conf) / 2, y + LABEL_CONF_OFFSET);
    }

    // EFFECTS: returns the colour corresponding to the given confidence level
    private Color getConfidenceColor(int confidence) {
        if (confidence == 1) {
            return COLOR_1;
        } else if (confidence == 2) {
            return COLOR_2;
        } else if (confidence == 3) {
            return COLOR_3;
        } else if (confidence == 4) {
            return COLOR_4;
        } else {
            return COLOR_5;
        }
    }
}
