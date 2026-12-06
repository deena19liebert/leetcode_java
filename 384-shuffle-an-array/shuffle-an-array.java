import java.util.*;

class Solution {
    private int[] original;
    private int[] current;
    private Random random;

    public Solution(int[] nums) {
        original = nums.clone();
        current = nums.clone();
        random = new Random();
    }

    public int[] reset() {
        current = original.clone();
        return current;
    }

    public int[] shuffle() {
        for (int i = current.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);

            int temp = current[i];
            current[i] = current[j];
            current[j] = temp;
        }

        return current;
    }
}