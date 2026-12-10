package arrays_and_hashing.easy;

import java.util.HashMap;
import java.util.Map;

public class MaximumDifferenceBetweenEvenOddFrequency {


    public static int maxDifference(String s) {
        Map<Character, Integer> frequencies = new HashMap<>();
        int maxFrequency = Integer.MIN_VALUE;
        int minFrequency = Integer.MAX_VALUE;

        for (int i = 0; i < s.length(); i++) {
            frequencies.merge(s.charAt(i), 1, Integer::sum);
        }
        for (Integer value : frequencies.values()) {
            if (value % 2 == 1) {
                maxFrequency = Math.max(maxFrequency, value);
            } else {
                minFrequency = Math.min(minFrequency, value);
            }
        }

        return maxFrequency - minFrequency;
    }
}
