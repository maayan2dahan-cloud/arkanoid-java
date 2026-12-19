package listeners;
import sprites.Block;
import sprites.Ball;

/**
 * ScoreTrackingListener updates the score counter whenever a block is
 * removed (hit by a ball of a different color).
 */
public final class ScoreTrackingListener implements HitListener {
    /** Points awarded for each block that is removed. */
    private static final int POINTS_PER_BLOCK = 5;
    /** The counter that tracks the player's score. */
    private final Counter currentScore;

    /**
     * Creates a new ScoreTrackingListener.
     *
     * @param scoreCounter the counter that tracks the player's score.
     */
    public ScoreTrackingListener(final Counter scoreCounter) {
        this.currentScore = scoreCounter;
    }

    /**
     * Called when a block is hit and removed. Awards points to the score.
     *
     * @param beingHit the block that was hit.
     * @param hitter   the ball that hit the block.
     */
    public void hitEvent(final Block beingHit, final Ball hitter) {
        this.currentScore.increase(POINTS_PER_BLOCK);
    }
}
