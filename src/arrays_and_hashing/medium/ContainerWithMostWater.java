package arrays_and_hashing.medium;

public class ContainerWithMostWater {

    public static void main(String[] args) {
        System.out.println(maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}));
    }

    public static int maxArea(int[] height) {
        int L = 0, R = height.length - 1;
        int maxWater = 0;

        while (L < R) {
            int h = Math.min(height[L], height[R]);
            maxWater = Math.max(maxWater, (R - L) * h);

            // Skip any walls that aren't taller than the current bottleneck 'h'
            while (L < R && height[L] <= h) L++;
            while (L < R && height[R] <= h) R--;
        }
        return maxWater;
    }
}
