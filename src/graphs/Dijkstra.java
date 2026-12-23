package graphs;

import java.util.*;

public class Dijkstra {

    public static Map<Integer, Integer> shortestPath(int[][] edges, int n, int src) {
        Map<Integer, List<int[]>> adj = new HashMap<>();

        for (int i = 1; i <= n; i++) {
            adj.put(i, new ArrayList<>());
        }

        for (int[] edge : edges) {
            int s = edge[0], d = edge[1], w = edge[2];
            adj.get(s).add(new int[]{d, w});
        }

        Map<Integer, Integer> shortest = new HashMap<>();
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(n2 -> n2[0]));
        minHeap.offer(new int[]{0, src});

        while (!minHeap.isEmpty()) {
            int[] cur = minHeap.poll();
            int w1 = cur[0], n1 = cur[1];

            if (shortest.containsKey(n1)) {
                continue;
            }

            shortest.put(n1, w1);
            for (int[] pair : adj.get(n1)) {
                int n2 = pair[0], w2 = pair[1];
                if (!shortest.containsKey(n2)) {
                    minHeap.offer(new int[]{w2 + w1, n2});
                }
            }
        }

        return shortest;
    }
}
