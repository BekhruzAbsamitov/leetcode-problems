package arrays_and_hashing.medium;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class FindSmallestCommonElement {

    public static int smallestCommonElement(int[][] mat) {
        int result = Integer.MAX_VALUE;

        int n = mat.length;

        Map<Integer, Integer> map = new HashMap<>();

        for (int[] row : mat) {
            for (int col : row) {
                int count = map.merge(col, 1, Integer::sum);
                if (count == n) {
                    result = Math.min(result, col);
                }
            }
        }

        return result == Integer.MAX_VALUE ? -1 : result;
    }
}
