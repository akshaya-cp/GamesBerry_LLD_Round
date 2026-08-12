package m2;

import java.util.List;

public class DiceGameTest {
    public static void main(String[] args) {
        List<Dice> dices = List.of(
                new StandardDice(6),
                new StandardDice(20), 
                new CrookedDice(),
                new LoadedDice(3),
                new WeightedDice()
        );

        for (Dice dice : dices) {
            DiceGame game = new DiceGame(dice);
            game.playTurn("Akshaya");
            game.playTurn("Akshaya");
            game.playTurn("Bot");
            System.out.println(dice.getType() + " -> " + game.getScores());
        }

        try {
            new StandardDice(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        try {
            new DiceGame(new LoadedDice(3)).playTurn("");
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}