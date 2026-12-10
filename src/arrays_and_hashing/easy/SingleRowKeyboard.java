package arrays_and_hashing.easy;

public class SingleRowKeyboard {

    public static void main(String[] args) {
        System.out.println(calculateTime("pqrstuvwxyzabcdefghijklmno", "neetcode"));
    }

    public static int calculateTime(String keyboard, String word) {
        int result = 0;
        int[] charIndices = new int[26];
        for (int i = 0; i < keyboard.length(); i++) {
            charIndices[keyboard.charAt(i) - 'a'] = i;
        }

        int currentPosition = 0;
        int nextPosition = 0;
        for (int i = 0; i < word.length(); i++) {
            nextPosition = charIndices[word.charAt(i) - 'a'];
            result += Math.abs(nextPosition - currentPosition);
            currentPosition = nextPosition;
        }
        return result;
    }
}
