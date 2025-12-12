package graphsketch.model;

/**
 * Represents an edge in the graph.
 */
public class Edge {
    private final Node from;
    private final Node to;
    private double weight;
    
    public Edge(Node from, Node to) {
        this.from = from;
        this.to = to;
        this.weight = from.distanceTo(to);
    }
    
    public Edge(Node from, Node to, double weight) {
        this.from = from;
        this.to = to;
        this.weight = weight;
    }
    
    public Node getFrom() {
        return from;
    }
    
    public Node getTo() {
        return to;
    }
    
    public double getWeight() {
        return weight;
    }
    
    public void setWeight(double weight) {
        this.weight = weight;
    }
    
    /**
     * Checks if this edge connects the given nodes (in either direction).
     */
    public boolean connects(Node a, Node b) {
        return (from.equals(a) && to.equals(b)) || (from.equals(b) && to.equals(a));
    }
    
    /**
     * Gets the other node in this edge.
     */
    public Node getOther(Node node) {
        if (from.equals(node)) {
            return to;
        } else if (to.equals(node)) {
            return from;
        }
        return null;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Edge edge = (Edge) obj;
        return connects(edge.from, edge.to);
    }
    
    @Override
    public int hashCode() {
        // Use symmetric hash code for undirected edges
        int fromHash = from.hashCode();
        int toHash = to.hashCode();
        return fromHash < toHash ? fromHash * 31 + toHash : toHash * 31 + fromHash;
    }
    
    @Override
    public String toString() {
        return String.format("Edge{%s -> %s, weight=%.2f}", from.getId(), to.getId(), weight);
    }
}

