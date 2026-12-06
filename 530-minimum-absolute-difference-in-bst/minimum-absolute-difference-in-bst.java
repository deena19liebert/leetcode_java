class Solution {
    private TreeNode previous;
    private int minimumDifference = Integer.MAX_VALUE;

    public int getMinimumDifference(TreeNode root) {
        inorder(root);
        return minimumDifference;
    }

    private void inorder(TreeNode node) {
        if (node == null) {
            return;
        }

        inorder(node.left);

        if (previous != null) {
            minimumDifference = Math.min(minimumDifference, node.val - previous.val);
        }

        previous = node;
        inorder(node.right);
    }
}