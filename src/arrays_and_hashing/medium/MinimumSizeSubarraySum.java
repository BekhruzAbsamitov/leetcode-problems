package arrays_and_hashing.medium;

import java.util.Arrays;
import java.util.Comparator;

public class MinimumSizeSubarraySum {

    public static void main(String[] args) {
        System.out.println(Arrays.equals(new int[]{2,1}, new int[]{1,2}));
    }

    public static int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int minLength = Integer.MAX_VALUE;
        int L = 0;
        int currentSum = 0;

        for (int R = 0; R < n; R++) {

            currentSum += nums[R];


            while (currentSum >= target) {
                minLength = Math.min(minLength, R - L + 1);

                currentSum -= nums[L];
                L++;
            }

        }

        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }
}
