package arrays_and_hashing.medium;

import java.util.*;

public class FirstUnique {

    private final Queue<Integer> queue;
    private final Map<Integer, Integer> countMap;

    public FirstUnique(int[] nums) {
        this.queue = new LinkedList<>();
        this.countMap = new HashMap<>();

        for (int num : nums) {
            add(num);
        }
    }

    public int showFirstUnique() {
        while (!queue.isEmpty() && countMap.get(queue.peek()) > 1) {
            queue.poll();
        }

        return queue.isEmpty() ? -1 : queue.peek();
    }

    public void add(int value) {
        countMap.put(value, countMap.getOrDefault(value, 0) + 1);
        queue.add(value);
    }
}
