class Solution {
    public int findKthNumber(int m, int n, int k) {
        int left = 1;
        int right = m * n;

        while (left < right) {
            int middle = left + (right - left) / 2;

            if (countLessOrEqual(m, n, middle) < k) {
                left = middle + 1;
            } else {
                right = middle;
            }
        }

        return left;
    }

    private long countLessOrEqual(int m, int n, int value) {
        long count = 0;

        for (int row = 1; row <= m; row++) {
            count += Math.min(n, value / row);
        }

        return count;
    }
}