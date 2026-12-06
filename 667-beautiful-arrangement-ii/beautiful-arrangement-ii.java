class Solution {
    public int[] constructArray(int n, int k) {
        int[] result = new int[n];

        int left = 1;
        int right = k + 1;

        for (int i = 0; i <= k; i++) {
            result[i] = (i % 2 == 0) ? left++ : right--;
        }

        for (int i = k + 1; i < n; i++) {
            result[i] = i + 1;
        }

        return result;
    }
}