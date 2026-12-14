package backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Subset {


    List<List<Integer>> subsetsWithoutDuplicates(int[] nums) {
        List<List<Integer>> subsets = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        helper(0, nums, current, subsets);
        return subsets;
    }

    void helper(int i, int[] nums, List<Integer> current, List<List<Integer>> subsets) {
        if (i >= nums.length) {
            subsets.add(new ArrayList<>(current));
            return;
        }

        current.add(nums[i]);
        helper(i + 1, nums, current, subsets);
        current.removeLast();
        helper(i + 1, nums, current, subsets);
    }

    List<List<Integer>> subsetsWithDuplicates(int[] nums) {
        Arrays.sort(nums);
        List<Integer> curSet = new ArrayList<>();
        List<List<Integer>> subsets = new ArrayList<>();
        helper2(0, nums, curSet, subsets);
        return subsets;
    }

    void helper2(int i, int[] nums, List<Integer> curSet, List<List<Integer>> subsets) {
        if (i >= nums.length) {
            subsets.add(new ArrayList<>(curSet));
            return;
        }

        curSet.add(nums[i]);
        helper2(i + 1, nums, curSet, subsets);
        curSet.removeLast();

        while (i + 1 < nums.length && nums[i] == nums[i + 1]) {
            i++;
        }
        helper2(i + 1, nums, curSet, subsets);
    }

}
