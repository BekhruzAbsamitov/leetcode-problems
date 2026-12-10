package intervals;

import java.util.*;

public class InsertInterval {

    public static void main(String[] args) {
        int[][] result = insert(new int[][]{{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}}, new int[]{4, 8});
        System.out.println(Arrays.deepToString(result)); // [[1, 2], [3, 10], [12, 16]]
    }

    // The intervals are sorted and don't overlap, so one pass is enough:
    // copy the intervals that end before the new one, merge the ones that overlap it, then copy the rest.
    public static int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        int i = 0, n = intervals.length;
        int start = newInterval[0], end = newInterval[1];

        while (i < n && intervals[i][1] < start) {
            result.add(intervals[i++]);
        }
        while (i < n && intervals[i][0] <= end) {
            start = Math.min(start, intervals[i][0]);
            end = Math.max(end, intervals[i][1]);
            i++;
        }
        result.add(new int[]{start, end});
        while (i < n) {
            result.add(intervals[i++]);
        }
        return result.toArray(new int[0][]);
    }
}
