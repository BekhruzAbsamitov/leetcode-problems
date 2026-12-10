package arrays_and_hashing.easy;

import java.util.*;

public class CountingElements {

    public static void main(String[] args) {
        System.out.println(countElements(new int[]{1, 1, 2}));
    }

    public static int countElements(int[] arr) {
        Set<Integer> set = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {
            set.add(arr[i]);
        }
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (set.contains(arr[i] + 1)) {
                count++;
            }
        }

        return count;
    }
}
