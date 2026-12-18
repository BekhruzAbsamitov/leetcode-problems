package graphs;

import java.util.ArrayDeque;
import java.util.Deque;

public class RottingOranges {

    private static final int[][] DIST = {
            { -1, 0 }, { 1, 0 }, { 0, 1 }, { 0, -1 }
    };

    public int orangesRotting(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        Deque<int[]> queue = new ArrayDeque<>();
        int freshOranges = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 2) {
                    queue.offer(new int[] { i, j });
                } else if (grid[i][j] == 1) {
                    freshOranges++;
                }
            }
        }

        int minutes = 0;
        while (!queue.isEmpty() && freshOranges > 0) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                int[] cell = queue.poll();
                int r = cell[0], c = cell[1];

                for (int[] d : DIST) {
                    int nr = r + d[0], nc = c + d[1];

                    if (nr < 0 || nr >= rows || nc < 0 || nc >= cols || grid[nr][nc] != 1) {
                        continue;
                    }

                    grid[nr][nc] = 2;
                    freshOranges--;
                    queue.offer(new int[] { nr, nc });
                }
            }
            minutes++;
        }

        return freshOranges > 0 ? -1 : minutes;
    }
}
