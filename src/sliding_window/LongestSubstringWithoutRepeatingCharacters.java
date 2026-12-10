package sliding_window;

import java.util.*;

public class LongestSubstringWithoutRepeatingCharacters {

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("eea"));
    }

    public static int lengthOfLongestSubstring(String s) {

        int n = s.length();
        Set<Character> set = new HashSet<>();
        int L = 0;
        int maxLength = 0;
        for (int R = 0; R < n; R++) {
            char ch = s.charAt(R);

            // Shrink the window from the left until ch is no longer in it.
            while (set.contains(ch)) {
                set.remove(s.charAt(L));
                L++;
            }
            set.add(ch);
            maxLength = Math.max(maxLength, R - L + 1);
        }
        return maxLength;

    }

}
