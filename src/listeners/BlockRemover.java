package listeners;
import game.Game;
import sprites.Block;
import sprites.Ball;

/**
 * BlockRemover removes blocks from the game when they are hit
 * by a ball of a different color, and keeps count of remaining blocks.
 */
public final class BlockRemover implements HitListener {
    /** The game from which blocks will be removed. */
    private final Game game;
    /** Counter tracking the number of blocks still in play. */
    private final Counter remainingBlocks;

    private static final int ONE = 1;


    /**
     * Creates a new BlockRemover.
     *
     * @param aGame            the game from which blocks will be removed.
     * @param aRemainingBlocks counter tracking the number of remaining blocks.
     */
    public BlockRemover(final Game aGame,
                        final Counter aRemainingBlocks) {
        this.game = aGame;
        this.remainingBlocks = aRemainingBlocks;
    }

    /**
     * Called when a block is hit. Removes the block from the game,
     * unregisters this listener, and decrements the block counter.
     *
     * @param beingHit the block that was hit.
     * @param hitter   the ball that hit the block.
     */
    public void hitEvent(final Block beingHit, final Ball hitter) {
        beingHit.removeHitListener(this);
        beingHit.removeFromGame(this.game);
        this.remainingBlocks.decrease(ONE);
    }
}
