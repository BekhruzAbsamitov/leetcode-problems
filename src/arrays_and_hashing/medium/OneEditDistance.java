package arrays_and_hashing.medium;

public class OneEditDistance {

    public static void main(String[] args) {
        System.out.println(isOneEditDistance("c", "c"));
    }

    public static boolean isOneEditDistance(String s, String t) {

        if (s.length() > t.length()) {
            return isOneEditDistance(t, s);
        }
        int n = s.length(), m = t.length();
        if (m - n > 1) return false;

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) != t.charAt(i)) {
                if (n == m) {
                    return s.substring(i + 1).equals(t.substring(i + 1));
                }
                return s.substring(i).equals(t.substring(i + 1));
            }
        }
        return m - n == 1;
    }
}
