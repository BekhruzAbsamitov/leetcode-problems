package arrays_and_hashing;

import java.util.Arrays;

public class Solution {

    public int solution(int[] A) {
        int n = A.length;
        int max = Integer.MIN_VALUE;
        Arrays.sort(A);
        for (int i = 0; i < n; i++) {
            if (A[i] > max) {
                max = A[i];
            }
        }
        if (max <= 0) {
            return 1;
        }
        return max + 1;
    }
}
