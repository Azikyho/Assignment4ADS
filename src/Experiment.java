public class Experiment {

    public void runTraversals(Graph g) {

        long startBFS = System.nanoTime();
        g.bfs(0);
        long endBFS = System.nanoTime();

        long bfsTime = endBFS - startBFS;

        long startDFS = System.nanoTime();
        g.dfs(0);
        long endDFS = System.nanoTime();

        long dfsTime = endDFS - startDFS;

        System.out.println("BFS Time: " + bfsTime + " ns");
        System.out.println("DFS Time: " + dfsTime + " ns");
    }

    public void runMultipleTests() {

        System.out.println("\nSMALL GRAPH");
        Graph small = createGraph(10);
        runTraversals(small);

        System.out.println("\nMEDIUM GRAPH");
        Graph medium = createGraph(30);
        runTraversals(medium);

        System.out.println("\nLARGE GRAPH");
        Graph large = createGraph(100);
        runTraversals(large);
    }

    public void printResults() {
        System.out.println("\nExperiments completed.");
    }

    private Graph createGraph(int size) {

        Graph g = new Graph();

        for (int i = 0; i < size; i++) {
            g.addVertex(new Vertex(i));
        }

        for (int i = 0; i < size - 1; i++) {
            g.addEdge(i, i + 1);
        }

        return g;
    }
}