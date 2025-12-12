package graphsketch.algorithms;

import graphsketch.model.Edge;
import graphsketch.model.Graph;
import graphsketch.model.Node;

import java.util.*;

/**
 * Implementation of Dijkstra's shortest path algorithm.
 */
public class Dijkstra {
    
    /**
     * Finds the shortest path from start to end using Dijkstra's algorithm.
     */
    public static PathResult findPath(Graph graph, Node start, Node end) {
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
        
        // Priority queue: (distance, node)
        PriorityQueue<QueueEntry> queue = new PriorityQueue<>(Comparator.comparingDouble(e -> e.distance));
        Map<Node, Double> distances = new HashMap<>();
        Map<Node, Node> parents = new HashMap<>();
        Set<Node> visited = new HashSet<>();
        
        // Initialize distances
        for (Node node : graph.getNodes()) {
            distances.put(node, Double.POSITIVE_INFINITY);
        }
        distances.put(start, 0.0);
        queue.offer(new QueueEntry(start, 0.0));
        
        while (!queue.isEmpty()) {
            QueueEntry current = queue.poll();
            Node currentNode = current.node;
            
            if (visited.contains(currentNode)) {
                continue;
            }
            
            visited.add(currentNode);
            
            // Early exit if we reached the target
            if (currentNode.equals(end)) {
                break;
            }
            
            // Explore neighbors
            for (Edge edge : graph.getEdges(currentNode)) {
                Node neighbor = edge.getOther(currentNode);
                if (neighbor == null || visited.contains(neighbor)) {
                    continue;
                }
                
                double newDistance = distances.get(currentNode) + edge.getWeight();
                
                if (newDistance < distances.get(neighbor)) {
                    distances.put(neighbor, newDistance);
                    parents.put(neighbor, currentNode);
                    queue.offer(new QueueEntry(neighbor, newDistance));
                }
            }
        }
        
        // Reconstruct path
        List<Node> path = PathResult.reconstructPath(start, end, parents);
        double totalCost = distances.getOrDefault(end, Double.POSITIVE_INFINITY);
        
        return new PathResult(path, totalCost, distances, parents);
    }
    
    private static class QueueEntry {
        final Node node;
        final double distance;
        
        QueueEntry(Node node, double distance) {
            this.node = node;
            this.distance = distance;
        }
    }
}

