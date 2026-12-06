class Solution {
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        return build(nums, 0, nums.length - 1);
    }

    private TreeNode build(int[] nums, int left, int right) {
        if (left > right) {
            return null;
        }

        int maximumIndex = left;

        for (int i = left + 1; i <= right; i++) {
            if (nums[i] > nums[maximumIndex]) {
                maximumIndex = i;
            }
        }

        TreeNode root = new TreeNode(nums[maximumIndex]);
        root.left = build(nums, left, maximumIndex - 1);
        root.right = build(nums, maximumIndex + 1, right);

        return root;
    }
}