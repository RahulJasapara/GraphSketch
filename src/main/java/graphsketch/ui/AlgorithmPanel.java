package graphsketch.ui;

import graphsketch.algorithms.AStar;
import graphsketch.algorithms.Dijkstra;
import graphsketch.algorithms.PathResult;
import graphsketch.model.Graph;
import graphsketch.model.Node;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

/**
 * Panel for selecting and running pathfinding algorithms.
 */
public class AlgorithmPanel extends JPanel {
    private final Graph graph;
    
    private final JComboBox<String> algorithmCombo;
    private final JComboBox<Node> sourceCombo;
    private final JComboBox<Node> targetCombo;
    private final JButton runButton;
    private final JButton resetButton;
    private final JTextArea resultsArea;
    
    private Consumer<PathResult> pathResultListener;
    
    public AlgorithmPanel(Graph graph, CanvasPanel canvasPanel) {
        this.graph = graph;
        
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Algorithms"));
        setPreferredSize(new Dimension(250, 0));
        
        // Algorithm selection
        JPanel algorithmPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        algorithmPanel.add(new JLabel("Algorithm:"));
        algorithmCombo = new JComboBox<>(new String[]{"Dijkstra", "A* (Euclidean)", "A* (Manhattan)"});
        algorithmPanel.add(algorithmCombo);
        add(algorithmPanel, BorderLayout.NORTH);
        
        // Source and target selection
        JPanel selectionPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        selectionPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        selectionPanel.add(new JLabel("Source:"));
        sourceCombo = new JComboBox<>();
        sourceCombo.setRenderer(new NodeComboBoxRenderer());
        selectionPanel.add(sourceCombo);
        
        selectionPanel.add(new JLabel("Target:"));
        targetCombo = new JComboBox<>();
        targetCombo.setRenderer(new NodeComboBoxRenderer());
        selectionPanel.add(targetCombo);
        
        add(selectionPanel, BorderLayout.CENTER);
        
        // Buttons and results
        JPanel buttonPanel = new JPanel(new FlowLayout());
        runButton = new JButton("Run");
        resetButton = new JButton("Reset");
        buttonPanel.add(runButton);
        buttonPanel.add(resetButton);
        
        resultsArea = new JTextArea(8, 20);
        resultsArea.setEditable(false);
        resultsArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(resultsArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Results"));
        
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(buttonPanel, BorderLayout.NORTH);
        bottomPanel.add(scrollPane, BorderLayout.CENTER);
        
        add(bottomPanel, BorderLayout.SOUTH);
        
        // Event handlers
        runButton.addActionListener(e -> runAlgorithm());
        resetButton.addActionListener(e -> {
            canvasPanel.clearPath();
            canvasPanel.repaint();
            resultsArea.setText("");
        });
        
        // Initial update
        updateNodeLists();
    }
    
    public void updateNodeLists() {
        Node selectedSource = (Node) sourceCombo.getSelectedItem();
        Node selectedTarget = (Node) targetCombo.getSelectedItem();
        
        sourceCombo.removeAllItems();
        targetCombo.removeAllItems();
        
        for (Node node : graph.getNodes()) {
            sourceCombo.addItem(node);
            targetCombo.addItem(node);
        }
        
        // Try to restore previous selection
        if (selectedSource != null && graph.containsNode(selectedSource)) {
            sourceCombo.setSelectedItem(selectedSource);
        }
        if (selectedTarget != null && graph.containsNode(selectedTarget)) {
            targetCombo.setSelectedItem(selectedTarget);
        }
    }
    
    private void runAlgorithm() {
        Node source = (Node) sourceCombo.getSelectedItem();
        Node target = (Node) targetCombo.getSelectedItem();
        
        if (source == null || target == null) {
            resultsArea.setText("Error: Please select both source and target nodes.");
            return;
        }
        
        if (graph.getNodeCount() < 2) {
            resultsArea.setText("Error: Graph must have at least 2 nodes.");
            return;
        }
        
        PathResult result;
        String algorithmName;
        
        int algorithmIndex = algorithmCombo.getSelectedIndex();
        switch (algorithmIndex) {
            case 0: // Dijkstra
                result = Dijkstra.findPath(graph, source, target);
                algorithmName = "Dijkstra";
                break;
            case 1: // A* Euclidean
                result = AStar.findPath(graph, source, target, graphsketch.algorithms.Heuristics::euclidean);
                algorithmName = "A* (Euclidean)";
                break;
            case 2: // A* Manhattan
                result = AStar.findPath(graph, source, target, graphsketch.algorithms.Heuristics::manhattan);
                algorithmName = "A* (Manhattan)";
                break;
            default:
                result = new PathResult();
                algorithmName = "Unknown";
        }
        
        // Display results
        StringBuilder sb = new StringBuilder();
        sb.append("Algorithm: ").append(algorithmName).append("\n");
        sb.append("Source: ").append(source.getLabel()).append("\n");
        sb.append("Target: ").append(target.getLabel()).append("\n\n");
        
        if (result.isPathFound()) {
            sb.append("Path found!\n");
            sb.append("Total cost: ").append(String.format("%.2f", result.getTotalCost())).append("\n");
            sb.append("Path length: ").append(result.getPath().size()).append(" nodes\n\n");
            sb.append("Path:\n");
            for (int i = 0; i < result.getPath().size(); i++) {
                Node node = result.getPath().get(i);
                sb.append("  ").append(i + 1).append(". ").append(node.getLabel());
                if (i < result.getPath().size() - 1) {
                    sb.append(" ->");
                }
                sb.append("\n");
            }
        } else {
            sb.append("No path found between source and target.");
        }
        
        resultsArea.setText(sb.toString());
        
        // Notify listeners
        if (pathResultListener != null) {
            pathResultListener.accept(result);
        }
    }
    
    public void setPathResultListener(Consumer<PathResult> listener) {
        this.pathResultListener = listener;
    }
    
    /**
     * Custom renderer for node combo boxes.
     */
    private static class NodeComboBoxRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            if (value instanceof Node) {
                Node node = (Node) value;
                setText("Node " + node.getLabel() + " (ID: " + node.getId() + ")");
            }
            return this;
        }
    }
}

