package arrays_and_hashing.easy;

import java.util.Arrays;

public class ContainsDuplicates {


    public boolean containsDuplicate(int[] nums) {
        int sum = Arrays.stream(nums).sum();
        return Arrays.stream(nums).distinct().count() < nums.length;
    }
}
