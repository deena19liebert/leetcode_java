import java.util.*;

class Solution {
    public int leastBricks(List<List<Integer>> wall) {
        Map<Long, Integer> edgeCounts = new HashMap<>();
        int best = 0;

        for (List<Integer> row : wall) {
            long position = 0;

            for (int i = 0; i < row.size() - 1; i++) {
                position += row.get(i);
                edgeCounts.merge(position, 1, Integer::sum);
                best = Math.max(best, edgeCounts.get(position));
            }
        }

        return wall.size() - best;
    }
}