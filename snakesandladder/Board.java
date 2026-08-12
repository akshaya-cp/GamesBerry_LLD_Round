package snakesandladder;

import java.util.HashMap;
import java.util.Map;

public class Board {
    private final Map<Integer, Jump> jumps;
    private final int size;

    public Board(int size, Map<Integer, Jump> jumps) {
        if (size < 2) {
            throw new IllegalArgumentException("Board size must be at least 2, got: " + size);
        }
        this.size = size;
    }

    

    public int getSize() {
        return size;
    }
}
