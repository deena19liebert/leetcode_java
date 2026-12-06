class Solution {
    public int findMinMoves(int[] machines) {
        int total = 0;

        for (int dresses : machines) {
            total += dresses;
        }

        if (total % machines.length != 0) {
            return -1;
        }

        int target = total / machines.length;
        int moves = 0;
        int balance = 0;

        for (int dresses : machines) {
            int difference = dresses - target;
            balance += difference;

            moves = Math.max(moves, Math.abs(balance));
            moves = Math.max(moves, difference);
        }

        return moves;
    }
}