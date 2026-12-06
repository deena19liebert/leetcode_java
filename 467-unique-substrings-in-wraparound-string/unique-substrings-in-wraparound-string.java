class Solution {
    public int findSubstringInWraproundString(String s) {
        int[] longestEndingAt = new int[26];
        int length = 0;

        for (int i = 0; i < s.length(); i++) {
            if (i > 0 && (s.charAt(i) - s.charAt(i - 1) + 26) % 26 == 1) {
                length++;
            } else {
                length = 1;
            }

            int index = s.charAt(i) - 'a';
            longestEndingAt[index] = Math.max(longestEndingAt[index], length);
        }

        int result = 0;

        for (int count : longestEndingAt) {
            result += count;
        }

        return result;
    }
}