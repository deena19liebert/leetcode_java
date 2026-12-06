class Solution {
    public int lengthLongestPath(String input) {
        String[] lines = input.split("\n");
        Deque<Integer> stack = new ArrayDeque<>();
        int longest = 0;

        for (String line : lines) {
            int depth = line.lastIndexOf('\t') + 1;
            int length = line.length() - depth;

            while (stack.size() > depth) {
                stack.pop();
            }

            int currentLength = length + (stack.isEmpty() ? 0 : stack.peek() + 1);

            if (line.contains(".")) {
                longest = Math.max(longest, currentLength);
            } else {
                stack.push(currentLength);
            }
        }

        return longest;
    }
}