package tictactoe;

public class AntiDiagonalWinningStrategy implements WinningStrategy {
    @Override
    public boolean checkWinner(Board board, Symbol symbol) {
        int n = board.getSize();
        for (int i = 0; i < n; i++) {
            if (board.getSymbolAt(i, n - 1 - i) != symbol) return false;
        }
        return true;
    }

    @Override
    public String getName() { return "AntiDiagonal"; }
}