package arrays_and_hashing.medium;

public class MaxProductSubarray {

    public static void main(String[] args) {
        maxProduct(new int[]{2, 3, -2, 0, 4});
    }

    static int maxProduct(int[] nums) {

        int curMin = 1, curMax = 1;
        int res = nums[0];

        for (int n : nums) {
            int temp = curMax * n;
            curMax = Math.max(n * curMax, Math.max(n * curMin, n));
            curMin = Math.min(temp, Math.min(n * curMin, n));

            res = Math.max(res, curMax);
            System.out.println("Min: " + curMin + ", Max: " + curMax + ", res: " + res);
        }

        return res;
    }
}
