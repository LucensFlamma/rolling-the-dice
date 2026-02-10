package rolling_the_dice;

public class GameResult {
    private final int attempts;

    public GameResult(int attempts) {
        this.attempts = attempts;
    }

    public int getAttempts() {
        return attempts;
    }
}
