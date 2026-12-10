package arrays_and_hashing.easy;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class SentenceSimilarity {

    public static void main(String[] args) {

    }

    public static boolean areSentencesSimilar(String[] sentence1, String[] sentence2, List<List<String>> similarPairs) {
        if (sentence1.length != sentence2.length) {
            return false;
        }

        Set<String> set = new HashSet<>();
        for (List<String> pair : similarPairs) {
            set.add(pair.get(0) + "#" + pair.get(1));
        }

        for (int i = 0; i < sentence1.length; i++) {
            String w1 = sentence1[i];
            String w2 = sentence2[i];

            if (w1.equals(w2) || w2.equals(w1)) {
                continue;
            }

            if(!set.contains(w1 + "#" + w2) || !set.contains(w2 + "#" + w1)) {
                return false;
            }
        }

        return true;


    }
}
