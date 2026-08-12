package m3;

import java.util.List;

public class CountingMoveLog {
    private int moveCount = 0;
    private final MoveLog moves = new MoveLog();

    public void recordMove(String move) {
        moveCount++;
        moves.recordMove(move);
    }
    public void recordMoves(List<String> newMoves) {
        moveCount += newMoves.size();   // batch size, not total
        moves.recordMoves(newMoves);
    }

    public int getMoveCount() { return moveCount; }

    public int size() {
        return moves.size();
    }
}