package m3;

public class Player {
    private PlayerCapabilities capabilities;
    private GameMode gameMode;

    public Player(PlayerCapabilities capabilities, GameMode gameMode) {
        this.capabilities = capabilities;
        this.gameMode = gameMode;
    }

    public void playMode() {
        gameMode.play();
    }

    public void moveGood(int cnt) {
        if(cnt < 0) {
            throw new IllegalArgumentException("Cannot move less than 0 spaces");
        }
        if(capabilities.getPositionOnBoard() + cnt > 100) {
            throw new IllegalArgumentException("Cannot move more than 100 spaces");
        }
        capabilities.incrementMoves(cnt);
    }

    public void snakeBite(int cnt) {
        if(cnt < 0) {
            throw new IllegalArgumentException("Cannot move less than 0 spaces");
        }
        if(capabilities.getPositionOnBoard() - cnt < 0) {
            throw new IllegalArgumentException("Cannot move more than 100 spaces");
        }
        capabilities.decrementMoves(cnt);
    }
}
