import java.util.*;

class Solution {
    public boolean isValid(String code) {
        Deque<String> tags = new ArrayDeque<>();
        int index = 0;

        while (index < code.length()) {
            if (index > 0 && tags.isEmpty()) {
                return false;
            }

            if (code.startsWith("<![CDATA[", index)) {
                int close = code.indexOf("]]>", index + 9);

                if (close == -1) {
                    return false;
                }

                index = close + 3;
                continue;
            }

            if (code.startsWith("</", index)) {
                int close = code.indexOf('>', index + 2);

                if (close == -1) {
                    return false;
                }

                String tagName = code.substring(index + 2, close);

                if (!isValidTagName(tagName) || tags.isEmpty() || !tags.pop().equals(tagName)) {
                    return false;
                }

                index = close + 1;
                continue;
            }

            if (code.startsWith("<", index)) {
                int close = code.indexOf('>', index + 1);

                if (close == -1) {
                    return false;
                }

                String tagName = code.substring(index + 1, close);

                if (!isValidTagName(tagName)) {
                    return false;
                }

                tags.push(tagName);
                index = close + 1;
                continue;
            }

            index++;
        }

        return !tags.isEmpty() == false && tags.isEmpty();
    }

    private boolean isValidTagName(String tagName) {
        if (tagName.isEmpty() || tagName.length() > 9) {
            return false;
        }

        for (char c : tagName.toCharArray()) {
            if (c < 'A' || c > 'Z') {
                return false;
            }
        }

        return true;
    }
}