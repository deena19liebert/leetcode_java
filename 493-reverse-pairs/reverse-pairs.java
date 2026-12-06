class Solution {
    public int reversePairs(int[] nums) {
        return mergeSortCount(nums, 0, nums.length - 1, new int[nums.length]);
    }

    private int mergeSortCount(int[] nums, int left, int right, int[] temp) {
        if (left >= right) {
            return 0;
        }

        int middle = left + (right - left) / 2;
        int count = mergeSortCount(nums, left, middle, temp)
                  + mergeSortCount(nums, middle + 1, right, temp);

        int i = left;
        int j = middle + 1;

        while (i <= middle && j <= right) {
            if ((long) nums[i] > 2L * nums[j]) {
                count += middle - i + 1;
                j++;
            } else {
                i++;
            }
        }

        merge(nums, left, middle, right, temp);

        return count;
    }

    private void merge(int[] nums, int left, int middle, int right, int[] temp) {
        int i = left;
        int j = middle + 1;
        int index = left;

        while (i <= middle && j <= right) {
            if (nums[i] <= nums[j]) {
                temp[index++] = nums[i++];
            } else {
                temp[index++] = nums[j++];
            }
        }

        while (i <= middle) {
            temp[index++] = nums[i++];
        }

        while (j <= right) {
            temp[index++] = nums[j++];
        }

        for (int position = left; position <= right; position++) {
            nums[position] = temp[position];
        }
    }
}