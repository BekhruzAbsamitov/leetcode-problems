package arrays_and_hashing.medium;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MaximumDistanceArrays {

    public static void main(String[] args) {
        List<List<Integer>> objects = new ArrayList<>();
        objects.add(List.of(1, 4));
        objects.add(List.of(0, 5));
//        objects.add(List.of(1, 2));
        System.out.println(maxDistance(objects));
    }

    public static int maxDistance(List<List<Integer>> arrays) {
        int minValue = arrays.getFirst().getFirst();
        int maxValue = arrays.getFirst().getLast();
        int maxDistance = 0;

        for (int i = 1; i < arrays.size(); i++) {
            List<Integer> currentArr = arrays.get(i);
            int currentMaxValue = currentArr.getLast();
            int currentMinValue = currentArr.getFirst();

            maxDistance = Math.max(maxDistance, Math.abs(currentMaxValue - minValue));
            maxDistance = Math.max(maxDistance, Math.abs(currentMinValue - maxValue));

            minValue = Math.max(minValue, currentMinValue);
            maxValue = Math.max(maxValue, currentMaxValue);

        }

        return maxDistance;
    }
}
