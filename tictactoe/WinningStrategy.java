package tictactoe;

public interface WinningStrategy {
    boolean checkWinner(Board board, Symbol symbol);
    String getName();
}
