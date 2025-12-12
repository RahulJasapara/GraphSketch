package graphsketch.algorithms;

import graphsketch.model.Node;
import graphsketch.utils.Geometry;

/**
 * Provides heuristic functions for A* algorithm.
 */
public class Heuristics {
    
    /**
     * Euclidean distance heuristic (straight-line distance).
     */
    public static double euclidean(Node a, Node b) {
        return Geometry.distance(a, b);
    }
    
    /**
     * Manhattan distance heuristic (sum of absolute differences).
     */
    public static double manhattan(Node a, Node b) {
        return Math.abs(a.getX() - b.getX()) + Math.abs(a.getY() - b.getY());
    }
    
    /**
     * Zero heuristic (turns A* into Dijkstra).
     */
    public static double zero(Node a, Node b) {
        return 0.0;
    }
    
    private Heuristics() {
        // Utility class - prevent instantiation
    }
}

