import java.util.*;

class Solution {
    public boolean isPossible(int[] nums) {
        Map<Integer, Integer> remaining = new HashMap<>();
        Map<Integer, Integer> subsequencesEndingAt = new HashMap<>();

        for (int number : nums) {
            remaining.merge(number, 1, Integer::sum);
        }

        for (int number : nums) {
            if (remaining.get(number) == 0) {
                continue;
            }

            remaining.merge(number, -1, Integer::sum);

            if (subsequencesEndingAt.getOrDefault(number - 1, 0) > 0) {
                subsequencesEndingAt.merge(number - 1, -1, Integer::sum);
                subsequencesEndingAt.merge(number, 1, Integer::sum);
            } else if (remaining.getOrDefault(number + 1, 0) > 0
                && remaining.getOrDefault(number + 2, 0) > 0) {
                remaining.merge(number + 1, -1, Integer::sum);
                remaining.merge(number + 2, -1, Integer::sum);
                subsequencesEndingAt.merge(number + 2, 1, Integer::sum);
            } else {
                return false;
            }
        }

        return true;
    }
}