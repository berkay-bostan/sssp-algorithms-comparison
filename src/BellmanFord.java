import java.util.*;

public class BellmanFord {

    public static int[] run(Graph g, int start) {
        int[] dist = new int[g.V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[start] = 0;

        for (int i = 0; i < g.V - 1; i++) {
            for (int u = 0; u < g.V; u++) {
                for (Edge e : g.adj.get(u)) {
                    if (dist[u] != Integer.MAX_VALUE && dist[u] + e.weight < dist[e.to]) {
                        dist[e.to] = dist[u] + e.weight;
                    }
                }
            }
        }

        return dist;
    }
}