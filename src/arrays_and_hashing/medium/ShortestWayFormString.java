package arrays_and_hashing.medium;

public class ShortestWayFormString {

    public static void main(String[] args) {
        System.out.println(shortestWay("abc", "abcbc"));
    }

    public static int shortestWay(String source, String target) {

//        "abc"
//        "abcbc"
        int count = 1;
        int sourceIdx = -1;

        for (char c : target.toCharArray()) {
            sourceIdx = source.indexOf(c, sourceIdx + 1);

            if (sourceIdx == -1) {
                sourceIdx = source.indexOf(c);
                if (sourceIdx == -1) {
                    return -1;
                }
                count++;
            }
        }

        return count;
    }
}
