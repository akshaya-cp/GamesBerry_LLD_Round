package m3;

import java.util.ArrayList;
import java.util.List;

public class MoveLog {
    private final List<String> moves = new ArrayList<>();

    public void recordMove(String move) {
        moves.add(move);
    }

    public void recordMoves(List<String> moves) {
        for(String m:moves){
            recordMove(m);
        }
    }

    public int size() {
        return moves.size();
    }


    
}
