package snakesandladder;

import java.util.Random;

public class NormalDice implements Dice {
    private final int faces = 6;
    private final Random random;

    public NormalDice() {
        this.random = new Random();
    }
    @Override
    public int roll() {
        return random.nextInt(faces) + 1;
    }
    @Override
    public DiceType getType() {
        return DiceType.STANDARD;
    }
}
