class Solution {
    private static final int MOD = 1337;

    public int superPow(int a, int[] b) {
        return powMod(a, b, b.length - 1);
    }

    private int powMod(int a, int[] b, int index) {
        if (index < 0) {
            return 1;
        }

        int lastDigit = b[index];
        int part1 = modPow(a, lastDigit);
        int part2 = modPow(powMod(a, b, index - 1), 10);

        return (part1 * part2) % MOD;
    }

    private int modPow(int base, int exponent) {
        int result = 1;
        base %= MOD;

        while (exponent > 0) {
            if ((exponent & 1) == 1) {
                result = (result * base) % MOD;
            }

            base = (base * base) % MOD;
            exponent >>= 1;
        }

        return result;
    }
}