import java.util.*;

public class Dijkstra {

    public static int[] run(Graph g, int start) {
        int[] dist = new int[g.V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[start] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.add(new int[]{start, 0});

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int node = current[0];
            int d = current[1];

            for (Edge e : g.adj.get(node)) {
                int newDist = d + e.weight;

                if (newDist < dist[e.to]) {
                    dist[e.to] = newDist;
                    pq.add(new int[]{e.to, newDist});
                }
            }
        }

        return dist;
    }
}