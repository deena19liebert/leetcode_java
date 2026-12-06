class Solution {
    public String removeDuplicateLetters(String s) {
        int[] lastIndex = new int[26];
        boolean[] inStack = new boolean[26];
        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {
            lastIndex[s.charAt(i) - 'a'] = i;
        }

        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            int index = current - 'a';

            if (inStack[index]) {
                continue;
            }

            while (!stack.isEmpty() &&
                   stack.peekLast() > current &&
                   lastIndex[stack.peekLast() - 'a'] > i) {
                inStack[stack.pollLast() - 'a'] = false;
            }

            stack.addLast(current);
            inStack[index] = true;
        }

        StringBuilder result = new StringBuilder();

        while (!stack.isEmpty()) {
            result.append(stack.pollFirst());
        }

        return result.toString();
    }
}