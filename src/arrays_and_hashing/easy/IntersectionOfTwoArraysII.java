package arrays_and_hashing.easy;

import java.util.*;

public class IntersectionOfTwoArraysII {

    public int[] intersect(int[] nums1, int[] nums2) {

        Map<Integer, Integer> map = new HashMap<>();
        for (int value : nums1) {
            map.put(value, map.getOrDefault(value, 0) + 1);
        }

        int k = 0;
        for (int j : nums2) {
            if (map.containsKey(j) && map.get(j) > 0) {
                map.put(j, map.get(j) - 1);
                nums1[k] = j;
                k++;
            }
        }

        return Arrays.copyOfRange(nums1, 0, k);
    }
}
