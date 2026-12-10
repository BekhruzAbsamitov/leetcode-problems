package arrays_and_hashing.easy;

public class ValidAnagram {

    public static void main(String[] args) {
        System.out.println(isAnagram("fe", "ja"));
    }

    public static boolean isAnagram(String s, String t) {
        char[] arr1 = s.toCharArray();
        char[] arr2 = t.toCharArray();
        int sum1 = 0, sum2 = 0;

        if (arr1.length != arr2.length) return false;

        for (int i = 0; i < arr1.length; i++) {
            sum1 += arr1[i];
            sum2 += arr2[i];
        }
        return sum1 == sum2;
    }

}
