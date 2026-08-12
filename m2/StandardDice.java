package m2;

import java.util.Random;

public class StandardDice implements Dice {
    private final int faces;
    private final Random random;

    public StandardDice(int faces) {
        if (faces < 1) {
            throw new IllegalArgumentException("Dice needs at least 1 face, got: " + faces);
        }
        this.faces = faces;
        this.random = new Random();
    }

    public StandardDice() {
        this(6);   // convenience ctor delegating to the real one
    }

    @Override
    public int roll() {
        return random.nextInt(faces) + 1;   // nextInt(6) -> 0..5, so +1
    }

    @Override
    public DiceType getType() {
        return DiceType.STANDARD;
    }
}