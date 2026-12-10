package arrays_and_hashing.easy;

import java.util.Arrays;
import java.util.Comparator;

public class MaximumAverageSubArrI {

    public static void main(String[] args) {
        System.out.println(findMaxAverage(new int[]{0, 1, 1, 3, 3}, 4));
    }

    public static double findMaxAverage(int[] nums, int k) {
        double maxAvg = 0;
        if (nums.length == 1) {
            return (double) nums[0];
        }
        for (int i = 0; i <= nums.length - k; i++) {
            maxAvg = Math.max(average(nums, i, k), maxAvg);
        }
        return maxAvg;
    }

    static double average(int[] nums, int start, int k) {
        int sum = 0;
        System.out.println(start + " " + k);
        for (int i = start; i < start + k; i++) {
            sum += nums[i];
        }
        return (double) sum / k;
    }
}
