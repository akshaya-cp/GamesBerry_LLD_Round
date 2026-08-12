package m3;

import java.util.List;

public class MoveCountTest {
    public static void main(String[] args) {
        CountingMoveLog log = new CountingMoveLog();   // concrete type, so getMoveCount is visible
        log.recordMoves(List.of("a", "b", "c"));
        System.out.println("actual=" + log.size() + " counted=" + log.getMoveCount());
        log.recordMoves(List.of("d", "e", "f"));
        System.out.println("actual=" + log.size() + " counted=" + log.getMoveCount());
    }
}
