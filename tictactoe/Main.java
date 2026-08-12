package tictactoe;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<WinningStrategy> strategies = List.of(
            new RowWinningStrategy(),
            new ColumnWinningStrategy(),
            new DiagonalWinningStrategy(),
            new AntiDiagonalWinningStrategy()
        );

        Player akshaya = new Player("Akshaya", Symbol.X);
        Player bot = new Player("Bot", Symbol.O);

        // ---- Game 1: X wins by a row ----
        System.out.println("=== GAME 1: ROW WIN ===");
        Game game = new Game(3, List.of(akshaya, bot), strategies);

        int[][] moves = {{1,0},{0,0},{1,1},{0,1},{1,2}};
        for (int[] m : moves) {
            System.out.println(game.getCurrentPlayer() + " -> (" + m[0] + "," + m[1] + ")");
            game.makeMove(m[0], m[1]);
            game.printState();
        }

        // ---- Edge cases: demo must SURVIVE these ----
        System.out.println("=== EDGE CASES ===");

        try {
            game.makeMove(2, 2);
        } catch (IllegalStateException e) {
            System.out.println("Rejected (game over): " + e.getMessage());
        }

        Game g2 = new Game(3, List.of(akshaya, bot), strategies);
        g2.makeMove(0, 0);
        try {
            g2.makeMove(0, 0);
        } catch (IllegalStateException e) {
            System.out.println("Rejected (occupied): " + e.getMessage());
        }
        try {
            g2.makeMove(5, 5);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected (out of bounds): " + e.getMessage());
        }
        try {
            new Game(3, List.of(akshaya, new Player("Copy", Symbol.X)), strategies);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected (duplicate symbol): " + e.getMessage());
        }

        // ---- Game 2: draw ----
        System.out.println("\n=== GAME 2: DRAW ===");
        Game draw = new Game(3, List.of(akshaya, bot), strategies);
        int[][] drawMoves = {{0,0},{0,1},{0,2},{1,1},{1,0},{1,2},{2,1},{2,0},{2,2}};
        for (int[] m : drawMoves) {
            draw.makeMove(m[0], m[1]);
        }
        draw.printState();

        // ---- 4x4 to prove generalisation ----
        System.out.println("=== 4x4 BOARD ===");
        Game big = new Game(4, List.of(akshaya, bot), strategies);
        int[][] bigMoves = {{0,0},{1,1},{1,0},{2,2},{2,0},{3,3},{3,0}};
        for (int[] m : bigMoves) {
            big.makeMove(m[0], m[1]);
        }
        big.printState();
    }
}