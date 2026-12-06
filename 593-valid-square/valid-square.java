class Solution {
    public boolean validSquare(int[] p1, int[] p2, int[] p3, int[] p4) {
        long[] distances = {
            distanceSquared(p1, p2),
            distanceSquared(p1, p3),
            distanceSquared(p1, p4),
            distanceSquared(p2, p3),
            distanceSquared(p2, p4),
            distanceSquared(p3, p4)
        };

        Arrays.sort(distances);

        return distances[0] > 0
            && distances[0] == distances[1]
            && distances[1] == distances[2]
            && distances[2] == distances[3]
            && distances[4] == distances[5]
            && distances[3] * 2 == distances[4];
    }

    private long distanceSquared(int[] a, int[] b) {
        long deltaX = a[0] - b[0];
        long deltaY = a[1] - b[1];
        return deltaX * deltaX + deltaY * deltaY;
    }
}