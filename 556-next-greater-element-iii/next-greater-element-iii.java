class Solution {
    public int nextGreaterElement(int n) {
        char[] digits = Integer.toString(n).toCharArray();
        int length = digits.length;

        int pivot = length - 2;

        while (pivot >= 0 && digits[pivot] >= digits[pivot + 1]) {
            pivot--;
        }

        if (pivot < 0) {
            return -1;
        }

        int successor = length - 1;

        while (digits[successor] <= digits[pivot]) {
            successor--;
        }

        swap(digits, pivot, successor);
        reverse(digits, pivot + 1, length - 1);

        long result = Long.parseLong(new String(digits));
        return result > Integer.MAX_VALUE ? -1 : (int) result;
    }

    private void swap(char[] digits, int i, int j) {
        char temporary = digits[i];
        digits[i] = digits[j];
        digits[j] = temporary;
    }

    private void reverse(char[] digits, int left, int right) {
        while (left < right) {
            swap(digits, left++, right--);
        }
    }
}