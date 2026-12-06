class Solution {
    public int longestSubstring(String s, int k) {
        return longestSubstring(s, 0, s.length(), k);
    }

    private int longestSubstring(String s, int start, int end, int k) {
        int[] frequency = new int[26];

        for (int i = start; i < end; i++) {
            frequency[s.charAt(i) - 'a']++;
        }

        for (int i = start; i < end; i++) {
            if (frequency[s.charAt(i) - 'a'] > 0 && frequency[s.charAt(i) - 'a'] < k) {
                int next = i + 1;

                while (next < end && frequency[s.charAt(next) - 'a'] < k) {
                    next++;
                }

                return Math.max(
                    longestSubstring(s, start, i, k),
                    longestSubstring(s, next, end, k)
                );
            }
        }

        return end - start;
    }
}