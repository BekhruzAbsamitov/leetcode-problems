package arrays_and_hashing.easy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PascalTriangle {
    public static void main(String[] args) {
        System.out.println(generate(5));
    }

    public static List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {
            List<Integer> currentRow = new ArrayList<>();

            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) {
                    currentRow.add(1);
                } else {
                    List<Integer> prevRow = triangle.get(i - 1);
                    currentRow.add(prevRow.get(j - 1) + prevRow.get(j));
                }
            }
            triangle.add(currentRow);
        }
        return triangle;
    }
}
