package arrays_and_hashing.easy;

import java.util.*;

public class KthDistinctStringinanArray {

    public static void main(String[] args) {
        System.out.println(kthDistinct(new String[]{"d", "b", "c", "b", "c", "a"}, 2));
    }


    public static String kthDistinct(String[] arr, int k) {

        Map<String, Integer> freq = new HashMap<>();

        for (String num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        for (String str : arr) {
            if (freq.get(str) == 1) {
                k--;
                if (k == 0) {
                    return str;
                }
            }
        }
        return "";

    }

}
