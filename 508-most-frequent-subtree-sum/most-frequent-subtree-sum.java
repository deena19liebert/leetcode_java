import java.util.*;

class Solution {
    private Map<Integer, Integer> sumCounts;

    public int[] findFrequentTreeSum(TreeNode root) {
        sumCounts = new HashMap<>();
        subtreeSum(root);

        int maximumFrequency = 0;

        for (int frequency : sumCounts.values()) {
            maximumFrequency = Math.max(maximumFrequency, frequency);
        }

        List<Integer> result = new ArrayList<>();

        for (Map.Entry<Integer, Integer> entry : sumCounts.entrySet()) {
            if (entry.getValue() == maximumFrequency) {
                result.add(entry.getKey());
            }
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    private int subtreeSum(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int sum = node.val + subtreeSum(node.left) + subtreeSum(node.right);
        sumCounts.merge(sum, 1, Integer::sum);

        return sum;
    }
}