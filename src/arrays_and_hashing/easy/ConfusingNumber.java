package arrays_and_hashing.easy;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ConfusingNumber {

    public static void main(String[] args) {

    }

    public static boolean confusingNumber(int n) {
        int original = n;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 0);
        map.put(1, 1);
        map.put(6, 9);
        map.put(8, 8);
        map.put(9, 6);

        int rotatedNumber = 0;

        while (n > 0) {
            int lastDigit = n % 10;
            if (!map.containsKey(lastDigit)) {
                return false;
            }

            rotatedNumber = rotatedNumber * 10 + map.get(lastDigit);
            n = n / 10;
        }
        return original != rotatedNumber;
    }
}
