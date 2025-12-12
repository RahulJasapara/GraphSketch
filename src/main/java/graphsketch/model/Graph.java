package graphsketch.model;

import java.util.*;

/**
 * Represents a graph using an adjacency list structure.
 */
public class Graph {
    private final Map<Node, List<Edge>> adjacency;
    private final Set<Node> nodes;
    private final Set<Edge> edges;
    private int nextNodeId;
    
    public Graph() {
        this.adjacency = new HashMap<>();
        this.nodes = new HashSet<>();
        this.edges = new HashSet<>();
        this.nextNodeId = 1;
    }
    
    /**
     * Adds a node to the graph.
     */
    public boolean addNode(Node node) {
        if (nodes.contains(node)) {
            return false;
        }
        nodes.add(node);
        adjacency.put(node, new ArrayList<>());
        if (node.getId() >= nextNodeId) {
            nextNodeId = node.getId() + 1;
        }
        return true;
    }
    
    /**
     * Creates and adds a new node at the specified position.
     */
    public Node addNode(double x, double y) {
        Node node = new Node(nextNodeId++, x, y);
        addNode(node);
        return node;
    }
    
    /**
     * Removes a node and all its associated edges.
     */
    public boolean removeNode(Node node) {
        if (!nodes.contains(node)) {
            return false;
        }
        
        // Remove all edges connected to this node
        List<Edge> edgesToRemove = new ArrayList<>(adjacency.get(node));
        for (Edge edge : edgesToRemove) {
            removeEdge(edge);
        }
        
        // Remove edges from other nodes that connect to this node
        for (List<Edge> edgeList : adjacency.values()) {
            edgeList.removeIf(edge -> edge.getOther(node) != null);
        }
        
        nodes.remove(node);
        adjacency.remove(node);
        return true;
    }
    
    /**
     * Adds an edge to the graph.
     */
    public boolean addEdge(Edge edge) {
        Node from = edge.getFrom();
        Node to = edge.getTo();
        
        if (!nodes.contains(from) || !nodes.contains(to)) {
            return false;
        }
        
        if (from.equals(to)) {
            return false; // No self-loops
        }
        
        // Check if edge already exists
        if (edges.contains(edge)) {
            return false;
        }
        
        edges.add(edge);
        adjacency.get(from).add(edge);
        adjacency.get(to).add(edge); // Undirected graph
        return true;
    }
    
    /**
     * Creates and adds an edge between two nodes.
     */
    public Edge addEdge(Node from, Node to) {
        Edge edge = new Edge(from, to);
        if (addEdge(edge)) {
            return edge;
        }
        return null;
    }
    
    /**
     * Removes an edge from the graph.
     */
    public boolean removeEdge(Edge edge) {
        if (!edges.contains(edge)) {
            return false;
        }
        
        edges.remove(edge);
        adjacency.get(edge.getFrom()).remove(edge);
        adjacency.get(edge.getTo()).remove(edge);
        return true;
    }
    
    /**
     * Gets all neighbors of a node.
     */
    public List<Node> getNeighbors(Node node) {
        if (!adjacency.containsKey(node)) {
            return Collections.emptyList();
        }
        
        List<Node> neighbors = new ArrayList<>();
        for (Edge edge : adjacency.get(node)) {
            Node other = edge.getOther(node);
            if (other != null) {
                neighbors.add(other);
            }
        }
        return neighbors;
    }
    
    /**
     * Gets all edges connected to a node.
     */
    public List<Edge> getEdges(Node node) {
        return adjacency.getOrDefault(node, Collections.emptyList());
    }
    
    /**
     * Gets all nodes in the graph.
     */
    public Set<Node> getNodes() {
        return Collections.unmodifiableSet(nodes);
    }
    
    /**
     * Gets all edges in the graph.
     */
    public Set<Edge> getEdges() {
        return Collections.unmodifiableSet(edges);
    }
    
    /**
     * Gets the edge between two nodes, if it exists.
     */
    public Edge getEdge(Node from, Node to) {
        for (Edge edge : adjacency.getOrDefault(from, Collections.emptyList())) {
            if (edge.connects(from, to)) {
                return edge;
            }
        }
        return null;
    }
    
    /**
     * Clears all nodes and edges.
     */
    public void clear() {
        nodes.clear();
        edges.clear();
        adjacency.clear();
        nextNodeId = 1;
    }
    
    /**
     * Gets the number of nodes.
     */
    public int getNodeCount() {
        return nodes.size();
    }
    
    /**
     * Gets the number of edges.
     */
    public int getEdgeCount() {
        return edges.size();
    }
    
    /**
     * Checks if the graph contains a node.
     */
    public boolean containsNode(Node node) {
        return nodes.contains(node);
    }
    
    /**
     * Checks if the graph contains an edge.
     */
    public boolean containsEdge(Edge edge) {
        return edges.contains(edge);
    }
}

