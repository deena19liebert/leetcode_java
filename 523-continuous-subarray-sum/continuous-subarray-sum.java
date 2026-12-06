import java.util.*;

class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        Map<Integer, Integer> firstIndexByRemainder = new HashMap<>();
        firstIndexByRemainder.put(0, -1);

        int prefixRemainder = 0;

        for (int i = 0; i < nums.length; i++) {
            prefixRemainder = (prefixRemainder + nums[i]) % k;

            if (prefixRemainder < 0) {
                prefixRemainder += k;
            }

            Integer firstIndex = firstIndexByRemainder.get(prefixRemainder);

            if (firstIndex != null) {
                if (i - firstIndex >= 2) {
                    return true;
                }
            } else {
                firstIndexByRemainder.put(prefixRemainder, i);
            }
        }

        return false;
    }
}