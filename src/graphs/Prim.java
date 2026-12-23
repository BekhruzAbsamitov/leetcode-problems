package graphs;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class Prim {

    public int primMST(int n, int[][] edges) {

        List<List<Edge>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int src = edge[0];
            int dst = edge[1];
            int weight = edge[2];

            adj.get(src).add(new Edge(dst, weight));
            adj.get(dst).add(new Edge(src, weight));
        }

        boolean[] inMST = new boolean[n];
        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a.weight));

        pq.offer(new Edge(0, 0));

        int totalCost = 0;
        int nodesAdded = 0;

        while (!pq.isEmpty() && nodesAdded < n) {
            Edge curr = pq.poll();

            int node = curr.to;
            int weight = curr.weight;

            if (inMST[node]) {
                continue;
            }

            inMST[node] = true;
            totalCost += weight;
            nodesAdded++;

            for (Edge edge : adj.get(node)) {
                if (!inMST[edge.to]) {
                    pq.offer(edge);
                }
            }
        }

        return nodesAdded == n ? totalCost : -1;

    }

    class Edge {
        int to;
        int weight;

        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }
}
