package arrays_and_hashing.medium;

import java.util.Arrays;

public class ReverseWordsStringII {

    public static void main(String[] args) {
        char[] s = new char[]{'a', 'b', 'c', 'd', 'e', 'f'};
        reverseWords(s, 0, s.length - 1);
        System.out.println(Arrays.toString(s));
    }

    public void reverseWords(char[] s) {


        reverseWords(s, 0, s.length - 1);
        int space = 0;

        for (int i = 0; i < s.length; i++) {
            if (s[i] == ' ') {

                reverseWords(s, space, i - 1);
                i = i + 1;
                space = i;

            }
        }
        reverseWords(s, space, s.length - 1);
    }

    static void reverseWords(char[] s, int i, int j) {
        while (i < j) {
            char temp = s[i];
            s[i] = s[j];
            s[j] = temp;
            i++;
            j--;
        }
    }

}
