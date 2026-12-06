import java.util.*;

class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;
        int[] dp = new int[n];
        int[] parent = new int[n];
        Arrays.fill(dp, 1);
        Arrays.fill(parent, -1);

        int bestEnd = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] % nums[j] == 0 && dp[j] + 1 > dp[i]) {
                    dp[i] = dp[j] + 1;
                    parent[i] = j;
                }
            }

            if (dp[i] > dp[bestEnd]) {
                bestEnd = i;
            }
        }

        List<Integer> result = new ArrayList<>();

        while (bestEnd != -1) {
            result.add(nums[bestEnd]);
            bestEnd = parent[bestEnd];
        }

        Collections.reverse(result);
        return result;
    }
}