package m4;

import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        WinChecker checker = new WinChecker(
            List.of(new RowWinningStrategy(), new ColumnWinningStrategy(), new DiagonalWinningStrategy(), new AntiDiagonalStrategy(), new CornerWinningStrategty())
        );

        // Case 1: 3x3, X wins middle row
        Symbol[][] board1 = { {Symbol.O, Symbol.O, Symbol.X}, {Symbol.X, Symbol.X, Symbol.X}, {Symbol.O, Symbol.O, Symbol.EMPTY} };
        System.out.println(checker.findWin(board1, Symbol.X));

        // Case 2: 3x3, O wins column 1 (trap: no accidental diagonal match)
        Symbol[][] board2 = { {Symbol.O, Symbol.X, Symbol.EMPTY}, {Symbol.O, Symbol.X, Symbol.X}, {Symbol.O, Symbol.O, Symbol.X} };
        System.out.println(checker.findWin(board2, Symbol.O));

        // Case 3: 3x3, X wins main diagonal
        Symbol[][] board3 = { {Symbol.X, Symbol.O, Symbol.O}, {Symbol.O, Symbol.X, Symbol.O}, {Symbol.O, Symbol.O, Symbol.X} };
        System.out.println(checker.findWin(board3, Symbol.X));

        // Case 4: 3x3, O wins anti-diagonal
        Symbol[][] board4 = { {Symbol.X, Symbol.X, Symbol.O}, 
                              {Symbol.X, Symbol.O, Symbol.X}, 
                              {Symbol.O, Symbol.X, Symbol.X} };
        System.out.println(checker.findWin(board4, Symbol.O));

        // Case 5: 3x3, full board, genuine draw
        Symbol[][] board5 = { {Symbol.X, Symbol.O, Symbol.X}, {Symbol.X, Symbol.O, Symbol.O}, {Symbol.O, Symbol.X, Symbol.X} };
        System.out.println(checker.findWin(board5, Symbol.X));

        // Case 6: 4x4, X wins a column
        Symbol[][] board6 = { {Symbol.X, Symbol.O, Symbol.O, Symbol.O}, {Symbol.X, Symbol.X, Symbol.O, Symbol.X}, {Symbol.X, Symbol.O, Symbol.X, Symbol.O}, {Symbol.X, Symbol.O, Symbol.X, Symbol.O} };
        System.out.println(checker.findWin(board6, Symbol.X));

        Symbol[][] board7 = { 
                {Symbol.X, Symbol.O, Symbol.O, Symbol.X}, 
                {Symbol.X, Symbol.O, Symbol.O, Symbol.X}, 
                {Symbol.O, Symbol.O, Symbol.X, Symbol.O}, 
                {Symbol.X, Symbol.O, Symbol.X, Symbol.X} };
        System.out.println(checker.findWin(board7, Symbol.X));

        // Case 7: null board
        try {
            System.out.println(checker.findWin(null, Symbol.X));
        } catch (Exception e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // Case 8: jagged board
        try {
            Symbol[][] jagged = { {Symbol.X, Symbol.O, Symbol.X}, {Symbol.O, Symbol.X}, {Symbol.X, Symbol.O, Symbol.X} };
            System.out.println(checker.findWin(jagged, Symbol.X));
        } catch (Exception e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // Case 9: Symbol.EMPTY passed as target
        try {
            System.out.println(checker.findWin(board1, Symbol.EMPTY));
        } catch (Exception e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}