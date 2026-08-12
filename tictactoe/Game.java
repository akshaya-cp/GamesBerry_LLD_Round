package tictactoe;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Game {
    private final Board board;
    private final List<WinningStrategy> strategies;
    private final List<Player> players;
    private int currentPlayerIndex;
    private GameStatus status;
    private Player winner;
    private String winningCondition;

    public Game(int boardSize, List<Player> players, List<WinningStrategy> strategies) {
        if(players == null || players.size() < 2) {
            throw new IllegalArgumentException("Must have at least 2 players");
        }
        if(strategies == null || strategies.isEmpty()){
            throw new IllegalArgumentException("Must have at least 1 strategy");
        }
        this.board = new Board(boardSize);
        this.players = new ArrayList<>(players);
        this.strategies = new ArrayList<>(strategies);
        this.currentPlayerIndex = 0;
        this.status = GameStatus.IN_PROGRESS;
    }

    public void validateUniqueSymbols(List<Player> players) {
        for (int i = 0; i < players.size(); i++) {
            for (int j = i + 1; j < players.size(); j++) {
                if (players.get(i).getSymbol() == players.get(j).getSymbol()) {
                    throw new IllegalArgumentException("Players must have unique symbols");
                }
            }
        }
    }

    public void makeMove(int row, int col) {
        if(status != GameStatus.IN_PROGRESS){
            throw new IllegalStateException("Game is not in progress");
        }
        Player player = players.get(currentPlayerIndex);
        board.placeMove(row, col, player.getSymbol());
        for(WinningStrategy strategy: strategies) {
            if(strategy.checkWinner(board, player.getSymbol())) {
                status = GameStatus.WIN;
                winner = player;
                winningCondition = strategy.getName();
                break;
            }
        }
        if(board.isFull()){
            status = GameStatus.DRAW;
            return;
        }

        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }

    public Player getCurrentPlayer() { return players.get(currentPlayerIndex); }
    public GameStatus getStatus() { return status; }
    public Player getWinner() { return winner; }
    public String getWinningCondition() { return winningCondition; }

    public List<Player> getPlayers() { return Collections.unmodifiableList(players); }

    public void printState() {
        board.display();
        if (status == GameStatus.WIN) {
            System.out.println("Winner: " + winner + " via " + winningCondition + "\n");
        } else if (status == GameStatus.DRAW) {
            System.out.println("Draw.\n");
        }
    }
}
