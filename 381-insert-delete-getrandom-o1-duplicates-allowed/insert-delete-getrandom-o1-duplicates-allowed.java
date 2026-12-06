import java.util.*;

class RandomizedCollection {
    private Map<Integer, Set<Integer>> valueToIndices;
    private List<Integer> values;
    private Random random;

    public RandomizedCollection() {
        valueToIndices = new HashMap<>();
        values = new ArrayList<>();
        random = new Random();
    }

    public boolean insert(int val) {
        valueToIndices.putIfAbsent(val, new HashSet<>());
        boolean isNew = valueToIndices.get(val).isEmpty();

        valueToIndices.get(val).add(values.size());
        values.add(val);

        return isNew;
    }

    public boolean remove(int val) {
        Set<Integer> indices = valueToIndices.get(val);

        if (indices == null || indices.isEmpty()) {
            return false;
        }

        int index = indices.iterator().next();
        int lastValue = values.get(values.size() - 1);

        values.set(index, lastValue);
        indices.remove(index);

        if (index != values.size() - 1) {
            valueToIndices.get(lastValue).remove(values.size() - 1);
            valueToIndices.get(lastValue).add(index);
        }

        values.remove(values.size() - 1);

        if (indices.isEmpty()) {
            valueToIndices.remove(val);
        }

        return true;
    }

    public int getRandom() {
        return values.get(random.nextInt(values.size()));
    }
}