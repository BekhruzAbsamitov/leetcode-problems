package arrays_and_hashing.easy;

import java.util.HashMap;
import java.util.Map;

public class MaximumNumberOfBalloons {

    public int maxNumberOfBalloons(String text) {
        int[] count = new int[26];

        for (char c : text.toCharArray()) {
            count[c - 'a']++;
        }

        int b = count['b' - 'a'];
        int a = count['a' - 'a'];
        int l = count['l' - 'a'] / 2;
        int o = count['o' - 'a'] / 2;
        int n = count['n' - 'a'];

        int maxInstances = b;
        maxInstances = Math.min(maxInstances, a);
        maxInstances = Math.min(maxInstances, l);
        maxInstances = Math.min(maxInstances, o);
        maxInstances = Math.min(maxInstances, n);

        return maxInstances;
    }
}
