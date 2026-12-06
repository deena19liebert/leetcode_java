import java.util.*;

class Solution {
    public List<List<String>> printTree(TreeNode root) {
        int height = getHeight(root) - 1;
        int columns = (1 << (height + 1)) - 1;

        List<List<String>> result = new ArrayList<>();

        for (int row = 0; row <= height; row++) {
            List<String> current = new ArrayList<>();

            for (int column = 0; column < columns; column++) {
                current.add("");
            }

            result.add(current);
        }

        place(root, result, 0, 0, columns - 1);
        return result;
    }

    private int getHeight(TreeNode node) {
        if (node == null) {
            return 0;
        }

        return 1 + Math.max(getHeight(node.left), getHeight(node.right));
    }

    private void place(
        TreeNode node,
        List<List<String>> result,
        int row,
        int left,
        int right
    ) {
        if (node == null) {
            return;
        }

        int middle = (left + right) / 2;
        result.get(row).set(middle, String.valueOf(node.val));

        place(node.left, result, row + 1, left, middle - 1);
        place(node.right, result, row + 1, middle + 1, right);
    }
}