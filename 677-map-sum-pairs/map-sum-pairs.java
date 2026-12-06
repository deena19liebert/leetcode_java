import java.util.*;

class MapSum {
    private final Map<String, Integer> values;
    private final Map<String, Integer> prefixSums;

    public MapSum() {
        values = new HashMap<>();
        prefixSums = new HashMap<>();
    }

    public void insert(String key, int val) {
        int difference = val - values.getOrDefault(key, 0);
        values.put(key, val);

        for (int length = 1; length <= key.length(); length++) {
            String prefix = key.substring(0, length);
            prefixSums.merge(prefix, difference, Integer::sum);
        }
    }

    public int sum(String prefix) {
        return prefixSums.getOrDefault(prefix, 0);
    }
}

/**
 * Your MapSum object will be instantiated and called as such:
 * MapSum obj = new MapSum();
 * obj.insert(key,val);
 * int param_2 = obj.sum(prefix);
 */