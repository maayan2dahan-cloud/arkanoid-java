package listeners;
import sprites.Block;
import sprites.Ball;

/**
 * Objects that want to be notified of hits implement this interface.
 */
public interface HitListener {
    /**
     * Called whenever the beingHit object is hit.
     *
     * @param beingHit the block that was hit.
     * @param hitter   the ball that hit the block.
     */
    void hitEvent(Block beingHit, Ball hitter);
}
