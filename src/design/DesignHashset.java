package design;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class DesignHashset {

    private static final int BUCKET_SIZE = 26;
    private final List<LinkedList<Integer>> buckets;


    public DesignHashset() {
        buckets = new ArrayList<>(BUCKET_SIZE);
        for (int i = 0; i < BUCKET_SIZE; i++) {
            buckets.add(new LinkedList<>());
        }
    }

    private int hash(int key) {
        return key % BUCKET_SIZE;
    }

    public void add(int key) {
        int index = hash(key);
        if (!buckets.get(index).contains(key)) {
            buckets.get(index).add(key);
        }
    }

    public void remove(int key) {
        int index = hash(key);
        buckets.get(index).remove((Integer) key);
    }

    public boolean contains(int key) {
        int index = hash(key);
        return buckets.get(index).contains(key);
    }
}
