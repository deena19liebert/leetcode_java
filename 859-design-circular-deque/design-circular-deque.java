class MyCircularDeque {
    private final int[] deque;
    private int head;
    private int count;
    private final int capacity;

    public MyCircularDeque(int k) {
        deque = new int[k];
        capacity = k;
        head = 0;
        count = 0;
    }

    public boolean insertFront(int value) {
        if (isFull()) {
            return false;
        }

        head = (head - 1 + capacity) % capacity;
        deque[head] = value;
        count++;
        return true;
    }

    public boolean insertLast(int value) {
        if (isFull()) {
            return false;
        }

        deque[(head + count) % capacity] = value;
        count++;
        return true;
    }

    public boolean deleteFront() {
        if (isEmpty()) {
            return false;
        }

        head = (head + 1) % capacity;
        count--;
        return true;
    }

    public boolean deleteLast() {
        if (isEmpty()) {
            return false;
        }

        count--;
        return true;
    }

    public int getFront() {
        return isEmpty() ? -1 : deque[head];
    }

    public int getRear() {
        return isEmpty() ? -1 : deque[(head + count - 1) % capacity];
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == capacity;
    }
}

/**
 * Your MyCircularDeque object will be instantiated and called as such:
 * MyCircularDeque obj = new MyCircularDeque(k);
 * boolean param_1 = obj.insertFront(value);
 * boolean param_2 = obj.insertLast(value);
 * boolean param_3 = obj.deleteFront();
 * boolean param_4 = obj.deleteLast();
 * int param_5 = obj.getFront();
 * int param_6 = obj.getRear();
 * boolean param_7 = obj.isEmpty();
 * boolean param_8 = obj.isFull();
 */