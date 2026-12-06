import java.util.*;

class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        Deque<Pair<TreeNode, Long>> queue = new ArrayDeque<>();
        queue.offer(new Pair<>(root, 0L));

        long maxWidth = 1;

        while (!queue.isEmpty()) {
            int size = queue.size();
            long firstIndex = queue.peekFirst().getValue();
            long lastIndex = firstIndex;

            for (int i = 0; i < size; i++) {
                Pair<TreeNode, Long> current = queue.poll();
                TreeNode node = current.getKey();
                long index = current.getValue();

                lastIndex = index;

                long normalizedIndex = index - firstIndex;

                if (node.left != null) {
                    queue.offer(new Pair<>(node.left, normalizedIndex * 2));
                }

                if (node.right != null) {
                    queue.offer(new Pair<>(node.right, normalizedIndex * 2 + 1));
                }
            }

            maxWidth = Math.max(maxWidth, lastIndex - firstIndex + 1);
        }

        return (int) maxWidth;
    }
}

class Pair<K, V> {
    private final K key;
    private final V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }
}