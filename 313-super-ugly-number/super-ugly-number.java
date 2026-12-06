class Solution {
    public int nthSuperUglyNumber(int n, int[] primes) {
        int[] ugly = new int[n];
        int[] indices = new int[primes.length];
        long[] nextValues = new long[primes.length];

        ugly[0] = 1;

        for (int i = 0; i < primes.length; i++) {
            nextValues[i] = primes[i];
        }

        for (int i = 1; i < n; i++) {
            long next = nextValues[0];

            for (int j = 1; j < primes.length; j++) {
                next = Math.min(next, nextValues[j]);
            }

            ugly[i] = (int) next;

            for (int j = 0; j < primes.length; j++) {
                if (nextValues[j] == next) {
                    indices[j]++;
                    nextValues[j] = (long) primes[j] * ugly[indices[j]];
                }
            }
        }

        return ugly[n - 1];
    }
}