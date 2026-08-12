package m4;

public class ColumnWinningStrategy implements WinningStrategy {
    @Override
    public boolean checkWinner(Symbol[][] board, Symbol symbol){
        int columns = board[0].length;
        for (int i = 0; i < columns; i++) {
            int rows = board.length;
            if(rows != columns){
                throw new IllegalArgumentException("Board is not square");
            }
            for (int j = 0; j < rows; j++) {
                if (board[j][i] != symbol) {
                    break;
                }
                if (j == rows - 1) {
                    return true;
                }
            }
            if (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String getName() {
        return "Column";
    }
}
