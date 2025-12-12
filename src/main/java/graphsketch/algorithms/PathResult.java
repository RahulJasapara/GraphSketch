package graphsketch.algorithms;

import graphsketch.model.Node;

import java.util.*;

/**
 * Contains the result of a pathfinding algorithm execution.
 */
public class PathResult {
    private final List<Node> path;
    private final double totalCost;
    private final Map<Node, Double> distances;
    private final Map<Node, Node> parents;
    private final boolean pathFound;
    
    public PathResult(List<Node> path, double totalCost, Map<Node, Double> distances, Map<Node, Node> parents) {
        this.path = path != null ? new ArrayList<>(path) : Collections.emptyList();
        this.totalCost = totalCost;
        this.distances = distances != null ? new HashMap<>(distances) : Collections.emptyMap();
        this.parents = parents != null ? new HashMap<>(parents) : Collections.emptyMap();
        this.pathFound = !this.path.isEmpty();
    }
    
    public PathResult() {
        this(Collections.emptyList(), Double.POSITIVE_INFINITY, Collections.emptyMap(), Collections.emptyMap());
    }
    
    public List<Node> getPath() {
        return Collections.unmodifiableList(path);
    }
    
    public double getTotalCost() {
        return totalCost;
    }
    
    public Map<Node, Double> getDistances() {
        return Collections.unmodifiableMap(distances);
    }
    
    public Map<Node, Node> getParents() {
        return Collections.unmodifiableMap(parents);
    }
    
    public boolean isPathFound() {
        return pathFound;
    }
    
    /**
     * Reconstructs the path from start to end using parent pointers.
     */
    public static List<Node> reconstructPath(Node start, Node end, Map<Node, Node> parents) {
        List<Node> path = new ArrayList<>();
        Node current = end;
        
        while (current != null) {
            path.add(current);
            if (current.equals(start)) {
                break;
            }
            current = parents.get(current);
        }
        
        Collections.reverse(path);
        
        // Verify path starts at start node
        if (!path.isEmpty() && !path.get(0).equals(start)) {
            return Collections.emptyList();
        }
        
        return path;
    }
}

