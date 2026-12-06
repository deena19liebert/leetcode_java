class Solution {
    public int[][] imageSmoother(int[][] img) {
        int rows = img.length;
        int columns = img[0].length;
        int[][] result = new int[rows][columns];

        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                int sum = 0;
                int count = 0;

                for (int neighborRow = row - 1; neighborRow <= row + 1; neighborRow++) {
                    for (int neighborColumn = column - 1; neighborColumn <= column + 1; neighborColumn++) {
                        if (neighborRow < 0 || neighborRow >= rows
                            || neighborColumn < 0 || neighborColumn >= columns) {
                            continue;
                        }

                        sum += img[neighborRow][neighborColumn];
                        count++;
                    }
                }

                result[row][column] = sum / count;
            }
        }

        return result;
    }
}