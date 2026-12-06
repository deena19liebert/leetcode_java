import java.util.*;

class Solution {
    public int[] smallestRange(List<List<Integer>> nums) {
        PriorityQueue<int[]> heap = new PriorityQueue<>(
            (a, b) -> Integer.compare(nums.get(a[0]).get(a[1]), nums.get(b[0]).get(b[1]))
        );

        int currentMaximum = Integer.MIN_VALUE;

        for (int i = 0; i < nums.size(); i++) {
            heap.offer(new int[]{i, 0});
            currentMaximum = Math.max(currentMaximum, nums.get(i).get(0));
        }

        int[] result = new int[]{0, Integer.MAX_VALUE};

        while (heap.size() == nums.size()) {
            int[] smallest = heap.poll();
            int listIndex = smallest[0];
            int elementIndex = smallest[1];
            int currentMinimum = nums.get(listIndex).get(elementIndex);

            if ((long) currentMaximum - currentMinimum < (long) result[1] - result[0]) {
                result[0] = currentMinimum;
                result[1] = currentMaximum;
            }

            if (elementIndex + 1 == nums.get(listIndex).size()) {
                break;
            }

            int nextValue = nums.get(listIndex).get(elementIndex + 1);
            heap.offer(new int[]{listIndex, elementIndex + 1});
            currentMaximum = Math.max(currentMaximum, nextValue);
        }

        return result;
    }
}