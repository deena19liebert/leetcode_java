import java.util.*;

class Solution {
    public String frequencySort(String s) {
        Map<Character, Integer> counts = new HashMap<>();

        for (char c : s.toCharArray()) {
            counts.merge(c, 1, Integer::sum);
        }

        PriorityQueue<Map.Entry<Character, Integer>> heap = new PriorityQueue<>(
            (a, b) -> Integer.compare(b.getValue(), a.getValue())
        );

        heap.addAll(counts.entrySet());

        StringBuilder result = new StringBuilder();

        while (!heap.isEmpty()) {
            Map.Entry<Character, Integer> entry = heap.poll();

            for (int i = 0; i < entry.getValue(); i++) {
                result.append(entry.getKey());
            }
        }

        return result.toString();
    }
}