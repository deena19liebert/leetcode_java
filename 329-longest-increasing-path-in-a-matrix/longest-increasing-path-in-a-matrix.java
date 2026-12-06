class Solution {
    private int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int longestIncreasingPath(int[][] matrix) {
        int rows = matrix.length, cols = matrix[0].length;
        int[][] memo = new int[rows][cols];
        int result = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result = Math.max(result, dfs(matrix, i, j, memo));
            }
        }

        return result;
    }

    private int dfs(int[][] matrix, int row, int col, int[][] memo) {
        if (memo[row][col] != 0) {
            return memo[row][col];
        }

        int best = 1;

        for (int[] direction : directions) {
            int nextRow = row + direction[0];
            int nextCol = col + direction[1];

            if (nextRow >= 0 && nextRow < matrix.length &&
                nextCol >= 0 && nextCol < matrix[0].length &&
                matrix[nextRow][nextCol] > matrix[row][col]) {
                best = Math.max(best, 1 + dfs(matrix, nextRow, nextCol, memo));
            }
        }

        memo[row][col] = best;
        return best;
    }
}