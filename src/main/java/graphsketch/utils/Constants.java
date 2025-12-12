package graphsketch.utils;

/**
 * Centralized constants for the GraphSketch application.
 */
public class Constants {
    // Node properties
    public static final int NODE_RADIUS = 20;
    public static final int NODE_DIAMETER = NODE_RADIUS * 2;
    
    // Edge properties
    public static final float EDGE_STROKE_WIDTH = 2.0f;
    public static final float HIGHLIGHT_STROKE_WIDTH = 4.0f;
    
    // Default weights
    public static final double DEFAULT_EDGE_WEIGHT = 1.0;
    
    // UI spacing
    public static final int CANVAS_PADDING = 50;
    public static final int MIN_NODE_DISTANCE = NODE_DIAMETER + 10;
    
    // Window dimensions
    public static final int DEFAULT_WINDOW_WIDTH = 1200;
    public static final int DEFAULT_WINDOW_HEIGHT = 800;
    
    private Constants() {
        // Utility class - prevent instantiation
    }
}

