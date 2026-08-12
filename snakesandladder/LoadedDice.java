package snakesandladder;

public class LoadedDice implements Dice {
    private final int fixedValue;

    public LoadedDice(int fixedValue) {
        if (fixedValue < 1) {
            throw new IllegalArgumentException("Fixed value must be positive, got: " + fixedValue);
        }
        this.fixedValue = fixedValue;
    }

    @Override
    public int roll() {
        return fixedValue;
    }

    @Override
    public DiceType getType() {
        return DiceType.LOADED;
    }
}
