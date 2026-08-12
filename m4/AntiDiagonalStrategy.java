package m4;

public class AntiDiagonalStrategy implements WinningStrategy {
    @Override
    public boolean checkWinner(Symbol[][] board, Symbol symbol) {
        int rows = board.length;
        for (int i = 0; i < rows; i++) {
            int columns = board[i].length;
            if (rows != columns) {
                throw new IllegalArgumentException("Board is not square");
            }
            if (board[i][columns - 1 - i] != symbol) {
                return false;   
            }
        }
        return true;   
    }

    @Override
    public String getName() {
        return "AntiDiagonal";
    }
}
