class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int left = -1;
        int right = -2;
        int minimum = nums[nums.length - 1];
        int maximum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            maximum = Math.max(maximum, nums[i]);

            if (nums[i] < maximum) {
                right = i;
            }
        }

        for (int i = nums.length - 2; i >= 0; i--) {
            minimum = Math.min(minimum, nums[i]);

            if (nums[i] > minimum) {
                left = i;
            }
        }

        return right - left + 1;
    }
}