package arrays_and_hashing.easy;

import java.util.Arrays;

public class ValidPalindrome {

    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        s = s.replaceAll("[^a-zA-Z0-9]", "");

        int L = 0, R = s.length() - 1;

        while (L < R) {
            if (s.charAt(L) != s.charAt(R)) {
                return false;
            }
            L++;
            R--;
        }
        return true;
    }

    boolean isPalindrome2(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {

            char leftChar = s.charAt(left);
            char rightChar = s.charAt(right);

            if (!isAlphanumeric(leftChar)) {
                left++;
            } else if (!isAlphanumeric(rightChar)) {
                right--;
            } else {
                if (toLowerCase(leftChar) != toLowerCase(rightChar)) {
                    return false;
                }
                left++;
                right--;
            }
        }

        return true;
    }

    private boolean isAlphanumeric(char s) {
        return (s >= 'A' && s <= 'Z') || (s >= 'a' && s <= 'z') || (s >= '0' && s <= '9');
    }

    private char toLowerCase(char c) {
        if (c >= 'A' && c <= 'Z') {
            return (char) (c + 'A');
        }

        return c;
    }

}
