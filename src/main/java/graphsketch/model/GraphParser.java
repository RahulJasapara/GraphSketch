package graphsketch.model;

import java.util.Collection;

/**
 * Converts visual elements into the Graph model and computes weights.
 */
public class GraphParser {
    
    /**
     * Creates a Graph model from a collection of nodes and edges.
     * This is mainly used for ensuring the graph structure is algorithm-ready.
     */
    public static Graph parseGraph(Collection<Node> nodes, Collection<Edge> edges) {
        Graph graph = new Graph();
        
        // Add all nodes
        for (Node node : nodes) {
            graph.addNode(node);
        }
        
        // Add all edges (weights are already computed)
        for (Edge edge : edges) {
            graph.addEdge(edge);
        }
        
        return graph;
    }
    
    /**
     * Computes edge weights based on Euclidean distance between nodes.
     */
    public static void computeEdgeWeights(Graph graph) {
        for (Edge edge : graph.getEdges()) {
            double weight = edge.getFrom().distanceTo(edge.getTo());
            edge.setWeight(weight);
        }
    }
}

