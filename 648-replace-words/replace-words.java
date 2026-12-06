import java.util.*;

class Solution {
    public String replaceWords(List<String> dictionary, String sentence) {
        Set<String> roots = new HashSet<>(dictionary);
        String[] words = sentence.split(" ");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (result.length() > 0) {
                result.append(' ');
            }

            String replacement = word;

            for (int length = 1; length <= word.length(); length++) {
                String prefix = word.substring(0, length);

                if (roots.contains(prefix)) {
                    replacement = prefix;
                    break;
                }
            }

            result.append(replacement);
        }

        return result.toString();
    }
}