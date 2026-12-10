package arrays_and_hashing.easy;

import java.util.HashMap;
import java.util.Map;

public class FindMissingandRepeatedValues {

    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int n = grid.length;
        int N = n * n;
        int[] count = new int[N + 1];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                count[grid[i][j]]++;
            }
        }

        int a = -1;
        int b = 0;
        for (int i = 1; i <= N; i++) {
            if (count[i] == 0) b = i;
            if (count[i] == 2) a = i;
        }
        return new int[]{a, b};
    }
}
