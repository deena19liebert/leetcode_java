import java.util.*;

class Solution {
    public int findMaxLength(int[] nums) {
        Map<Integer, Integer> firstIndexByBalance = new HashMap<>();
        firstIndexByBalance.put(0, -1);

        int balance = 0;
        int longest = 0;

        for (int i = 0; i < nums.length; i++) {
            balance += nums[i] == 1 ? 1 : -1;

            Integer firstIndex = firstIndexByBalance.get(balance);

            if (firstIndex != null) {
                longest = Math.max(longest, i - firstIndex);
            } else {
                firstIndexByBalance.put(balance, i);
            }
        }

        return longest;
    }
}