import java.util.*;

class Solution {
    public NestedInteger deserialize(String s) {
        if (s.charAt(0) != '[') {
            return new NestedInteger(Integer.parseInt(s));
        }

        Deque<NestedInteger> stack = new ArrayDeque<>();
        NestedInteger current = new NestedInteger();
        stack.push(current);

        int start = 1;

        for (int i = 1; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == '[') {
                NestedInteger nested = new NestedInteger();
                stack.peek().add(nested);
                stack.push(nested);
                start = i + 1;
            } else if (c == ']') {
                addNumberIfNeeded(s, start, i, stack.peek());
                stack.pop();
                start = i + 1;
            } else if (c == ',') {
                addNumberIfNeeded(s, start, i, stack.peek());
                start = i + 1;
            }
        }

        return current;
    }

    private void addNumberIfNeeded(String s, int start, int end, NestedInteger parent) {
        String value = s.substring(start, end).trim();

        if (!value.isEmpty()) {
            parent.add(new NestedInteger(Integer.parseInt(value)));
        }
    }
}