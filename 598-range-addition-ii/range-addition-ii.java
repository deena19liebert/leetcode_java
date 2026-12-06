class Solution {
    public int maxCount(int m, int n, int[][] ops) {
        int minRow = m;
        int minCol = n;

        for (int[] operation : ops) {
            minRow = Math.min(minRow, operation[0]);
            minCol = Math.min(minCol, operation[1]);
        }

        return minRow * minCol;
    }
}