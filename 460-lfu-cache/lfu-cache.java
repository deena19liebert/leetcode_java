import java.util.*;

class LFUCache {
    private final int capacity;
    private int minimumFrequency;
    private final Map<Integer, Integer> valueByKey;
    private final Map<Integer, Integer> frequencyByKey;
    private final Map<Integer, LinkedHashSet<Integer>> keysByFrequency;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        this.minimumFrequency = 0;
        this.valueByKey = new HashMap<>();
        this.frequencyByKey = new HashMap<>();
        this.keysByFrequency = new HashMap<>();
    }

    public int get(int key) {
        if (!valueByKey.containsKey(key)) {
            return -1;
        }

        increaseFrequency(key);
        return valueByKey.get(key);
    }

    public void put(int key, int value) {
        if (capacity == 0) {
            return;
        }

        if (valueByKey.containsKey(key)) {
            valueByKey.put(key, value);
            increaseFrequency(key);
            return;
        }

        if (valueByKey.size() == capacity) {
            evictLeastFrequentlyUsed();
        }

        valueByKey.put(key, value);
        frequencyByKey.put(key, 1);
        keysByFrequency.computeIfAbsent(1, frequency -> new LinkedHashSet<>()).add(key);
        minimumFrequency = 1;
    }

    private void increaseFrequency(int key) {
        int frequency = frequencyByKey.get(key);
        keysByFrequency.get(frequency).remove(key);

        if (keysByFrequency.get(frequency).isEmpty()) {
            keysByFrequency.remove(frequency);

            if (minimumFrequency == frequency) {
                minimumFrequency++;
            }
        }

        frequencyByKey.put(key, frequency + 1);
        keysByFrequency.computeIfAbsent(frequency + 1, next -> new LinkedHashSet<>()).add(key);
    }

    private void evictLeastFrequentlyUsed() {
        LinkedHashSet<Integer> leastFrequentKeys = keysByFrequency.get(minimumFrequency);
        int key = leastFrequentKeys.iterator().next();

        leastFrequentKeys.remove(key);
        valueByKey.remove(key);
        frequencyByKey.remove(key);

        if (leastFrequentKeys.isEmpty()) {
            keysByFrequency.remove(minimumFrequency);
        }
    }
}