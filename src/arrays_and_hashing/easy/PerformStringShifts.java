package arrays_and_hashing.easy;

public class PerformStringShifts {

    public static void main(String[] args) {
        System.out.println(stringShift("abc", new int[][]{{0, 1}, {1,2}}));
    }

    public static String stringShift(String s, int[][] shift) {
        for (int[] ints : shift) {
            if (ints[0] == 1) {
                s = right(s, ints[1]);
            } else {
                s = left(s, ints[1]);
            }
        }

        return s;
    }

    static String left(String s, int i) {
        String temp = s.substring(0, i);
        return s.substring(i) + temp;
    }

    static String right(String s, int i) {
        String temp = s.substring(s.length() - i);
        return temp + s.substring(0, s.length() - i);
    }
}
