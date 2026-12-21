package graphs;

import java.util.ArrayDeque;
import java.util.Deque;

public class _01Matrix {
    private final int[][] DIST = {
            { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 }
    };

    public int[][] updateMatrix(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;

        int[][] dist = new int[rows][cols];
        Deque<int[]> queue = new ArrayDeque<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (mat[r][c] == 0) {
                    dist[r][c] = 0;
                    queue.offer(new int[] { r, c });
                } else {
                    dist[r][c] = -1;
                }
            }
        }

        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int r = cell[0], c = cell[1];

            for (int[] d : DIST) {
                int nr = r + d[0], nc = c + d[1];

                if (nr < 0 || nr >= rows || nc < 0 || nc >= cols || dist[nr][nc] != -1) {
                    continue;
                }

                dist[nr][nc] = dist[r][c] + 1;
                queue.offer(new int[] { nr, nc });
            }
        }

        return dist;
    }
}
