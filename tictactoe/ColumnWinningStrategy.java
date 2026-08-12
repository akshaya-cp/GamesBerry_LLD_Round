package tictactoe;

public class ColumnWinningStrategy implements WinningStrategy {
    @Override
    public boolean checkWinner(Board board, Symbol symbol) {
        int n = board.getSize();
        for (int col = 0; col < n; col++) {
            boolean allMatch = true;
            for (int row = 0; row < n; row++) {
                if (board.getSymbolAt(row, col) != symbol) { allMatch = false; break; }
            }
            if (allMatch) return true;
        }
        return false;
    }

    @Override
    public String getName() { return "Column"; }
}