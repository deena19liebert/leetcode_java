import java.util.Random;

class Solution {
    private final int[][] rectangles;
    private final int[] cumulativeAreas;
    private final Random random;

    public Solution(int[][] rects) {
        rectangles = rects;
        cumulativeAreas = new int[rects.length];
        random = new Random();

        int totalArea = 0;

        for (int i = 0; i < rects.length; i++) {
            int[] rectangle = rects[i];
            int width = rectangle[2] - rectangle[0] + 1;
            int height = rectangle[3] - rectangle[1] + 1;

            totalArea += width * height;
            cumulativeAreas[i] = totalArea;
        }
    }

    public int[] pick() {
        int target = random.nextInt(cumulativeAreas[cumulativeAreas.length - 1]);
        int left = 0;
        int right = cumulativeAreas.length - 1;

        while (left < right) {
            int middle = left + (right - left) / 2;

            if (cumulativeAreas[middle] <= target) {
                left = middle + 1;
            } else {
                right = middle;
            }
        }

        int[] rectangle = rectangles[left];

        return new int[] {
            rectangle[0] + random.nextInt(rectangle[2] - rectangle[0] + 1),
            rectangle[1] + random.nextInt(rectangle[3] - rectangle[1] + 1)
        };
    }
}