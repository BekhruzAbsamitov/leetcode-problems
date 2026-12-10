package arrays_and_hashing.medium;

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

            if (set.contains(ch)) {
                L = R;
            } else {
                set.add(ch);
            }
        }
        return maxLength;

    }

}
