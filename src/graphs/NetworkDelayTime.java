package graphs;

import java.util.*;

public class NetworkDelayTime {

    public int networkDelayTime(int[][] times, int n, int k) {

        List<List<int[]>> adj = new ArrayList<>(n + 1);

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : times) {
            int s = edge[0], d = edge[1], w = edge[2];
            adj.get(s).add(new int[]{d, w});
        }

        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        PriorityQueue<int[]> minHead = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        minHead.offer(new int[]{0, k});

        while (!minHead.isEmpty()) {
            int[] curr = minHead.poll();

            int node = curr[1];
            int time = curr[0];

            if (time > dist[node]) {
                continue;
            }

            for (int[] edge : adj.get(node)) {
                int next = edge[0];
                int weight = edge[1];
                int nextTime = weight + time;

                if (nextTime < dist[next]) {
                    dist[next] = nextTime;
                    minHead.offer(new int[]{nextTime, next});
                }
            }
        }

        int maxTime = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                return -1;
            } else {
                maxTime = Math.max(dist[i], maxTime);
            }
        }

        return maxTime;

    }
}
