import java.util.*;

class Solution {
    public boolean isRectangleCover(int[][] rectangles) {
        long totalArea = 0;
        Set<String> corners = new HashSet<>();
        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int maxY = Integer.MIN_VALUE;

        for (int[] rectangle : rectangles) {
            int x1 = rectangle[0];
            int y1 = rectangle[1];
            int x2 = rectangle[2];
            int y2 = rectangle[3];

            totalArea += (long) (x2 - x1) * (y2 - y1);

            minX = Math.min(minX, x1);
            minY = Math.min(minY, y1);
            maxX = Math.max(maxX, x2);
            maxY = Math.max(maxY, y2);

            toggle(corners, x1, y1);
            toggle(corners, x1, y2);
            toggle(corners, x2, y1);
            toggle(corners, x2, y2);
        }

        return corners.size() == 4
            && corners.contains(minX + "," + minY)
            && corners.contains(minX + "," + maxY)
            && corners.contains(maxX + "," + minY)
            && corners.contains(maxX + "," + maxY)
            && totalArea == (long) (maxX - minX) * (maxY - minY);
    }

    private void toggle(Set<String> corners, int x, int y) {
        String corner = x + "," + y;

        if (!corners.add(corner)) {
            corners.remove(corner);
        }
    }
}