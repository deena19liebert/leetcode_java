import java.util.*;

class Solution {
    public List<List<Integer>> palindromePairs(String[] words) {
        Map<String, Integer> reversedIndex = new HashMap<>();
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < words.length; i++) {
            reversedIndex.put(new StringBuilder(words[i]).reverse().toString(), i);
        }

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            int length = word.length();

            for (int cut = 0; cut <= length; cut++) {
                String prefix = word.substring(0, cut);
                String suffix = word.substring(cut);

                if (isPalindrome(prefix)) {
                    Integer match = reversedIndex.get(suffix);

                    if (match != null && match != i) {
                        result.add(List.of(match, i));
                    }
                }

                if (!suffix.isEmpty() && isPalindrome(suffix)) {
                    Integer match = reversedIndex.get(prefix);

                    if (match != null && match != i) {
                        result.add(List.of(i, match));
                    }
                }
            }
        }

        return result;
    }

    private boolean isPalindrome(String word) {
        int left = 0, right = word.length() - 1;

        while (left < right) {
            if (word.charAt(left++) != word.charAt(right--)) {
                return false;
            }
        }

        return true;
    }
}