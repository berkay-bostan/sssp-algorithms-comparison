import java.util.*;

public class Main {

    public static void main(String[] args) {

        int[] sizes = {100, 1000, 5000};
        int[] edges = {500, 5000, 20000};

        for (int i = 0; i < sizes.length; i++) {

            int V = sizes[i];
            int E = edges[i];

            System.out.println("\nGraph Size: " + V + " nodes, " + E + " edges");

            Graph g = generateRandomGraph(V, E);

            // Dijkstra
            long start = System.nanoTime();
            Dijkstra.run(g, 0);
            long end = System.nanoTime();
            long dijkstraTime = end - start;

            // Bellman-Ford
            start = System.nanoTime();
            BellmanFord.run(g, 0);
            end = System.nanoTime();
            long bellmanTime = end - start;

            System.out.println("Dijkstra Time: " + dijkstraTime);
            System.out.println("Bellman Time: " + bellmanTime);
        }
    }

    public static Graph generateRandomGraph(int V, int E) {
        Graph g = new Graph(V);
        Random rand = new Random();

        for (int i = 0; i < E; i++) {
            int u = rand.nextInt(V);
            int v = rand.nextInt(V);
            int w = rand.nextInt(10) + 1;

            g.addEdge(u, v, w);
        }

        return g;
    }
}