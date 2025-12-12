package graphsketch.ui;

import graphsketch.algorithms.PathResult;
import graphsketch.model.Edge;
import graphsketch.model.Graph;
import graphsketch.model.Node;
import graphsketch.ui.ToolbarPanel.Mode;
import graphsketch.utils.Colors;
import graphsketch.utils.Constants;
import graphsketch.utils.Geometry;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.io.File;

/**
 * Main canvas panel for drawing and interacting with the graph.
 */
public class CanvasPanel extends JPanel {
    private final Graph graph;
    private Mode currentMode = Mode.SELECT;
    private Node selectedNode;
    private Node hoveredNode;
    private Node tempEdgeStart;
    private Point tempEdgeEnd;
    private PathResult pathResult;
    private Node draggedNode;
    private Point dragOffset;
    
    private Runnable graphUpdateListener;
    
    public CanvasPanel(Graph graph) {
        this.graph = graph;
        setBackground(Colors.CANVAS_BACKGROUND);
        setPreferredSize(new Dimension(800, 600));
        
        setupMouseListeners();
    }
    
    private void setupMouseListeners() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                handleMousePressed(e);
            }
            
            @Override
            public void mouseReleased(MouseEvent e) {
                handleMouseReleased(e);
            }
            
            @Override
            public void mouseClicked(MouseEvent e) {
                handleMouseClicked(e);
            }
        });
        
        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                handleMouseMoved(e);
            }
            
            @Override
            public void mouseDragged(MouseEvent e) {
                handleMouseDragged(e);
            }
        });
    }
    
    private void handleMousePressed(MouseEvent e) {
        Node clickedNode = findNodeAt(e.getX(), e.getY());
        
        if (currentMode == Mode.SELECT && clickedNode != null) {
            selectedNode = clickedNode;
            draggedNode = clickedNode;
            dragOffset = new Point(e.getX() - (int)clickedNode.getX(), e.getY() - (int)clickedNode.getY());
            repaint();
        } else if (currentMode == Mode.ADD_EDGE && clickedNode != null) {
            tempEdgeStart = clickedNode;
            tempEdgeEnd = e.getPoint();
        } else if (currentMode == Mode.DELETE && clickedNode != null) {
            graph.removeNode(clickedNode);
            clearPath();
            notifyGraphUpdate();
            repaint();
        }
    }
    
    private void handleMouseReleased(MouseEvent e) {
        if (currentMode == Mode.ADD_EDGE && tempEdgeStart != null) {
            Node endNode = findNodeAt(e.getX(), e.getY());
            if (endNode != null && !endNode.equals(tempEdgeStart)) {
                graph.addEdge(tempEdgeStart, endNode);
                notifyGraphUpdate();
            }
            tempEdgeStart = null;
            tempEdgeEnd = null;
            repaint();
        } else if (draggedNode != null) {
            draggedNode = null;
            dragOffset = null;
        }
    }
    
    private void handleMouseClicked(MouseEvent e) {
        if (currentMode == Mode.ADD_NODE) {
            // Check if clicking on existing node
            Node existingNode = findNodeAt(e.getX(), e.getY());
            if (existingNode == null) {
                // Check if too close to existing nodes
                boolean tooClose = false;
                for (Node node : graph.getNodes()) {
                    if (Geometry.distance(e.getX(), e.getY(), node.getX(), node.getY()) < Constants.MIN_NODE_DISTANCE) {
                        tooClose = true;
                        break;
                    }
                }
                
                if (!tooClose) {
                    graph.addNode(e.getX(), e.getY());
                    notifyGraphUpdate();
                    repaint();
                }
            }
        } else if (currentMode == Mode.SELECT) {
            Node clickedNode = findNodeAt(e.getX(), e.getY());
            selectedNode = clickedNode;
            repaint();
        }
    }
    
    private void handleMouseMoved(MouseEvent e) {
        Node node = findNodeAt(e.getX(), e.getY());
        if (node != hoveredNode) {
            hoveredNode = node;
            repaint();
        }
        
        if (currentMode == Mode.ADD_EDGE && tempEdgeStart != null) {
            tempEdgeEnd = e.getPoint();
            repaint();
        }
    }
    
    private void handleMouseDragged(MouseEvent e) {
        if (currentMode == Mode.SELECT && draggedNode != null) {
            int newX = e.getX() - dragOffset.x;
            int newY = e.getY() - dragOffset.y;
            
            // Keep node within bounds
            newX = Math.max(Constants.NODE_RADIUS, Math.min(newX, getWidth() - Constants.NODE_RADIUS));
            newY = Math.max(Constants.NODE_RADIUS, Math.min(newY, getHeight() - Constants.NODE_RADIUS));
            
            draggedNode.setX(newX);
            draggedNode.setY(newY);
            repaint();
        } else if (currentMode == Mode.ADD_EDGE && tempEdgeStart != null) {
            tempEdgeEnd = e.getPoint();
            repaint();
        }
    }
    
    private Node findNodeAt(int x, int y) {
        for (Node node : graph.getNodes()) {
            if (node.containsPoint(x, y)) {
                return node;
            }
        }
        return null;
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Draw edges first (under nodes)
        drawEdges(g2d);
        
        // Draw highlighted path
        if (pathResult != null && pathResult.isPathFound()) {
            drawHighlightedPath(g2d);
        }
        
        // Draw temporary edge preview
        if (tempEdgeStart != null && tempEdgeEnd != null) {
            drawTempEdge(g2d);
        }
        
        // Draw nodes
        drawNodes(g2d);
    }
    
    private void drawEdges(Graphics2D g2d) {
        g2d.setStroke(new BasicStroke(Constants.EDGE_STROKE_WIDTH));
        g2d.setColor(Colors.EDGE_STROKE);
        
        for (Edge edge : graph.getEdges()) {
            Node from = edge.getFrom();
            Node to = edge.getTo();
            
            g2d.drawLine(
                (int) from.getX(),
                (int) from.getY(),
                (int) to.getX(),
                (int) to.getY()
            );
        }
    }
    
    private void drawHighlightedPath(Graphics2D g2d) {
        if (pathResult == null || !pathResult.isPathFound()) {
            return;
        }
        
        g2d.setStroke(new BasicStroke(Constants.HIGHLIGHT_STROKE_WIDTH));
        g2d.setColor(Colors.EDGE_HIGHLIGHT);
        
        java.util.List<Node> path = pathResult.getPath();
        for (int i = 0; i < path.size() - 1; i++) {
            Node from = path.get(i);
            Node to = path.get(i + 1);
            
            g2d.drawLine(
                (int) from.getX(),
                (int) from.getY(),
                (int) to.getX(),
                (int) to.getY()
            );
        }
    }
    
    private void drawTempEdge(Graphics2D g2d) {
        if (tempEdgeStart == null || tempEdgeEnd == null) {
            return;
        }
        
        g2d.setStroke(new BasicStroke(Constants.EDGE_STROKE_WIDTH, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 0, new float[]{5}, 0));
        g2d.setColor(Colors.EDGE_PREVIEW);
        
        g2d.drawLine(
            (int) tempEdgeStart.getX(),
            (int) tempEdgeStart.getY(),
            tempEdgeEnd.x,
            tempEdgeEnd.y
        );
    }
    
    private void drawNodes(Graphics2D g2d) {
        for (Node node : graph.getNodes()) {
            Color fillColor = Colors.NODE_FILL;
            Color strokeColor = Colors.NODE_STROKE;
            
            // Determine node color based on state
            if (node == selectedNode) {
                fillColor = Colors.NODE_SELECTED;
            } else if (node == hoveredNode) {
                fillColor = Colors.NODE_HOVER;
            }
            
            // Check if node is in path
            if (pathResult != null && pathResult.isPathFound()) {
                java.util.List<Node> path = pathResult.getPath();
                if (!path.isEmpty()) {
                    if (node.equals(path.get(0))) {
                        fillColor = Colors.NODE_SOURCE;
                    } else if (node.equals(path.get(path.size() - 1))) {
                        fillColor = Colors.NODE_TARGET;
                    } else if (path.contains(node)) {
                        fillColor = Colors.NODE_SELECTED;
                    }
                }
            }
            
            // Draw node circle
            int x = (int) (node.getX() - Constants.NODE_RADIUS);
            int y = (int) (node.getY() - Constants.NODE_RADIUS);
            
            g2d.setColor(fillColor);
            g2d.fillOval(x, y, Constants.NODE_DIAMETER, Constants.NODE_DIAMETER);
            
            g2d.setColor(strokeColor);
            g2d.setStroke(new BasicStroke(2.0f));
            g2d.drawOval(x, y, Constants.NODE_DIAMETER, Constants.NODE_DIAMETER);
            
            // Draw label
            g2d.setColor(Colors.TEXT_COLOR);
            FontMetrics fm = g2d.getFontMetrics();
            String label = node.getLabel();
            int labelWidth = fm.stringWidth(label);
            int labelHeight = fm.getAscent();
            g2d.drawString(
                label,
                (int) (node.getX() - labelWidth / 2.0),
                (int) (node.getY() + labelHeight / 2.0)
            );
        }
    }
    
    public void setMode(Mode mode) {
        this.currentMode = mode;
        selectedNode = null;
        tempEdgeStart = null;
        tempEdgeEnd = null;
        repaint();
    }
    
    public void setPathResult(PathResult result) {
        this.pathResult = result;
    }
    
    public void clearPath() {
        this.pathResult = null;
    }
    
    public void setGraphUpdateListener(Runnable listener) {
        this.graphUpdateListener = listener;
    }
    
    private void notifyGraphUpdate() {
        if (graphUpdateListener != null) {
            graphUpdateListener.run();
        }
    }
    
    public void exportGraph() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Export Graph");
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("JSON files", "json"));
        
        if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            if (!file.getName().toLowerCase().endsWith(".json")) {
                file = new File(file.getParent(), file.getName() + ".json");
            }
            
            try {
                graphsketch.model.GraphSerializer.exportGraph(graph, file);
                JOptionPane.showMessageDialog(this, "Graph exported successfully!", "Export", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error exporting graph: " + e.getMessage(), "Export Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    public void importGraph() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Import Graph");
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("JSON files", "json"));
        
        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            
            try {
                Graph importedGraph = graphsketch.model.GraphSerializer.importGraph(file);
                
                // Clear current graph and copy imported data
                graph.clear();
                for (Node node : importedGraph.getNodes()) {
                    graph.addNode(node);
                }
                for (Edge edge : importedGraph.getEdges()) {
                    graph.addEdge(edge);
                }
                
                clearPath();
                notifyGraphUpdate();
                repaint();
                
                JOptionPane.showMessageDialog(this, "Graph imported successfully!", "Import", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error importing graph: " + e.getMessage(), "Import Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}

