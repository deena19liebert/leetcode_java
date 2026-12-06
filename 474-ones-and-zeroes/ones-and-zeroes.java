class Solution {
    public int findMaxForm(String[] strs, int m, int n) {
        int[][] dp = new int[m + 1][n + 1];

        for (String str : strs) {
            int zeros = 0;
            int ones = 0;

            for (char c : str.toCharArray()) {
                if (c == '0') {
                    zeros++;
                } else {
                    ones++;
                }
            }

            for (int zerosRemaining = m; zerosRemaining >= zeros; zerosRemaining--) {
                for (int onesRemaining = n; onesRemaining >= ones; onesRemaining--) {
                    dp[zerosRemaining][onesRemaining] = Math.max(
                        dp[zerosRemaining][onesRemaining],
                        dp[zerosRemaining - zeros][onesRemaining - ones] + 1
                    );
                }
            }
        }

        return dp[m][n];
    }
}