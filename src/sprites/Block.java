package sprites;
import geometry.Rectangle;
import geometry.Point;
import geometry.Velocity;
import collision.Collidable;
import listeners.HitListener;
import listeners.HitNotifier;
import game.Game;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import biuoop.DrawSurface;

/**
 * Represents a rectangular block that can be collided with and drawn.
 * Implements the HitNotifier pattern to inform listeners when hit.
 */
public final class Block implements Collidable, Sprite, HitNotifier {
    /** The rectangle defining this block's position and size. */
    private final Rectangle rect;
    /** The fill color of this block. */
    private final Color color;
    /** Whether hitting this block changes the ball's color. */
    private final boolean changesBallColor;
    /** The list of listeners to notify when this block is hit. */
    private final List<HitListener> hitListeners = new ArrayList<>();
    /** Tolerance for floating-point comparisons. */
    private static final double EPSILON = 0.00001;


    /**
     * Creates a game block that changes the ball's color on hit.
     *
     * @param aRect  the rectangle defining this block.
     * @param aColor the fill color of this block.
     */
    public Block(final Rectangle aRect, final Color aColor) {
        this(aRect, aColor, true);
    }
    /**
     * Creates a block with explicit control over ball-color-change behavior.
     *
     * @param aRect             the rectangle defining this block.
     * @param aColor            the fill color of this block.
     * @param aChangesBallColor true if hitting this block changes ball color.
     */
    public Block(final Rectangle aRect, final Color aColor,
                 final boolean aChangesBallColor) {
        this.rect = aRect;
        this.color = aColor;
        this.changesBallColor = aChangesBallColor;
    }

    /**
     * Adds a HitListener to be notified when this block is hit.
     *
     * @param hl the listener to add.
     */
    public void addHitListener(final HitListener hl) {
        hitListeners.add(hl);
    }

    /**
     * Removes a HitListener from this block's notification list.
     *
     * @param hl the listener to remove.
     */
    public void removeHitListener(final HitListener hl) {
        hitListeners.remove(hl);
    }

    /**
     * Notifies all registered listeners that this block was hit.
     *
     * @param hitter the ball that hit this block.
     */
    private void notifyHit(final Ball hitter) {
        List<HitListener> listeners = new ArrayList<>(this.hitListeners);
        for (HitListener hl : listeners) {
            hl.hitEvent(this, hitter);
        }
    }

    /**
     * Returns true if the given ball has the same color as this block.
     *
     * @param ball the ball to compare colors with.
     * @return true if colors match, false otherwise.
     */
    public boolean ballColorMatch(final Ball ball) {
        return this.color.equals(ball.getColor());
    }

    /**
     * Removes this block from the given game.
     *
     * @param game the game to remove this block from.
     */
    public void removeFromGame(final Game game) {
        game.removeSprite(this);
        game.removeCollidable(this);
    }

    /**
     * Returns the collision rectangle of this block.
     *
     * @return the rectangle representing the collision shape.
     */
    public Rectangle getCollisionRectangle() {
        return this.rect;
    }

    /**
     * Handles a collision with a ball and returns the new velocity.
     * If the ball has a different color, it changes to this block's color
     * and all listeners are notified.
     *
     * @param hitter          the ball that hit this block.
     * @param collisionPoint  the point at which the collision occurred.
     * @param currentVelocity the velocity of the ball before the hit.
     * @return the new velocity after the hit.
     */
    public Velocity hit(final Ball hitter, final Point collisionPoint,
                        final Velocity currentVelocity) {
        double dx = currentVelocity.getDx();
        double dy = currentVelocity.getDy();
        if (isTopOrBottom(collisionPoint)) {
            dy = -dy;
        }
        if (isLeftOrRight(collisionPoint)) {
            dx = -dx;
        }
        if (!ballColorMatch(hitter)) {
            if (this.changesBallColor) {
                hitter.setColor(this.color);
            }
            this.notifyHit(hitter);
        }
        return new Velocity(dx, dy);
    }

    /**
     * Returns true if the given point is on the top or bottom edge.
     *
     * @param p the point to check.
     * @return true if on top or bottom edge, false otherwise.
     */
    public boolean isTopOrBottom(final Point p) {
        double y = p.getY();
        double topY = this.rect.getUpperLeft().getY();
        double bottomY = topY + this.rect.getHeight();
        return Math.abs(y - topY) < EPSILON
                || Math.abs(y - bottomY) < EPSILON;
    }

    /**
     * Returns true if the given point is on the left or right edge.
     *
     * @param p the point to check.
     * @return true if on left or right edge, false otherwise.
     */
    public boolean isLeftOrRight(final Point p) {
        double x = p.getX();
        double topX = this.rect.getUpperLeft().getX();
        double bottomX = topX + this.rect.getWidth();
        return Math.abs(x - topX) < EPSILON
                || Math.abs(x - bottomX) < EPSILON;
    }

    /**
     * Does nothing — blocks do not update over time.
     */
    public void timePassed() {
    }

    /**
     * Draws this block on the given DrawSurface.
     *
     * @param d the surface to draw on.
     */
    public void drawOn(final DrawSurface d) {
        d.setColor(this.color);
        int x = (int) this.rect.getUpperLeft().getX();
        int y = (int) this.rect.getUpperLeft().getY();
        int width = (int) this.rect.getWidth();
        int height = (int) this.rect.getHeight();
        d.fillRectangle(x, y, width, height);
        d.setColor(java.awt.Color.BLACK);
        d.drawRectangle(x, y, width, height);
    }

    /**
     * Adds this block to the game as both a sprite and a collidable.
     *
     * @param g the game to add this block to.
     */
    public void addToGame(final Game g) {
        g.addSprite(this);
        g.addCollidable(this);
    }
}
