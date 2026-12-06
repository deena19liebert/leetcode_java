import java.util.*;

class Solution {
    public int maximumProduct(int[] nums) {
        int maximum1 = Integer.MIN_VALUE;
        int maximum2 = Integer.MIN_VALUE;
        int maximum3 = Integer.MIN_VALUE;

        int minimum1 = Integer.MAX_VALUE;
        int minimum2 = Integer.MAX_VALUE;

        for (int number : nums) {
            if (number > maximum1) {
                maximum3 = maximum2;
                maximum2 = maximum1;
                maximum1 = number;
            } else if (number > maximum2) {
                maximum3 = maximum2;
                maximum2 = number;
            } else if (number > maximum3) {
                maximum3 = number;
            }

            if (number < minimum1) {
                minimum2 = minimum1;
                minimum1 = number;
            } else if (number < minimum2) {
                minimum2 = number;
            }
        }

        return Math.max(
            maximum1 * maximum2 * maximum3,
            maximum1 * minimum1 * minimum2
        );
    }
}