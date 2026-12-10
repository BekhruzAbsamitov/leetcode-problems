package arrays_and_hashing.medium;

import java.util.*;

public class IntervalListIntersections {

    public int[][] intervalIntersection(int[][] a, int[][] b) {
        List<int[]> answer = new ArrayList<>();
        int i = 0, j = 0;
        while (i < a.length && j < b.length) {
            int s = Math.max(a[i][0], b[j][0]);
            int e = Math.min(a[i][1], b[j][1]);

            if (s <= e) {
                answer.add(new int[]{s, e});
            }

            if (a[i][1] < b[j][1]) {
                i++;
            } else {
                j++;
            }

        }
        return answer.toArray(new int[answer.size()][]);
    }

}
