class Solution {
    public int numDecodings(String s) {
        final int MOD = 1_000_000_007;
        int n = s.length();

        long previousTwo = 1;
        long previousOne = s.charAt(0) == '*' ? 9 : (s.charAt(0) == '0' ? 0 : 1);

        for (int i = 1; i < n; i++) {
            long current = 0;

            char currentCharacter = s.charAt(i);
            char previousCharacter = s.charAt(i - 1);

            if (currentCharacter == '*') {
                current += 9 * previousOne;
            } else if (currentCharacter != '0') {
                current += previousOne;
            }

            if (previousCharacter == '*') {
                if (currentCharacter == '*') {
                    current += 15 * previousTwo;
                } else if (currentCharacter <= '6') {
                    current += 2 * previousTwo;
                } else {
                    current += previousTwo;
                }
            } else if (previousCharacter == '1') {
                current += currentCharacter == '*'
                    ? 9 * previousTwo
                    : previousTwo;
            } else if (previousCharacter == '2') {
                if (currentCharacter == '*') {
                    current += 6 * previousTwo;
                } else if (currentCharacter <= '6') {
                    current += previousTwo;
                }
            }

            current %= MOD;
            previousTwo = previousOne;
            previousOne = current;
        }

        return (int) previousOne;
    }
}