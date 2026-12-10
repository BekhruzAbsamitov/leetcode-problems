package arrays_and_hashing.medium;

import java.util.*;

public class SortCharactersByFrequency {

    public static void main(String[] args) {
        System.out.println(frequencySort("cccaaa"));
    }

    public static String frequencySort(String s) {
        Map<Character, Integer> freq = new HashMap<>();

        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        Queue<Map.Entry<Character, Integer>> queue =
                new PriorityQueue<>(Map.Entry.comparingByValue(Comparator.reverseOrder()));

        freq.entrySet().forEach(queue::offer);

        StringBuilder sb = new StringBuilder();
        while (!queue.isEmpty()) {
            Map.Entry<Character, Integer> poll = queue.poll();
            sb.repeat(String.valueOf(poll.getKey()), Math.max(0, poll.getValue()));

        }
        return sb.toString();
    }
}
