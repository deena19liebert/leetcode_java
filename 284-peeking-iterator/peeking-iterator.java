class PeekingIterator implements Iterator<Integer> {
    private Iterator<Integer> iterator;
    private Integer next;

    public PeekingIterator(Iterator<Integer> iterator) {
        this.iterator = iterator;
        this.next = iterator.hasNext() ? iterator.next() : null;
    }

    public Integer peek() {
        return next;
    }

    @Override
    public Integer next() {
        Integer current = next;
        next = iterator.hasNext() ? iterator.next() : null;
        return current;
    }

    @Override
    public boolean hasNext() {
        return next != null;
    }
}