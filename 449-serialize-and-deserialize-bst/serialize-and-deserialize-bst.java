import java.util.*;

class Codec {
    public String serialize(TreeNode root) {
        StringBuilder encoded = new StringBuilder();
        preorder(root, encoded);
        return encoded.toString();
    }

    private void preorder(TreeNode node, StringBuilder encoded) {
        if (node == null) {
            return;
        }

        encoded.append(node.val).append(',');
        preorder(node.left, encoded);
        preorder(node.right, encoded);
    }

    public TreeNode deserialize(String data) {
        if (data.isEmpty()) {
            return null;
        }

        Deque<Integer> values = new ArrayDeque<>();

        for (String value : data.split(",")) {
            values.add(Integer.parseInt(value));
        }

        return build(values, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private TreeNode build(Deque<Integer> values, int lower, int upper) {
        if (values.isEmpty() || values.peek() < lower || values.peek() > upper) {
            return null;
        }

        TreeNode node = new TreeNode(values.poll());
        node.left = build(values, lower, node.val);
        node.right = build(values, node.val, upper);

        return node;
    }
}