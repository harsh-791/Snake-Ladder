public class Snake implements Transport {
    private final int start;
    private final int end;
    private static final String ENTITY_TYPE = "Snake";

    public Snake(int start, int end) {
        if (end >= start) {
            throw new IllegalArgumentException("Snake end position must be less than start position");
        }
        this.start = start;
        this.end = end;
    }

    @Override
    public int getStart() {
        return start;
    }

    @Override
    public int getEnd() {
        return end;
    }

    @Override
    public String getEntityType() {
        return ENTITY_TYPE;
    }

    @Override
    public String toString() {
        return String.format("Snake: %d -> %d", start, end);
    }
}
