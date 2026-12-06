import java.util.Random;

class Solution {
    private ListNode head;
    private Random random;

    public Solution(ListNode head) {
        this.head = head;
        this.random = new Random();
    }

    public int getRandom() {
        int result = head.val;
        ListNode current = head.next;
        int count = 1;

        while (current != null) {
            count++;

            if (random.nextInt(count) == 0) {
                result = current.val;
            }

            current = current.next;
        }

        return result;
    }
}