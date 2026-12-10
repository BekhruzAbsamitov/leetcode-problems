package arrays_and_hashing.medium;

public class AppendCharactersToStringToMakeSubsequence {
    public static void main(String[] args) {
        System.out.println(appendCharacters("caaat", "cat"));
    }

    public static int appendCharacters(String s, String t) {
        int j = 0;
        for(int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == t.charAt(j)) {
                j++;
            }
        }
        return t.length() - j;
    }
}
