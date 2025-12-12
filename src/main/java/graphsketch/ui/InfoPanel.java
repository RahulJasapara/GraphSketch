package graphsketch.ui;

import graphsketch.algorithms.PathResult;
import graphsketch.model.Graph;

import javax.swing.*;
import java.awt.*;

/**
 * Information panel displaying current mode, graph statistics, and algorithm results.
 */
public class InfoPanel extends JPanel {
    private final JLabel modeLabel;
    private final JLabel statsLabel;
    private final JLabel resultLabel;
    
    public InfoPanel() {
        setLayout(new FlowLayout(FlowLayout.LEFT, 10, 5));
        setBorder(BorderFactory.createLoweredBevelBorder());
        
        modeLabel = new JLabel("Mode: Select");
        statsLabel = new JLabel("Nodes: 0 | Edges: 0");
        resultLabel = new JLabel("");
        
        add(modeLabel);
        add(new JSeparator(SwingConstants.VERTICAL));
        add(statsLabel);
        add(new JSeparator(SwingConstants.VERTICAL));
        add(resultLabel);
    }
    
    public void updateMode(String mode) {
        modeLabel.setText("Mode: " + mode);
    }
    
    public void updateGraphStats(Graph graph) {
        int nodeCount = graph.getNodeCount();
        int edgeCount = graph.getEdgeCount();
        statsLabel.setText(String.format("Nodes: %d | Edges: %d", nodeCount, edgeCount));
    }
    
    public void updateAlgorithmResult(PathResult result) {
        if (result == null || !result.isPathFound()) {
            resultLabel.setText("No path found");
            resultLabel.setForeground(Color.RED);
        } else {
            String text = String.format("Path found: Cost = %.2f, Length = %d", 
                result.getTotalCost(), result.getPath().size());
            resultLabel.setText(text);
            resultLabel.setForeground(new Color(0, 150, 0));
        }
    }
    
    public void clearResult() {
        resultLabel.setText("");
    }
}

