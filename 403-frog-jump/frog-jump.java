import java.util.*;

class Solution {
    public boolean canCross(int[] stones) {
        Map<Integer, Set<Integer>> possibleJumps = new HashMap<>();

        for (int stone : stones) {
            possibleJumps.put(stone, new HashSet<>());
        }

        possibleJumps.get(0).add(0);

        for (int stone : stones) {
            for (int jump : possibleJumps.get(stone)) {
                for (int nextJump = jump - 1; nextJump <= jump + 1; nextJump++) {
                    if (nextJump > 0 && possibleJumps.containsKey(stone + nextJump)) {
                        possibleJumps.get(stone + nextJump).add(nextJump);
                    }
                }
            }
        }

        return !possibleJumps.get(stones[stones.length - 1]).isEmpty();
    }
}