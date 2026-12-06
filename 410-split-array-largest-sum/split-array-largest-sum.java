class Solution {
    public int splitArray(int[] nums, int k) {
        long left = 0;
        long right = 0;

        for (int num : nums) {
            left = Math.max(left, num);
            right += num;
        }

        while (left < right) {
            long middle = left + (right - left) / 2;

            if (canSplit(nums, k, middle)) {
                right = middle;
            } else {
                left = middle + 1;
            }
        }

        return (int) left;
    }

    private boolean canSplit(int[] nums, int k, long limit) {
        int parts = 1;
        long currentSum = 0;

        for (int num : nums) {
            if (currentSum + num > limit) {
                parts++;
                currentSum = num;

                if (parts > k) {
                    return false;
                }
            } else {
                currentSum += num;
            }
        }

        return true;
    }
}