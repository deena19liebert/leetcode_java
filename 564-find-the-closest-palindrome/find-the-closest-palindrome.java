class Solution {
    public String nearestPalindromic(String n) {
        int length = n.length();
        long number = Long.parseLong(n);

        Set<Long> candidates = new HashSet<>();
        candidates.add((long) Math.pow(10, length - 1) - 1);
        candidates.add((long) Math.pow(10, length) + 1);

        long prefix = Long.parseLong(n.substring(0, (length + 1) / 2));

        for (long candidatePrefix = prefix - 1; candidatePrefix <= prefix + 1; candidatePrefix++) {
            candidates.add(createPalindrome(candidatePrefix, length % 2 == 1));
        }

        candidates.remove(number);

        long best = -1;

        for (long candidate : candidates) {
            if (best == -1
                || Math.abs(candidate - number) < Math.abs(best - number)
                || (Math.abs(candidate - number) == Math.abs(best - number) && candidate < best)) {
                best = candidate;
            }
        }

        return String.valueOf(best);
    }

    private long createPalindrome(long prefix, boolean oddLength) {
        String prefixString = String.valueOf(prefix);
        StringBuilder palindrome = new StringBuilder(prefixString);

        int start = oddLength ? prefixString.length() - 2 : prefixString.length() - 1;

        for (int i = start; i >= 0; i--) {
            palindrome.append(prefixString.charAt(i));
        }

        return Long.parseLong(palindrome.toString());
    }
}