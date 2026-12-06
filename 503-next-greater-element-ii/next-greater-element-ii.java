import java.util.*;

class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        Arrays.fill(result, -1);

        Deque<Integer> indices = new ArrayDeque<>();

        for (int i = 0; i < 2 * n; i++) {
            int value = nums[i % n];

            while (!indices.isEmpty() && nums[indices.peek()] < value) {
                result[indices.pop()] = value;
            }

            if (i < n) {
                indices.push(i);
            }
        }

        return result;
    }
}