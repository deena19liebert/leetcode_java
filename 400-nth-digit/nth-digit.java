class Solution {
    public int findNthDigit(int n) {
        long digits = 9;
        long length = 1;
        long start = 1;

        while (n > digits * length) {
            n -= digits * length;
            digits *= 10;
            length++;
            start *= 10;
        }

        long number = start + (n - 1) / length;
        int digitIndex = (int) ((n - 1) % length);

        return Character.getNumericValue(Long.toString(number).charAt(digitIndex));
    }
}