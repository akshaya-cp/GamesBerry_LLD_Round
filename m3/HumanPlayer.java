package m3;

public class HumanPlayer implements PlayerCapabilities {
    public int Position = 0;
    @Override
    public void incrementMoves(int cnt) {
        if(cnt < 0) {
            throw new IllegalArgumentException("Cannot move less than 0 spaces");
        }
        if(Position + cnt > 100) {
            throw new IllegalArgumentException("Cannot move more than 100 spaces");
        }
        Position += cnt;
    }

    @Override
    public void decrementMoves(int cnt) {
        if(cnt < 0) {
            throw new IllegalArgumentException("Cannot move less than 0 spaces");
        }
        if(Position - cnt < 0) {
            throw new IllegalArgumentException("Cannot move more than 100 spaces");
        }
        Position -= cnt;
    }

    @Override
    public int getPositionOnBoard() {
        return Position;
    }
    
}
