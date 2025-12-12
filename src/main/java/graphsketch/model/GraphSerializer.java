package graphsketch.model;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.*;

/**
 * Handles serialization and deserialization of graphs to/from JSON.
 */
public class GraphSerializer {
    private static final ObjectMapper mapper = new ObjectMapper();
    
    /**
     * Serializes a graph to a JSON file.
     */
    public static void exportGraph(Graph graph, File file) throws IOException {
        GraphData data = new GraphData();
        data.nodes = new ArrayList<>();
        data.edges = new ArrayList<>();
        
        for (Node node : graph.getNodes()) {
            NodeData nodeData = new NodeData();
            nodeData.id = node.getId();
            nodeData.x = node.getX();
            nodeData.y = node.getY();
            nodeData.label = node.getLabel();
            data.nodes.add(nodeData);
        }
        
        for (Edge edge : graph.getEdges()) {
            EdgeData edgeData = new EdgeData();
            edgeData.from = edge.getFrom().getId();
            edgeData.to = edge.getTo().getId();
            edgeData.weight = edge.getWeight();
            data.edges.add(edgeData);
        }
        
        mapper.writerWithDefaultPrettyPrinter().writeValue(file, data);
    }
    
    /**
     * Deserializes a graph from a JSON file.
     */
    public static Graph importGraph(File file) throws IOException {
        GraphData data = mapper.readValue(file, GraphData.class);
        Graph graph = new Graph();
        
        Map<Integer, Node> nodeMap = new HashMap<>();
        
        // Create nodes
        for (NodeData nodeData : data.nodes) {
            Node node = new Node(nodeData.id, nodeData.x, nodeData.y, nodeData.label);
            graph.addNode(node);
            nodeMap.put(nodeData.id, node);
        }
        
        // Create edges
        for (EdgeData edgeData : data.edges) {
            Node from = nodeMap.get(edgeData.from);
            Node to = nodeMap.get(edgeData.to);
            if (from != null && to != null) {
                Edge edge = new Edge(from, to, edgeData.weight);
                graph.addEdge(edge);
            }
        }
        
        return graph;
    }
    
    // Inner classes for JSON serialization
    private static class GraphData {
        public List<NodeData> nodes;
        public List<EdgeData> edges;
    }
    
    private static class NodeData {
        public int id;
        public double x;
        public double y;
        public String label;
    }
    
    private static class EdgeData {
        public int from;
        public int to;
        public double weight;
    }
}

