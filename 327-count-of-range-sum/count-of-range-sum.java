class Solution {
    public int countRangeSum(int[] nums, int lower, int upper) {
        int n = nums.length;
        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        return mergeSort(prefix, 0, n, lower, upper);
    }

    private int mergeSort(long[] prefix, int left, int right, int lower, int upper) {
        if (left >= right) {
            return 0;
        }

        int mid = left + (right - left) / 2;
        int count = mergeSort(prefix, left, mid, lower, upper) +
                   mergeSort(prefix, mid + 1, right, lower, upper);

        int low = mid + 1, high = mid + 1;

        for (int i = left; i <= mid; i++) {
            while (low <= right && prefix[low] - prefix[i] < lower) {
                low++;
            }

            while (high <= right && prefix[high] - prefix[i] <= upper) {
                high++;
            }

            count += high - low;
        }

        merge(prefix, left, mid, right);
        return count;
    }

    private void merge(long[] prefix, int left, int mid, int right) {
        long[] temp = new long[right - left + 1];
        int i = left, j = mid + 1, k = 0;

        while (i <= mid && j <= right) {
            temp[k++] = prefix[i] <= prefix[j] ? prefix[i++] : prefix[j++];
        }

        while (i <= mid) {
            temp[k++] = prefix[i++];
        }

        while (j <= right) {
            temp[k++] = prefix[j++];
        }

        for (int index = 0; index < temp.length; index++) {
            prefix[left + index] = temp[index];
        }
    }
}