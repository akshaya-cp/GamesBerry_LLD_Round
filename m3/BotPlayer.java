package m3;

public class BotPlayer implements PlayerCapabilities{
    private int Position = 0;
    @Override
    public int getPositionOnBoard() {
        return Position;
    }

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

}
