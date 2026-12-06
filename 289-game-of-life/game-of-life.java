class Solution {
    public void gameOfLife(int[][] board) {
        int rows = board.length, cols = board[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int liveNeighbors = countLiveNeighbors(board, i, j, rows, cols);

                if (board[i][j] == 1 && (liveNeighbors == 2 || liveNeighbors == 3)) {
                    board[i][j] = 3;
                } else if (board[i][j] == 0 && liveNeighbors == 3) {
                    board[i][j] = 2;
                }
            }
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                board[i][j] >>= 1;
            }
        }
    }

    private int countLiveNeighbors(int[][] board, int row, int col, int rows, int cols) {
        int count = 0;

        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (i == 0 && j == 0) continue;

                int r = row + i, c = col + j;

                if (r >= 0 && r < rows && c >= 0 && c < cols && (board[r][c] & 1) == 1) {
                    count++;
                }
            }
        }

        return count;
    }
}