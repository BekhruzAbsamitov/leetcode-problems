package sliding_window;

public class MaximumAverageSubArrI {

    public static void main(String[] args) {
        System.out.println(findMaxAverage(new int[]{1, 12, -5, -6, 50, 3}, 4)); // 12.75
    }

    // Fixed-size sliding window: add the element entering the window and
    // subtract the one leaving it, so each window sum costs O(1).
    // O(n) time, O(1) space.
    public static double findMaxAverage(int[] nums, int k) {
        int sum = 0;
        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }

        int maxSum = sum;
        for (int R = k; R < nums.length; R++) {
            sum += nums[R] - nums[R - k];
            maxSum = Math.max(maxSum, sum);
        }
        return (double) maxSum / k;
    }
}
