package graphs;

import java.util.*;

public class FindIfPathExistsInGraph {

    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int a = edge[0];
            int b = edge[1];

            adj.get(a).add(b);
            adj.get(b).add(a);
        }

        boolean[] visited = new boolean[n];

        return dfs(source, destination, visited, adj);
    }

    boolean dfs(int src, int dest, boolean[] visited, List<List<Integer>> adj) {
        if (src == dest) {
            return true;
        }
        visited[src] = true;

        for (Integer next : adj.get(src)) {
            if (!visited[next]) {
                boolean temp = dfs(next, dest, visited, adj);
                if (temp)
                    return true;
            }
        }

        return false;
    }
}
