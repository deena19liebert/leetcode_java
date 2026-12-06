import java.util.*;

class SummaryRanges {
    private TreeMap<Integer, Integer> ranges;

    public SummaryRanges() {
        ranges = new TreeMap<>();
    }

    public void addNum(int value) {
        Integer start = ranges.floorKey(value);

        if (start != null && ranges.get(start) >= value) {
            return;
        }

        Integer nextStart = ranges.ceilingKey(value);
        boolean hasLeft = start != null && ranges.get(start) == value - 1;
        boolean hasRight = nextStart != null && nextStart == value + 1;

        if (hasLeft && hasRight) {
            int end = ranges.remove(nextStart);
            ranges.put(start, end);
        } else if (hasLeft) {
            ranges.put(start, value);
        } else if (hasRight) {
            int end = ranges.remove(nextStart);
            ranges.put(value, end);
        } else {
            ranges.put(value, value);
        }
    }

    public int[][] getIntervals() {
        int[][] result = new int[ranges.size()][2];
        int index = 0;

        for (Map.Entry<Integer, Integer> entry : ranges.entrySet()) {
            result[index][0] = entry.getKey();
            result[index][1] = entry.getValue();
            index++;
        }

        return result;
    }
}