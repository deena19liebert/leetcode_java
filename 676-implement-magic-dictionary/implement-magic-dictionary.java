import java.util.*;

class MagicDictionary {
    private Set<String> words;

    public MagicDictionary() {
        words = new HashSet<>();
    }

    public void buildDict(String[] dictionary) {
        words = new HashSet<>(Arrays.asList(dictionary));
    }

    public boolean search(String searchWord) {
        for (String word : words) {
            if (word.length() != searchWord.length()) {
                continue;
            }

            int differences = 0;

            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) != searchWord.charAt(i)) {
                    differences++;

                    if (differences > 1) {
                        break;
                    }
                }
            }

            if (differences == 1) {
                return true;
            }
        }

        return false;
    }
}

/**
 * Your MagicDictionary object will be instantiated and called as such:
 * MagicDictionary obj = new MagicDictionary();
 * obj.buildDict(dictionary);
 * boolean param_2 = obj.search(searchWord);
 */