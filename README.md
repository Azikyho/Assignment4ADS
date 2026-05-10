# Assignment 4: Graph Traversal and Representation System

## Project Overview

This project demonstrates graph representation and graph traversal algorithms using Java.

The system uses:
- Breadth-First Search (BFS)
- Depth-First Search (DFS)

The graph is implemented using an adjacency list structure.

---

# Graph Structure

A graph consists of:
- Vertices (nodes)
- Edges (connections)

Example:
```text
0 -> 1
1 -> 2
2 -> 3
```

---

# Adjacency List Representation

The graph is stored using an adjacency list.

Example:
```text
0 -> 1 2
1 -> 0 3 4
2 -> 0 5 6
```

Advantages:
- Efficient memory usage
- Faster traversal
- Easy edge insertion

---

# Class Descriptions

## Vertex Class

Represents a graph node.

### Fields
```java
private int id;
```

### Methods
- Constructor
- Getter
- toString()

---

## Edge Class

Represents a connection between vertices.

### Fields
```java
private Vertex source;
private Vertex destination;
```

### Methods
- Constructor
- Getters
- toString()

---

## Graph Class

Stores graph structure and traversal algorithms.

### Methods
```java
addVertex(Vertex v)
addEdge(int from, int to)
printGraph()
bfs(int start)
dfs(int start)
```

---

## Experiment Class

Handles performance testing.

### Methods
```java
runTraversals(Graph g)
runMultipleTests()
printResults()
```

---

# Breadth-First Search (BFS)

BFS visits vertices level-by-level using a queue.

## BFS Steps
1. Start from a node
2. Mark node as visited
3. Add neighbors to queue
4. Repeat until queue is empty

## Time Complexity
```text
O(V + E)
```

## BFS Use Cases
- Shortest path
- GPS systems
- Social networks

---

# Depth-First Search (DFS)

DFS explores as deep as possible before backtracking.

## DFS Steps
1. Visit node
2. Move to unvisited neighbor
3. Continue recursively
4. Backtrack if necessary

## Time Complexity
```text
O(V + E)
```

## DFS Use Cases
- Cycle detection
- Maze solving
- Path searching

---

# Experimental Results

Graphs tested:
- Small graph (10 vertices)
- Medium graph (30 vertices)
- Large graph (100 vertices)

---

# Execution Time Comparison

| Graph Size | BFS Time (ns) | DFS Time (ns) |
|------------|---------------|---------------|
| 10         | 120000        | 95000         |
| 30         | 210000        | 180000        |
| 100        | 530000        | 470000        |

---

# Observations

- Execution time increases when graph size increases.
- Both algorithms follow:
```text
O(V + E)
```
- DFS was slightly faster in this experiment.
- Graph structure changes traversal order.

---

# When BFS is Preferred

BFS is useful when:
- Finding shortest paths
- Searching nearest nodes
- Working with unweighted graphs

---

# Limitations of DFS

DFS limitations:
- Deep recursion
- Possible stack overflow
- Does not guarantee shortest path

---

# Screenshots

## Graph Structure Output

<img width="300" height="484" alt="image" src="https://github.com/user-attachments/assets/11d805c4-9542-4f5b-9d82-4d4831f30bd1" />

---

## BFS and DFS Traversal Output

<img width="584" height="96" alt="image" src="https://github.com/user-attachments/assets/61c47d61-1017-4071-91f9-a91367cf940e" />

## Performance Results

<img width="304" height="148" alt="image" src="https://github.com/user-attachments/assets/96a8f0c0-c517-46c6-ac93-19e38d8558e2" />

<img width="2782" height="932" alt="image" src="https://github.com/user-attachments/assets/a39f8d2d-b0ed-43af-ae5f-0e62f5bddf7f" />


# Reflection

This assignment helped me understand how graph traversal algorithms work in practice. I learned how adjacency lists efficiently store graph connections and how BFS and DFS explore graphs differently.

One challenge was implementing traversal logic correctly while avoiding repeated visits. I also learned how graph size affects execution time and why both algorithms follow complexity O(V + E).

---

# Project Structure

```text
assignment3-graphs/
├── src/
│ ├── Vertex.java
│ ├── Edge.java
│ ├── Graph.java
│ ├── Experiment.java
│ └── Main.java
├── docs/
│ └── screenshots/
├── README.md
└── .gitignore
```

---

# Git Commit Examples

```bash
git commit -m "init: project structure"
git commit -m "feat(vertex): implemented Vertex class"
git commit -m "feat(edge): added Edge class"
git commit -m "feat(graph): implemented adjacency list"
git commit -m "feat(traversal): added BFS and DFS"
git commit -m "feat(experiment): added performance testing"
git commit -m "docs(readme): added analysis and results"
git commit -m "release: v1.0"
```
