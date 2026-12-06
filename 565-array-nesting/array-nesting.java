class Solution {
    public int arrayNesting(int[] nums) {
        boolean[] visited = new boolean[nums.length];
        int longest = 0;

        for (int start = 0; start < nums.length; start++) {
            if (visited[start]) {
                continue;
            }

            int length = 0;
            int current = start;

            while (!visited[current]) {
                visited[current] = true;
                current = nums[current];
                length++;
            }

            longest = Math.max(longest, length);
        }

        return longest;
    }
}