class Solution {
    public String findLongestWord(String s, List<String> dictionary) {
        String best = "";

        for (String word : dictionary) {
            if (isSubsequence(word, s)) {
                if (word.length() > best.length()
                    || (word.length() == best.length() && word.compareTo(best) < 0)) {
                    best = word;
                }
            }
        }

        return best;
    }

    private boolean isSubsequence(String word, String source) {
        int index = 0;

        for (char c : source.toCharArray()) {
            if (index < word.length() && word.charAt(index) == c) {
                index++;
            }
        }

        return index == word.length();
    }
}