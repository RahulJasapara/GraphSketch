package graphsketch.model;

import graphsketch.utils.Geometry;

/**
 * Represents a node in the graph.
 */
public class Node {
    private final int id;
    private double x;
    private double y;
    private String label;
    
    public Node(int id, double x, double y) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.label = String.valueOf(id);
    }
    
    public Node(int id, double x, double y, String label) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.label = label;
    }
    
    public int getId() {
        return id;
    }
    
    public double getX() {
        return x;
    }
    
    public void setX(double x) {
        this.x = x;
    }
    
    public double getY() {
        return y;
    }
    
    public void setY(double y) {
        this.y = y;
    }
    
    public String getLabel() {
        return label;
    }
    
    public void setLabel(String label) {
        this.label = label;
    }
    
    /**
     * Calculates distance to another node.
     */
    public double distanceTo(Node other) {
        return Geometry.distance(this, other);
    }
    
    /**
     * Checks if a point is contained within this node.
     */
    public boolean containsPoint(int px, int py) {
        return Geometry.pointInNode(px, py, this);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Node node = (Node) obj;
        return id == node.id;
    }
    
    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
    
    @Override
    public String toString() {
        return String.format("Node{id=%d, label='%s', pos=(%.1f, %.1f)}", id, label, x, y);
    }
}

