import java.util.*;

class Solution {
    private static final int[][] DIRECTIONS = {
        {1, 0}, {-1, 0}, {0, 1}, {0, -1}
    };

    public int trapRainWater(int[][] heightMap) {
        int rows = heightMap.length;
        int cols = heightMap[0].length;

        if (rows < 3 || cols < 3) {
            return 0;
        }

        boolean[][] visited = new boolean[rows][cols];
        PriorityQueue<int[]> boundary = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (row == 0 || row == rows - 1 || col == 0 || col == cols - 1) {
                    visited[row][col] = true;
                    boundary.offer(new int[] {row, col, heightMap[row][col]});
                }
            }
        }

        int trappedWater = 0;

        while (!boundary.isEmpty()) {
            int[] cell = boundary.poll();
            int row = cell[0];
            int col = cell[1];
            int boundaryHeight = cell[2];

            for (int[] direction : DIRECTIONS) {
                int nextRow = row + direction[0];
                int nextCol = col + direction[1];

                if (nextRow < 0 || nextRow >= rows || nextCol < 0 || nextCol >= cols || visited[nextRow][nextCol]) {
                    continue;
                }

                visited[nextRow][nextCol] = true;

                int neighborHeight = heightMap[nextRow][nextCol];

                if (neighborHeight < boundaryHeight) {
                    trappedWater += boundaryHeight - neighborHeight;
                    boundary.offer(new int[] {nextRow, nextCol, boundaryHeight});
                } else {
                    boundary.offer(new int[] {nextRow, nextCol, neighborHeight});
                }
            }
        }

        return trappedWater;
    }
}