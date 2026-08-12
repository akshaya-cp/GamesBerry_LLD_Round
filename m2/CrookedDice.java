package m2;

import java.util.Random;

public class CrookedDice implements Dice {
    private final Random random = new Random();

    @Override
    public int roll() {
        return random.nextInt(3) * 2 + 2;   // 0,1,2 -> 2,4,6
    }

    @Override
    public DiceType getType() {
        return DiceType.CROOKED;
    }
}