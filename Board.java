import java.util.HashMap;
import java.util.Map;

public class Board {
    private final int size;
    private final Map<Integer, Transport> entities;

    public Board(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Board size must be positive");
        }
        this.size = size;
        this.entities = new HashMap<>();
    }

    public int getSize() {
        return size;
    }

    public void addTransport(int position, Transport transport) {
        if (position < 1 || position > size) {
            throw new IllegalArgumentException("Position must be between 1 and " + size);
        }
        if (entities.containsKey(position)) {
            throw new IllegalArgumentException("Position " + position + " already has a transport entity");
        }
        entities.put(position, transport);
    }

    public Transport getTransportAt(int position) {
        return entities.get(position);
    }

    public boolean hasTransportAt(int position) {
        return entities.containsKey(position);
    }

    public Map<Integer, Transport> getEntities() {
        return new HashMap<>(entities);
    }

    public int getEntityCount() {
        return entities.size();
    }

    @Override
    public String toString() {
        return String.format("Board{size=%d, entities=%d}", size, entities.size());
    }
}
