package snakesandladder;

public class Jump {
    private final int start;
    private final int end;

    public Jump(int start, int end) {
        if(start == end) {
            throw new IllegalArgumentException("Jump start and end cannot be the same");
        }
        this.start = start;
        this.end = end;
    }

    public int getStart() {
        return start;
    }

    public int getEnd() {
        return end;
    }

    public boolean isSnake() {
        return end < start;
    }

    @Override
    public String toString() {
        return start + " -> " + end;
    }
}
