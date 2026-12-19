package listeners;
import game.Game;
import sprites.Block;
import sprites.Ball;

/**
 * BallRemover removes balls from the game when they hit the death-region
 * block at the bottom of the screen, and decrements the ball counter.
 */
public final class BallRemover implements HitListener {
    /** The game from which balls will be removed. */
    private final Game game;
    /** Counter tracking the number of balls still in play. */
    private final Counter remainingBalls;
    private static final int ONE = 1;

    /**
     * Creates a new BallRemover.
     *
     * @param aGame           the game from which balls will be removed.
     * @param aRemainingBalls counter tracking the number of remaining balls.
     */
    public BallRemover(final Game aGame,
                       final Counter aRemainingBalls) {
        this.game = aGame;
        this.remainingBalls = aRemainingBalls;
    }

    /**
     * Called when a ball hits the death-region block.
     * Removes the ball from the game and decrements the ball counter.
     *
     * @param beingHit the death-region block (not modified).
     * @param hitter   the ball that reached the bottom of the screen.
     */
    public void hitEvent(final Block beingHit, final Ball hitter) {
        hitter.removeFromGame(this.game);
        this.remainingBalls.decrease(ONE);
    }
}
