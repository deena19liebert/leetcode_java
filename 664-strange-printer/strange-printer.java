class Solution {
    public int strangePrinter(String s) {
        int n = s.length();

        if (n == 0) {
            return 0;
        }

        int[][] dp = new int[n][n];

        for (int length = 1; length <= n; length++) {
            for (int left = 0; left + length - 1 < n; left++) {
                int right = left + length - 1;
                dp[left][right] = length;

                for (int split = left; split < right; split++) {
                    int cost = dp[left][split] + dp[split + 1][right];

                    if (s.charAt(split) == s.charAt(right)) {
                        cost--;
                    }

                    dp[left][right] = Math.min(dp[left][right], cost);
                }
            }
        }

        return dp[0][n - 1];
    }
}