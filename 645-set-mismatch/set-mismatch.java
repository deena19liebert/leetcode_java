class Solution {
    public int[] findErrorNums(int[] nums) {
        int[] result = new int[2];

        for (int number : nums) {
            int index = Math.abs(number) - 1;

            if (nums[index] < 0) {
                result[0] = Math.abs(number);
            } else {
                nums[index] = -nums[index];
            }
        }

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0) {
                result[1] = i + 1;
            }
        }

        return result;
    }
}