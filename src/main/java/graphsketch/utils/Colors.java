package graphsketch.utils;

import java.awt.Color;

/**
 * Centralized color definitions for the GraphSketch application.
 */
public class Colors {
    // Node colors
    public static final Color NODE_FILL = new Color(100, 150, 255);
    public static final Color NODE_STROKE = new Color(50, 100, 200);
    public static final Color NODE_SELECTED = new Color(255, 200, 50);
    public static final Color NODE_HOVER = new Color(150, 200, 255);
    public static final Color NODE_SOURCE = new Color(50, 255, 50);
    public static final Color NODE_TARGET = new Color(255, 50, 50);
    
    // Edge colors
    public static final Color EDGE_STROKE = new Color(100, 100, 100);
    public static final Color EDGE_HIGHLIGHT = new Color(0, 200, 0);
    public static final Color EDGE_PREVIEW = new Color(150, 150, 150, 128);
    
    // Background
    public static final Color CANVAS_BACKGROUND = new Color(250, 250, 250);
    
    // Text
    public static final Color TEXT_COLOR = new Color(30, 30, 30);
    
    private Colors() {
        // Utility class - prevent instantiation
    }
}

