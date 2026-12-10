package arrays_and_hashing.easy;

import java.util.HashSet;
import java.util.Set;

public class SlidingWindow {

    boolean closeDuplicatesBruteForce(int[] nums, int k) {
        for (int L = 0; L < nums.length; L++) {
            for (int R = L + 1; R < Math.min(nums.length, k + L); R++) {
                if (nums[R] == nums[L]) {
                    return true;
                }
            }
        }
        return false;
    }


    boolean closeDuplicates(int[] nums, int k) {
        Set<Integer> window = new HashSet<>();

        int L = 0;
        for (int R = 0; R < nums.length; R++) {
            if (R - L + 1 > k) {
                window.remove(nums[L]);
                L++;
            }

            if (window.contains(nums[R])) {
                return true;
            }
            window.add(nums[R]);
        }

        return false;
    }


    int longestSubarray(int[] nums, int k) {
        int windowLength = 0;
        int L = 0;

        for (int R = 0; R < nums.length; R++) {
            if (nums[R] != nums[L]) {
                L = R;
            }

            windowLength = Math.max(windowLength, R - L + 1);

        }
        return windowLength;
    }

    int shortestSubarray(int[] nums, int target) {
        int L = 0, totalSum = 0;
        int length = Integer.MAX_VALUE;

        for(int R = 0; R < nums.length; R++) {
            totalSum += nums[R];
            while (totalSum >= target) {
                length = Math.min(R - L + 1, length);
                totalSum -= nums[R];
                L++;
            }
        }

        if (length == Integer.MAX_VALUE) {
            return 0;
        }

        return length;
    }
}
