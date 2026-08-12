package m4;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class WinChecker {
    private final List<WinningStrategy> winningStrategies;

    public WinChecker(List<WinningStrategy> winningStrategies) {
        if(winningStrategies == null || winningStrategies.isEmpty()){
            throw new IllegalArgumentException("Winning strategies cannot be null or empty");
        }
        this.winningStrategies = winningStrategies;
    }

    public Optional<String> findWin(Symbol[][] board, Symbol symbol){
        if(board == null || board.length == 0){
            throw new IllegalArgumentException("Board cannot be null or empty");
        }
        if(Symbol.values() == null || Symbol.values().length == 0){
            throw new IllegalArgumentException("Symbols cannot be null or empty");
        }
        for (WinningStrategy strategy : winningStrategies) {
            if (strategy.checkWinner(board, symbol)) {
                return Optional.of(strategy.getName());
            }
        }
        return Optional.empty();
    }
}
