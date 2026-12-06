import java.util.*;

class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        List<List<Integer>> result = new ArrayList<>();

        if (nums1.length == 0 || nums2.length == 0 || k == 0) {
            return result;
        }

        PriorityQueue<int[]> heap = new PriorityQueue<>(
            (a, b) -> Integer.compare(nums1[a[0]] + nums2[a[1]],
                                      nums1[b[0]] + nums2[b[1]])
        );

        for (int i = 0; i < Math.min(nums1.length, k); i++) {
            heap.offer(new int[] {i, 0});
        }

        while (k-- > 0 && !heap.isEmpty()) {
            int[] pair = heap.poll();
            result.add(Arrays.asList(nums1[pair[0]], nums2[pair[1]]));

            if (pair[1] + 1 < nums2.length) {
                heap.offer(new int[] {pair[0], pair[1] + 1});
            }
        }

        return result;
    }
}