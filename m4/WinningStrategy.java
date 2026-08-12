package m4;

public interface WinningStrategy {
    boolean checkWinner(Symbol[][] board, Symbol symbol);
    String getName();
}
