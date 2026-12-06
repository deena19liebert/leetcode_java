/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
import java.util.*;

class Solution {
    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        Map<String, Integer> counts = new HashMap<>();
        List<TreeNode> result = new ArrayList<>();

        serialize(root, counts, result);
        return result;
    }

    private String serialize(
        TreeNode node,
        Map<String, Integer> counts,
        List<TreeNode> result
    ) {
        if (node == null) {
            return "#";
        }

        String key = node.val + "," + serialize(node.left, counts, result)
            + "," + serialize(node.right, counts, result);

        int count = counts.merge(key, 1, Integer::sum);

        if (count == 2) {
            result.add(node);
        }

        return key;
    }
}