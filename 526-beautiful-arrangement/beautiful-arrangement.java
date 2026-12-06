class Solution {
    private int count;

    public int countArrangement(int n) {
        count = 0;
        backtrack(n, 1, new boolean[n + 1]);
        return count;
    }

    private void backtrack(int n, int position, boolean[] used) {
        if (position > n) {
            count++;
            return;
        }

        for (int number = 1; number <= n; number++) {
            if (!used[number] && (number % position == 0 || position % number == 0)) {
                used[number] = true;

                backtrack(n, position + 1, used);

                used[number] = false;
            }
        }
    }
}