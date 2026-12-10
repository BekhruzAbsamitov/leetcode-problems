package arrays_and_hashing.easy;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class Heap {

    List<Integer> heap;

    public Heap() {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        int[] nums = new int[100];
        heap = new ArrayList<>();
        heap.add(0);
    }

    public void push(int val) {
        heap.add(val);
        int i = heap.size() - 1;

        while (i > 1 && heap.get(i) < heap.get(i / 2)) {
            int temp = heap.get(i);
            heap.set(i, heap.get(i / 2));
            heap.set(i / 2, temp);
            i = i / 2;
        }
    }

    public int pop() {

        if (heap.size() == 1) {
            // return null;
        }
        if (heap.size() == 2) {
            return heap.removeLast(); // equivalent to heap.remove(1)
        }
        int res = heap.get(1);
        heap.set(1, heap.removeLast());
        int i = 1;

        while (2 * i < heap.size()) {

            if (2 * i + 1 < heap.size() && heap.get(2 * i + 1) < heap.get(2 * i) && heap.get(i) > heap.get(2 * i + 1)) {
                int tmp = heap.get(i);
                heap.set(i, heap.get(2 * i + 1));
                heap.set(2 * i + 1, tmp);
                i = 2 * i + 1;
            } else if (heap.get(i) > heap.get(2 * i)) {
                int tmp = heap.get(i);
                heap.set(i, heap.get(2 * i));
                heap.set(2 * i, tmp);
                i = 2 * i;
            } else {
                break;
            }

        }
        return res;
    }


}
