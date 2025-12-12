package graphsketch.utils;

import graphsketch.model.Node;

/**
 * Utility class for geometric calculations.
 */
public class Geometry {
    
    /**
     * Calculates Euclidean distance between two points.
     */
    public static double distance(double x1, double y1, double x2, double y2) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        return Math.sqrt(dx * dx + dy * dy);
    }
    
    /**
     * Calculates Euclidean distance between two nodes.
     */
    public static double distance(Node a, Node b) {
        return distance(a.getX(), a.getY(), b.getX(), b.getY());
    }
    
    /**
     * Checks if a point is inside a circle (node).
     */
    public static boolean pointInCircle(int px, int py, double cx, double cy, double radius) {
        double dx = px - cx;
        double dy = py - cy;
        return (dx * dx + dy * dy) <= (radius * radius);
    }
    
    /**
     * Checks if a point is inside a node.
     */
    public static boolean pointInNode(int px, int py, Node node) {
        return pointInCircle(px, py, node.getX(), node.getY(), Constants.NODE_RADIUS);
    }
    
    /**
     * Finds the closest node to a given point.
     */
    public static Node findClosestNode(int px, int py, java.util.Collection<Node> nodes) {
        Node closest = null;
        double minDistance = Double.MAX_VALUE;
        
        for (Node node : nodes) {
            double dist = distance(px, py, node.getX(), node.getY());
            if (dist < minDistance) {
                minDistance = dist;
                closest = node;
            }
        }
        
        return closest;
    }
    
    /**
     * Checks if two nodes are too close together (overlapping).
     */
    public static boolean nodesOverlap(Node a, Node b) {
        return distance(a, b) < Constants.MIN_NODE_DISTANCE;
    }
    
    /**
     * Calculates the angle between two points in radians.
     */
    public static double angle(double x1, double y1, double x2, double y2) {
        return Math.atan2(y2 - y1, x2 - x1);
    }
    
    private Geometry() {
        // Utility class - prevent instantiation
    }
}

