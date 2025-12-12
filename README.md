# GraphSketch

A Java Swing application for interactive graph visualization and pathfinding algorithms.

## Features

- **Interactive Graph Creation**: Click to add nodes, drag between nodes to create edges
- **Graph Editing**: Select, move, and delete nodes and edges
- **Pathfinding Algorithms**: 
  - Dijkstra's algorithm
  - A* algorithm with Euclidean and Manhattan heuristics
- **Visualization**: Highlight shortest paths with color-coded nodes and edges
- **Graph Serialization**: Export and import graphs as JSON files

## Requirements

- Java 21 or higher
- Gradle 7.0 or higher

## Building

```bash
./gradlew build
```

## Running

```bash
./gradlew run
```

Or build a JAR and run:

```bash
./gradlew jar
java -jar build/libs/graphsketch-1.0.0.jar
```

## Usage

### Creating a Graph

1. **Add Node Mode**: Click anywhere on the canvas to create a new node
2. **Add Edge Mode**: Click and drag from one node to another to create an edge
3. **Select Mode**: Click and drag nodes to move them around
4. **Delete Mode**: Click on a node to delete it and all its connected edges

### Running Algorithms

1. Select an algorithm from the dropdown (Dijkstra, A* Euclidean, or A* Manhattan)
2. Choose source and target nodes from the combo boxes
3. Click "Run" to execute the algorithm
4. The shortest path will be highlighted in green on the canvas
5. Results will be displayed in the results panel

### Exporting/Importing

- **Export**: Click "Export" to save your graph as a JSON file
- **Import**: Click "Import" to load a previously saved graph

## Project Structure

```
graphsketch/
├── src/main/java/graphsketch/
│   ├── GraphSketchApp.java          # Main entry point
│   ├── ui/                           # UI components
│   │   ├── MainFrame.java
│   │   ├── CanvasPanel.java
│   │   ├── ToolbarPanel.java
│   │   ├── AlgorithmPanel.java
│   │   └── InfoPanel.java
│   ├── model/                        # Graph data model
│   │   ├── Graph.java
│   │   ├── Node.java
│   │   ├── Edge.java
│   │   ├── GraphParser.java
│   │   └── GraphSerializer.java
│   ├── algorithms/                   # Pathfinding algorithms
│   │   ├── Dijkstra.java
│   │   ├── AStar.java
│   │   ├── Heuristics.java
│   │   └── PathResult.java
│   └── utils/                        # Utility classes
│       ├── Constants.java
│       ├── Colors.java
│       ├── Geometry.java
│       └── EventBus.java
```

## Architecture

The application follows an MVC-style architecture:

- **Model Layer**: `Graph`, `Node`, `Edge` classes represent the graph structure
- **View Layer**: Swing UI components (`MainFrame`, `CanvasPanel`, etc.)
- **Controller Layer**: Event handlers and algorithm execution logic

## License

This project is provided as-is for educational and development purposes.

