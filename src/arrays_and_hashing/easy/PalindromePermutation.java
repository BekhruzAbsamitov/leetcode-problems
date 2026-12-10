package arrays_and_hashing.easy;

import java.util.HashSet;
import java.util.Set;

public class PalindromePermutation {

    public static void main(String[] args) {
        System.out.println(canPermutePalindrome("all"));
    }

    public static boolean canPermutePalindrome(String s) {
        Set<Character> unpairedChar = new HashSet<>();

        for (int i = 0; i < s.length(); i++) {
            if (unpairedChar.contains(s.charAt(i))) {
                unpairedChar.remove(s.charAt(i));
            } else {
                unpairedChar.add(s.charAt(i));
            }
        }

        return unpairedChar.size() <= 1;
    }

}
