import java.util.*;

class Solution {
    private final int rows;
    private final int cols;
    private final Random random;
    private final Map<Integer, Integer> swapped;
    private int remaining;

    public Solution(int m, int n) {
        rows = m;
        cols = n;
        random = new Random();
        swapped = new HashMap<>();
        remaining = m * n;
    }

    public int[] flip() {
        int chosen = random.nextInt(remaining--);
        int actual = swapped.getOrDefault(chosen, chosen);

        swapped.put(chosen, swapped.getOrDefault(remaining, remaining));

        return new int[] {actual / cols, actual % cols};
    }

    public void reset() {
        swapped.clear();
        remaining = rows * cols;
    }
}