package arrays_and_hashing.easy;

import java.util.*;
import java.util.stream.Collectors;

public class MovingAverage {

    private Queue<Integer> queue;
    private double windowSum;
    private int capacity;

    public MovingAverage(int size) {
        this.capacity = size;
        this.queue = new ArrayDeque<>();
        this.windowSum = 0.0;
    }

    public double next(int val) {
        queue.offer(val);
        windowSum += val;

        if (queue.size() > capacity) {

            windowSum -= queue.poll();
        }

        return windowSum / queue.size();
    }

}
