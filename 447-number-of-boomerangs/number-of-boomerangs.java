import java.util.*;

class Solution {
    public int numberOfBoomerangs(int[][] points) {
        int result = 0;

        for (int[] center : points) {
            Map<Integer, Integer> distanceCounts = new HashMap<>();

            for (int[] point : points) {
                int distanceSquared = squaredDistance(center, point);
                result += distanceCounts.merge(distanceSquared, 1, Integer::sum) - 1;
            }
        }

        return result * 2;
    }

    private int squaredDistance(int[] a, int[] b) {
        int dx = a[0] - b[0];
        int dy = a[1] - b[1];
        return dx * dx + dy * dy;
    }
}