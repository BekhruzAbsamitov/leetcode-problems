package arrays_and_hashing.medium;

import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Random;

public class KClosestPointToOrigin {

    private final Random rand = new Random();


    public int[][] kClosest(int[][] points, int k) {

        PriorityQueue<int[]> queue = new PriorityQueue<>((a, b) -> Integer.compare(dist(a), dist(b)));

        for (int[] point : points) {
            queue.offer(point);
        }

        int[][] res = new int[k][2];
        for (int i = 0; i < k; i++) {
            res[i] = queue.poll();
        }

        quickSelect(points, 0, points.length - 1, k);
        return Arrays.copyOfRange(points, 0, k);
    }


    int dist(int[] p) {
        return p[0] * p[0] + p[1] * p[1];
    }

    private void quickSelect(int[][] points, int left, int right, int k) {
        if (left >= right) return;

        // Randomized pivot to avoid O(N^2) worst-case on pre-sorted inputs
        int pivotIndex = left + rand.nextInt(right - left + 1);
        swap(points, pivotIndex, right);

        int partitionIndex = partition(points, left, right);

        if (partitionIndex == k) {
            return;
        } else if (partitionIndex > k) {
            quickSelect(points, left, partitionIndex - 1, k);
        } else {
            quickSelect(points, partitionIndex + 1, right, k);
        }
    }

    private int partition(int[][] points, int left, int right) {
        int pivotDist = distSquared(points[right]);
        int i = left;

        for (int j = left; j < right; j++) {
            if (distSquared(points[j]) <= pivotDist) {
                swap(points, i, j);
                i++;
            }
        }
        swap(points, i, right);
        return i;
    }

    private int distSquared(int[] point) {
        return point[0] * point[0] + point[1] * point[1];
    }

    private void swap(int[][] points, int i, int j) {
        int[] temp = points[i];
        points[i] = points[j];
        points[j] = temp;
    }
}
