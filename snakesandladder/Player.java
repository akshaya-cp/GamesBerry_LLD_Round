package snakesandladder;

public class Player {
    private final String name;
    private int position;

    public Player(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Player name cannot be blank");
        }
        this.name = name;
        this.position = 0;
    }

    void moveTo(int position) {
        if (position < 0) throw new IllegalArgumentException("Position cannot be negative: " + position);
        this.position = position;
    }
    
    public int getPosition() { return position; }
    public String getName() { return name; }

    @Override
    public String toString() { return name + "@" + position; }
}
