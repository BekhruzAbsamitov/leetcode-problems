package graphs;

import java.util.ArrayDeque;
import java.util.Deque;

public class ShortestPathInBinaryMatrix {

    private static final int[][] DIST = {
            { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 },
            { 1, 1 }, { 1, -1 }, { -1, -1 }, { -1, 1 }
    };

    public int shortestPathBinaryMatrix(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        if (grid[0][0] == 1 || grid[rows - 1][cols - 1] == 1) {
            return -1;
        }

        boolean[][] visited = new boolean[rows][cols];
        Deque<int[]> queue = new ArrayDeque<>();

        queue.offer(new int[2]);
        visited[0][0] = true;

        int pathLength = 1;

        while (!queue.isEmpty()) {
            int queueLength = queue.size();
            for (int i = 0; i < queueLength; i++) {
                int[] cell = queue.poll();
                int r = cell[0], c = cell[1];

                if (r == rows - 1 && c == cols - 1) {
                    return pathLength;
                }

                for (int[] d : DIST) {
                    int nr = r + d[0], nc = c + d[1];
                    if (Math.min(nr, nc) < 0 || nr == rows || nc == cols || visited[nr][nc]
                            || grid[nr][nc] == 1) {
                        continue;
                    }
                    queue.offer(new int[] { nr, nc });
                    visited[nr][nc] = true;
                }
            }

            pathLength++;
        }
        return -1;
    }
}
