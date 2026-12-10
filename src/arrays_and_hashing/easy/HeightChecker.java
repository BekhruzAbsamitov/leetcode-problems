package arrays_and_hashing.easy;

import java.util.Arrays;

public class HeightChecker {

    public int heightChecker(int[] heights) {
        int[] counts = new int[101];
        for (int height : heights) {
            counts[height]++;
        }

        int mismatches = 0;
        int expectedHeight = 1;

        for (int height : heights) {

            while (counts[expectedHeight] == 0) {
                expectedHeight++;
            }

            if (expectedHeight != height) {
                mismatches++;
            }

            counts[expectedHeight]--;
        }

        return mismatches;
    }

}
