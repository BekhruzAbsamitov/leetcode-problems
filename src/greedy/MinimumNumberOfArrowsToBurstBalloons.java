package greedy;

import java.util.Arrays;

public class MinimumNumberOfArrowsToBurstBalloons {

    public int findMinArrowShots(int[][] points) {

        // 1 -> 6
        //  2 ->  8
        //       7 -> 12
        //          10 -> 16

        Arrays.sort(points, (a, b) -> Integer.compare(a[1], b[1]));
        int count = 1;
        int arrowPosition = points[0][1];

        for (int i = 1; i < points.length; i++) {
            if (points[i][0] > arrowPosition) {
                count++;
                arrowPosition = points[i][1];
            }
        }

        return count;
    }
}
