import java.util.*;

class Solution {
    public String decodeString(String s) {
        Deque<Integer> repeatCounts = new ArrayDeque<>();
        Deque<StringBuilder> previousStrings = new ArrayDeque<>();
        StringBuilder current = new StringBuilder();
        int repeatCount = 0;

        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                repeatCount = repeatCount * 10 + (c - '0');
            } else if (c == '[') {
                repeatCounts.push(repeatCount);
                previousStrings.push(current);
                current = new StringBuilder();
                repeatCount = 0;
            } else if (c == ']') {
                int count = repeatCounts.pop();
                StringBuilder previous = previousStrings.pop();

                for (int i = 0; i < count; i++) {
                    previous.append(current);
                }

                current = previous;
            } else {
                current.append(c);
            }
        }

        return current.toString();
    }
}