package graphs;

import trees.UnionFind;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class Kruskal {

    public List<int[]> mst(int[][] edges, int n) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((n1, n2) -> n1[0] - n2[0]);

        for (int[] edge : edges) {
            int n1 = edge[0], n2 = edge[1], weight = edge[2];
            pq.add(new int[]{weight, n1, n2});
        }

        UnionFind unionFind = new UnionFind(n);
        List<int[]> mst = new ArrayList<>();
        while (mst.size() < n - 1) {
            int[] cur = pq.poll();
            int w1 = cur[0], n1 = cur[1], n2 = cur[2];
            if (!unionFind.union(n1, n2)) continue;
            mst.add(new int[]{n1, n2});


        }

        return mst;
    }

}
