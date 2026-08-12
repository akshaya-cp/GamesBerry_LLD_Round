package m4;

public class CornerWinningStrategty implements WinningStrategy {
    @Override
    public boolean checkWinner(Symbol[][] board, Symbol symbol) {
        int rows = board.length;
        int columns = board[0].length;
        return board[0][0] == symbol && board[0][columns - 1] == symbol && board[rows - 1][0] == symbol && board[rows - 1][columns - 1] == symbol;
    }

    @Override
    public String getName() {
        return "Corner";
    }
}
