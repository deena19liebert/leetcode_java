class Solution {
    public void wiggleSort(int[] nums) {
        int n = nums.length;
        int median = findKthLargest(nums, (n + 1) / 2);

        int left = 0, right = n - 1, current = 0;

        while (current <= right) {
            if (nums[virtualIndex(current, n)] > median) {
                swap(nums, virtualIndex(left++, n), virtualIndex(current++, n));
            } else if (nums[virtualIndex(current, n)] < median) {
                swap(nums, virtualIndex(right--, n), virtualIndex(current, n));
            } else {
                current++;
            }
        }
    }

    private int virtualIndex(int index, int n) {
        return (1 + 2 * index) % (n | 1);
    }

    private int findKthLargest(int[] nums, int k) {
        return quickSelect(nums, 0, nums.length - 1, nums.length - k);
    }

    private int quickSelect(int[] nums, int left, int right, int targetIndex) {
        int pivotIndex = partition(nums, left, right);

        if (pivotIndex == targetIndex) {
            return nums[pivotIndex];
        }

        return pivotIndex < targetIndex
            ? quickSelect(nums, pivotIndex + 1, right, targetIndex)
            : quickSelect(nums, left, pivotIndex - 1, targetIndex);
    }

    private int partition(int[] nums, int left, int right) {
        int randomIndex = left + (int) (Math.random() * (right - left + 1));
        swap(nums, randomIndex, right);

        int pivot = nums[right];
        int boundary = left;

        for (int i = left; i < right; i++) {
            if (nums[i] < pivot) {
                swap(nums, boundary++, i);
            }
        }

        swap(nums, boundary, right);
        return boundary;
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}