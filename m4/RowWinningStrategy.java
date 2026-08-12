package m4;

public class RowWinningStrategy implements WinningStrategy {
    @Override
    public boolean checkWinner(Symbol[][] board, Symbol symbol) {
        int rows = board.length;
        for (int i = 0; i < rows; i++) {
            int columns = board[i].length;
            if(rows != columns){
                throw new IllegalArgumentException("Board is not square");
            }
            for(int j = 0 ; j < columns; j++){
                if(board[i][j] != symbol){
                    break;
                }
                if(j == columns-1){
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public String getName() {
        return "Row";
    }
}
