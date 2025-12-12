package graphsketch.algorithms;

import graphsketch.model.Edge;
import graphsketch.model.Graph;
import graphsketch.model.Node;

import java.util.*;
import java.util.function.BiFunction;

/**
 * Implementation of A* pathfinding algorithm.
 */
public class AStar {
    
    /**
     * Finds the shortest path from start to end using A* algorithm with Euclidean heuristic.
     */
    public static PathResult findPath(Graph graph, Node start, Node end) {
        return findPath(graph, start, end, Heuristics::euclidean);
    }
    
    /**
     * Finds the shortest path from start to end using A* algorithm with a custom heuristic.
     */
    public static PathResult findPath(Graph graph, Node start, Node end, BiFunction<Node, Node, Double> heuristic) {
        if (!graph.containsNode(start) || !graph.containsNode(end)) {
            return new PathResult();
        }
        
        if (start.equals(end)) {
            List<Node> path = Collections.singletonList(start);
            Map<Node, Double> distances = new HashMap<>();
            distances.put(start, 0.0);
            Map<Node, Node> parents = new HashMap<>();
            return new PathResult(path, 0.0, distances, parents);
        }
        
        // Priority queue: (f-score, node)
        PriorityQueue<AStarEntry> openSet = new PriorityQueue<>(
            Comparator.<AStarEntry>comparingDouble(e -> e.fScore).thenComparingInt(e -> e.node.getId())
        );
        Map<Node, Double> gScore = new HashMap<>(); // Cost from start to node
        Map<Node, Double> fScore = new HashMap<>(); // Estimated total cost (g + h)
        Map<Node, Node> parents = new HashMap<>();
        Set<Node> closedSet = new HashSet<>();
        
        // Initialize scores
        for (Node node : graph.getNodes()) {
            gScore.put(node, Double.POSITIVE_INFINITY);
            fScore.put(node, Double.POSITIVE_INFINITY);
        }
        
        gScore.put(start, 0.0);
        fScore.put(start, heuristic.apply(start, end));
        openSet.offer(new AStarEntry(start, fScore.get(start)));
        
        while (!openSet.isEmpty()) {
            AStarEntry current = openSet.poll();
            Node currentNode = current.node;
            
            if (closedSet.contains(currentNode)) {
                continue;
            }
            
            closedSet.add(currentNode);
            
            // Early exit if we reached the target
            if (currentNode.equals(end)) {
                break;
            }
            
            // Explore neighbors
            for (Edge edge : graph.getEdges(currentNode)) {
                Node neighbor = edge.getOther(currentNode);
                if (neighbor == null || closedSet.contains(neighbor)) {
                    continue;
                }
                
                double tentativeGScore = gScore.get(currentNode) + edge.getWeight();
                
                if (tentativeGScore < gScore.get(neighbor)) {
                    parents.put(neighbor, currentNode);
                    gScore.put(neighbor, tentativeGScore);
                    fScore.put(neighbor, tentativeGScore + heuristic.apply(neighbor, end));
                    
                    openSet.offer(new AStarEntry(neighbor, fScore.get(neighbor)));
                }
            }
        }
        
        // Reconstruct path
        List<Node> path = PathResult.reconstructPath(start, end, parents);
        double totalCost = gScore.getOrDefault(end, Double.POSITIVE_INFINITY);
        
        return new PathResult(path, totalCost, gScore, parents);
    }
    
    private static class AStarEntry {
        final Node node;
        final double fScore;
        
        AStarEntry(Node node, double fScore) {
            this.node = node;
            this.fScore = fScore;
        }
    }
}

