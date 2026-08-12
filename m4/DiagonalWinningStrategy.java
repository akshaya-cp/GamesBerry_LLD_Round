package m4;

public class DiagonalWinningStrategy implements WinningStrategy {
    @Override
    public boolean checkWinner(Symbol[][] board, Symbol symbol) {
        int rows = board.length;
        for (int i = 0; i < rows; i++) {
            int columns = board[0].length;
            if(rows != columns){
                throw new IllegalArgumentException("Board is not square");
            }
            if (board[i][i] != symbol) {
                break;
            }
            if (i == rows - 1) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String getName() {
        return "Diagonal";
    }
}
