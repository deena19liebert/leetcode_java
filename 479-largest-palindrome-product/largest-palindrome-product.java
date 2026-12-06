class Solution {
    public int largestPalindrome(int n) {
        if (n == 1) {
            return 9;
        }

        long upper = (long) Math.pow(10, n) - 1;
        long lower = upper / 10;

        for (long left = upper; left > lower; left--) {
            long palindrome = left;

            for (long right = left; right > 0; right /= 10) {
                palindrome = palindrome * 10 + right % 10;
            }

            for (long divisor = upper; divisor * divisor >= palindrome; divisor--) {
                if (palindrome % divisor == 0) {
                    return (int) (palindrome % 1337);
                }
            }
        }

        return 0;
    }
}