class Solution {
    private static final int MOD = 1_000_000_007;
    private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int findPaths(int m, int n, int maxMove, int startRow, int startColumn) {
        long[][][] dp = new long[maxMove + 1][m][n];
        dp[0][startRow][startColumn] = 1;

        int paths = 0;

        for (int move = 0; move < maxMove; move++) {
            for (int row = 0; row < m; row++) {
                for (int col = 0; col < n; col++) {
                    long count = dp[move][row][col];

                    if (count == 0) {
                        continue;
                    }

                    for (int[] direction : DIRECTIONS) {
                        int nextRow = row + direction[0];
                        int nextCol = col + direction[1];

                        if (nextRow < 0 || nextRow >= m || nextCol < 0 || nextCol >= n) {
                            paths = (int) ((paths + count) % MOD);
                        } else {
                            dp[move + 1][nextRow][nextCol] =
                                (dp[move + 1][nextRow][nextCol] + count) % MOD;
                        }
                    }
                }
            }
        }

        return paths;
    }
}