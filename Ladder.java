public class Ladder implements Transport {
    private final int start;
    private final int end;
    private static final String ENTITY_TYPE = "Ladder";

    public Ladder(int start, int end) {
        if (end <= start) {
            throw new IllegalArgumentException("Ladder end position must be greater than start position");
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
        return String.format("Ladder: %d -> %d", start, end);
    }
}
