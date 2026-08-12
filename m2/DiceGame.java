package m2;

import java.util.HashMap;
import java.util.Map;

public class DiceGame {
    private final Dice dice;
    private final Map<String, Integer> scores = new HashMap<>();

    public DiceGame(Dice dice) {
        if (dice == null) {
            throw new IllegalArgumentException("Dice cannot be null");
        }
        this.dice = dice;
    }

    public Map<String, Integer> getScores() {
        return new HashMap<>(scores);
    }

    public int playTurn(String playerName) {
        if (playerName == null || playerName.isBlank()) {
            throw new IllegalArgumentException("Player name cannot be blank");
        }
        int score = dice.roll();

        if (scores.containsKey(playerName)) {
            scores.put(playerName, scores.get(playerName) + score);
        } else {
            scores.put(playerName, score);
        }

        return score;
    }

}
