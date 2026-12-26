package graphs;

import java.util.*;

public class TopologicalSort {

    // Given a directed acyclical graph, return a valid
    // topological ordering of the graph.
    public List<Integer> topologicalSort(int[][] edges, int n) {

        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int i = 1; i <= n; i++) {
            adj.put(i, new ArrayList<>());
        }

        for (int[] edge : edges) {
            int src = edge[0];
            int dest = edge[1];
            adj.get(src).add(dest);
        }

        List<Integer> topSort = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();

        for (int i = 1; i <= n; i++) {
            dfs(i, adj, visited, topSort);
        }

        Collections.reverse(topSort);
        return topSort;
    }

    void dfs(int src, Map<Integer, List<Integer>> adj, Set<Integer> visited, List<Integer> topologicalSort) {
        if (visited.contains(src)) return;

        visited.add(src);

        for (int neighbor : adj.get(src)) {
            dfs(neighbor, adj, visited, topologicalSort);
        }
        topologicalSort.add(src);
    }

    List<Integer> topologicalSortKahn(int[][] edges, int numCourses) {

        List<List<Integer>> dependentsByPrereq = new ArrayList<>(numCourses);
        for (int course = 0; course < numCourses; course++) {
            dependentsByPrereq.add(new ArrayList<>());
        }

        int[] remainingPrereqs = new int[numCourses];

        for (int[] edge : edges) {
            int prereq = edge[0];
            int dependent = edge[1];
            dependentsByPrereq.get(prereq).add(dependent);
            remainingPrereqs[dependent]++;
        }

        Deque<Integer> readyQueue = new ArrayDeque<>();
        for (int course = 0; course < numCourses; course++) {
            if (remainingPrereqs[course] == 0) {
                readyQueue.offer(course);
            }
        }

        List<Integer> topologicalSort = new ArrayList<>();
        while (!readyQueue.isEmpty()) {
            int completedCourse = readyQueue.poll();
            topologicalSort.add(completedCourse);

            for (int nextCourse : dependentsByPrereq.get(completedCourse)) {
                remainingPrereqs[nextCourse]--;
                if (remainingPrereqs[nextCourse] == 0) {
                    readyQueue.offer(nextCourse);
                }
            }
        }

        return topologicalSort.size() == numCourses ? topologicalSort : new ArrayList<>();


    }
}
