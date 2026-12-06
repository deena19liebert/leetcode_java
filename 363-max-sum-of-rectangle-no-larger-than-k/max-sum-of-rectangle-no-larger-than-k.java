import java.util.*;

class Solution {
    public int maxSumSubmatrix(int[][] matrix, int k) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int result = Integer.MIN_VALUE;

        for (int top = 0; top < rows; top++) {
            int[] columnSums = new int[cols];

            for (int bottom = top; bottom < rows; bottom++) {
                for (int col = 0; col < cols; col++) {
                    columnSums[col] += matrix[bottom][col];
                }

                result = Math.max(result, maxSubarraySumNoMoreThanK(columnSums, k));

                if (result == k) {
                    return result;
                }
            }
        }

        return result;
    }

    private int maxSubarraySumNoMoreThanK(int[] nums, int k) {
        TreeSet<Integer> prefixSums = new TreeSet<>();
        prefixSums.add(0);

        int prefixSum = 0;
        int best = Integer.MIN_VALUE;

        for (int num : nums) {
            prefixSum += num;

            Integer smallestAtLeast = prefixSums.ceiling(prefixSum - k);

            if (smallestAtLeast != null) {
                best = Math.max(best, prefixSum - smallestAtLeast);
            }

            prefixSums.add(prefixSum);
        }

        return best;
    }
}