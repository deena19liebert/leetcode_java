import java.util.*;

class Solution {
    public int cutOffTree(List<List<Integer>> forest) {
        int rows = forest.size();
        int columns = forest.get(0).size();

        List<int[]> trees = new ArrayList<>();

        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                int height = forest.get(row).get(column);

                if (height > 1) {
                    trees.add(new int[]{height, row, column});
                }
            }
        }

        trees.sort(Comparator.comparingInt(tree -> tree[0]));

        int currentRow = 0;
        int currentColumn = 0;
        int totalSteps = 0;

        for (int[] tree : trees) {
            int steps = shortestPath(
                forest, currentRow, currentColumn, tree[1], tree[2]
            );

            if (steps == -1) {
                return -1;
            }

            totalSteps += steps;
            currentRow = tree[1];
            currentColumn = tree[2];
        }

        return totalSteps;
    }

    private int shortestPath(
        List<List<Integer>> forest,
        int startRow,
        int startColumn,
        int targetRow,
        int targetColumn
    ) {
        int rows = forest.size();
        int columns = forest.get(0).size();

        if (startRow == targetRow && startColumn == targetColumn) {
            return 0;
        }

        boolean[][] visited = new boolean[rows][columns];
        Deque<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{startRow, startColumn});
        visited[startRow][startColumn] = true;

        int steps = 0;
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        while (!queue.isEmpty()) {
            steps++;

            int size = queue.size();

            for (int i = 0; i < size; i++) {
                int[] current = queue.poll();

                for (int[] direction : directions) {
                    int nextRow = current[0] + direction[0];
                    int nextColumn = current[1] + direction[1];

                    if (nextRow < 0 || nextRow >= rows
                        || nextColumn < 0 || nextColumn >= columns
                        || visited[nextRow][nextColumn]
                        || forest.get(nextRow).get(nextColumn) == 0) {
                        continue;
                    }

                    if (nextRow == targetRow && nextColumn == targetColumn) {
                        return steps;
                    }

                    visited[nextRow][nextColumn] = true;
                    queue.offer(new int[]{nextRow, nextColumn});
                }
            }
        }

        return -1;
    }
}