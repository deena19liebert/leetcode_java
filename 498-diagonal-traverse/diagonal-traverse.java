class Solution {
    public int[] findDiagonalOrder(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[] result = new int[rows * cols];

        int row = 0;
        int col = 0;
        int direction = 1;

        for (int index = 0; index < result.length; index++) {
            result[index] = matrix[row][col];

            row -= direction;
            col += direction;

            if (row == rows) {
                row = rows - 1;
                col += 2;
                direction = -direction;
            }

            if (col == cols) {
                col = cols - 1;
                row += 2;
                direction = -direction;
            }

            if (row < 0) {
                row = 0;
                direction = -direction;
            }

            if (col < 0) {
                col = 0;
                direction = -direction;
            }
        }

        return result;
    }
}