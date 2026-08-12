package m2;

import java.util.Random;

public class WeightedDice implements Dice {
    private final Random random = new Random();

    @Override
    public int roll() {
        // 50% chance of a 6, otherwise uniform 1-5
        return random.nextInt(2) == 0 ? 6 : random.nextInt(5) + 1;
    }

    @Override
    public DiceType getType() {
        return DiceType.WEIGHTED;
    }
}