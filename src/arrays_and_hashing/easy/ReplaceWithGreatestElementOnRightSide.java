package arrays_and_hashing.easy;

public class ReplaceWithGreatestElementOnRightSide {


    public int[] replaceElements(int[] arr) {
        int n = arr.length;
        int rightMax = -1;
        for(int i = n - 1; i >= 0; i--) {
            int currentValue = arr[i];
            arr[i] = rightMax;
            rightMax = Math.max(rightMax, currentValue);
        }

        return arr;
    }

}
