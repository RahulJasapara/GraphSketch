package graphsketch.ui;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

/**
 * Toolbar panel with mode selection and action buttons.
 */
public class ToolbarPanel extends JPanel {
    private final JButton addNodeButton;
    private final JButton addEdgeButton;
    private final JButton selectButton;
    private final JButton deleteButton;
    private final JButton clearButton;
    private final JButton exportButton;
    private final JButton importButton;
    
    private Consumer<Mode> modeChangeListener;
    private Runnable clearListener;
    private Runnable exportListener;
    private Runnable importListener;
    
    public enum Mode {
        SELECT, ADD_NODE, ADD_EDGE, DELETE
    }
    
    private Mode currentMode = Mode.SELECT;
    
    public ToolbarPanel() {
        setLayout(new FlowLayout(FlowLayout.LEFT, 5, 5));
        setBorder(BorderFactory.createTitledBorder("Tools"));
        
        // Create buttons
        addNodeButton = new JButton("Add Node");
        addEdgeButton = new JButton("Add Edge");
        selectButton = new JButton("Select");
        deleteButton = new JButton("Delete");
        clearButton = new JButton("Clear");
        exportButton = new JButton("Export");
        importButton = new JButton("Import");
        
        // Set initial selection
        selectButton.setSelected(true);
        
        // Group mode buttons
        ButtonGroup modeGroup = new ButtonGroup();
        modeGroup.add(addNodeButton);
        modeGroup.add(addEdgeButton);
        modeGroup.add(selectButton);
        modeGroup.add(deleteButton);
        
        // Make mode buttons toggleable
        addNodeButton.setModel(new JToggleButton.ToggleButtonModel());
        addEdgeButton.setModel(new JToggleButton.ToggleButtonModel());
        selectButton.setModel(new JToggleButton.ToggleButtonModel());
        deleteButton.setModel(new JToggleButton.ToggleButtonModel());
        
        // Add action listeners
        addNodeButton.addActionListener(e -> {
            currentMode = Mode.ADD_NODE;
            if (modeChangeListener != null) {
                modeChangeListener.accept(currentMode);
            }
        });
        
        addEdgeButton.addActionListener(e -> {
            currentMode = Mode.ADD_EDGE;
            if (modeChangeListener != null) {
                modeChangeListener.accept(currentMode);
            }
        });
        
        selectButton.addActionListener(e -> {
            currentMode = Mode.SELECT;
            if (modeChangeListener != null) {
                modeChangeListener.accept(currentMode);
            }
        });
        
        deleteButton.addActionListener(e -> {
            currentMode = Mode.DELETE;
            if (modeChangeListener != null) {
                modeChangeListener.accept(currentMode);
            }
        });
        
        clearButton.addActionListener(e -> {
            if (clearListener != null) {
                clearListener.run();
            }
        });
        
        exportButton.addActionListener(e -> {
            if (exportListener != null) {
                exportListener.run();
            }
        });
        
        importButton.addActionListener(e -> {
            if (importListener != null) {
                importListener.run();
            }
        });
        
        // Add buttons to panel
        add(new JLabel("Mode:"));
        add(addNodeButton);
        add(addEdgeButton);
        add(selectButton);
        add(deleteButton);
        add(new JSeparator(SwingConstants.VERTICAL));
        add(clearButton);
        add(exportButton);
        add(importButton);
    }
    
    public void setModeChangeListener(Consumer<Mode> listener) {
        this.modeChangeListener = listener;
    }
    
    public void setClearListener(Runnable listener) {
        this.clearListener = listener;
    }
    
    public void setExportListener(Runnable listener) {
        this.exportListener = listener;
    }
    
    public void setImportListener(Runnable listener) {
        this.importListener = listener;
    }
    
    public Mode getCurrentMode() {
        return currentMode;
    }
}

