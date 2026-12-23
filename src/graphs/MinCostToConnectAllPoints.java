package graphs;

import java.util.*;

import java.util.*;

public class MinCostToConnectAllPoints {

    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        boolean[] inMST = new boolean[n];

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[] { 0, 0 });

        int totalCost = 0;
        int pointsAdded = 0;

        while (!pq.isEmpty() && pointsAdded < n) {
            int[] curr = pq.poll();

            int cost = curr[0];
            int point = curr[1];

            if (inMST[point]) {
                continue;
            }

            inMST[point] = true;
            totalCost += cost;
            pointsAdded++;

            for (int next = 0; next < n; next++) {
                if (!inMST[next]) {
                    int distance = Math.abs(points[point][0] - points[next][0])
                            + Math.abs(points[point][1] - points[next][1]);
                    pq.offer(new int[] { distance, next });
                }
            }
        }

        return totalCost;
    }
}
