package arrays_and_hashing.easy;


class MyHashMap {

    private final Integer BUKET_SIZE = 31;
    private final Node[] buckets;

    private static class Node {
        int key;
        int value;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    public MyHashMap() {
        buckets = new Node[BUKET_SIZE];
    }

    private int hash(int key) {
        return key % BUKET_SIZE;
    }

    public void put(int key, int value) {
        int index = hash(key);
        Node current = buckets[index];

        if (current == null) {
            buckets[index] = new Node(key, value);
            return;
        }

        Node previous = null;
        while (current != null) {
            if (current.key == key) {
                current.value = value;
                return;
            }
            previous = current;
            current = current.next;
        }

        previous.next = new Node(key, value);
    }

    public int get(int key) {
        int index = hash(key);
        Node current = buckets[index];

        while (current != null) {
            if (current.key == key) {
                return current.value;
            }
            current = current.next;
        }

        return -1;
    }

    public void remove(int key) {
        int index = hash(key);
        Node current = buckets[index];

        if (current == null) return;

        if (current.key == key) {
            buckets[index] = current.next;
            return;
        }

        Node previous = current;
        current = current.next;

        while (current != null) {
            if (current.key == key) {
                previous.next = current.next;
                return;
            }

            previous = current;
            current = current.next;
        }
    }
}