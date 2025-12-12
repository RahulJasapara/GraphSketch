package graphsketch.ui;

import graphsketch.model.Graph;
import graphsketch.utils.Constants;

import javax.swing.*;
import java.awt.*;

/**
 * Main application window containing all UI panels.
 */
public class MainFrame extends JFrame {
    private final Graph graph;
    private final ToolbarPanel toolbarPanel;
    private final CanvasPanel canvasPanel;
    private final AlgorithmPanel algorithmPanel;
    private final InfoPanel infoPanel;
    
    public MainFrame() {
        this.graph = new Graph();
        
        setTitle("GraphSketch - Graph Visualization & Pathfinding");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(Constants.DEFAULT_WINDOW_WIDTH, Constants.DEFAULT_WINDOW_HEIGHT);
        setLocationRelativeTo(null);
        
        // Create panels
        toolbarPanel = new ToolbarPanel();
        canvasPanel = new CanvasPanel(graph);
        algorithmPanel = new AlgorithmPanel(graph, canvasPanel);
        infoPanel = new InfoPanel();
        
        // Set up layout
        setLayout(new BorderLayout());
        add(toolbarPanel, BorderLayout.NORTH);
        add(canvasPanel, BorderLayout.CENTER);
        add(algorithmPanel, BorderLayout.EAST);
        add(infoPanel, BorderLayout.SOUTH);
        
        // Wire up event handlers
        setupEventHandlers();
    }
    
    private void setupEventHandlers() {
        // Toolbar events
        toolbarPanel.setModeChangeListener(mode -> {
            canvasPanel.setMode(mode);
            infoPanel.updateMode(mode.toString().replace("_", " "));
        });
        toolbarPanel.setClearListener(() -> {
            graph.clear();
            canvasPanel.clearPath();
            canvasPanel.repaint();
            infoPanel.updateGraphStats(graph);
        });
        toolbarPanel.setExportListener(() -> {
            canvasPanel.exportGraph();
        });
        toolbarPanel.setImportListener(() -> {
            canvasPanel.importGraph();
        });
        
        // Canvas events
        canvasPanel.setGraphUpdateListener(() -> {
            infoPanel.updateGraphStats(graph);
            algorithmPanel.updateNodeLists();
        });
        
        // Algorithm panel events
        algorithmPanel.setPathResultListener((result) -> {
            canvasPanel.setPathResult(result);
            infoPanel.updateAlgorithmResult(result);
            canvasPanel.repaint();
        });
        
        // Initial stats update
        infoPanel.updateGraphStats(graph);
    }
    
    public Graph getGraph() {
        return graph;
    }
}

