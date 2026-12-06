import java.util.*;

class Solution {
    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        int[] indices = new int[n];

        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        mergeSort(nums, indices, 0, n - 1, result);

        List<Integer> counts = new ArrayList<>();

        for (int count : result) {
            counts.add(count);
        }

        return counts;
    }

    private void mergeSort(int[] nums, int[] indices, int left, int right, int[] result) {
        if (left >= right) {
            return;
        }

        int mid = left + (right - left) / 2;
        mergeSort(nums, indices, left, mid, result);
        mergeSort(nums, indices, mid + 1, right, result);
        merge(nums, indices, left, mid, right, result);
    }

    private void merge(int[] nums, int[] indices, int left, int mid, int right, int[] result) {
        int leftSize = mid - left + 1;
        int rightSize = right - mid;

        int[] leftIndices = new int[leftSize];
        int[] rightIndices = new int[rightSize];

        for (int i = 0; i < leftSize; i++) {
            leftIndices[i] = indices[left + i];
        }

        for (int i = 0; i < rightSize; i++) {
            rightIndices[i] = indices[mid + 1 + i];
        }

        int i = 0, j = 0, k = left;
        int smallerCount = 0;

        while (i < leftSize && j < rightSize) {
            if (nums[rightIndices[j]] < nums[leftIndices[i]]) {
                smallerCount++;
                indices[k++] = rightIndices[j++];
            } else {
                result[leftIndices[i]] += smallerCount;
                indices[k++] = leftIndices[i++];
            }
        }

        while (i < leftSize) {
            result[leftIndices[i]] += smallerCount;
            indices[k++] = leftIndices[i++];
        }

        while (j < rightSize) {
            indices[k++] = rightIndices[j++];
        }
    }
}