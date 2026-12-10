package arrays_and_hashing.easy;

public class ScoreOfAString {

    public static int scoreOfString(String s) {
        int sum = 0;
        int len = s.length();
        for (int i = 1; i < len; i++) {
            sum += Math.abs(s.charAt(i) - s.charAt(i - 1));
        }
        return sum;
    }
}
