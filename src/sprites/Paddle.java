package sprites;
import geometry.Rectangle;
import geometry.Point;
import geometry.Velocity;
import collision.Collidable;
import game.Game;

import biuoop.DrawSurface;
import java.awt.Color;

/**
 * Represents the paddle in the game, controlled by the player.
 */
public final class Paddle implements Sprite, Collidable {
    /** The keyboard sensor for reading key presses. */
    private biuoop.KeyboardSensor keyboard;
    /** The rectangle defining the paddle's position and size. */
    private Rectangle rect;
    /** The color of the paddle. */
    private final Color color;

    /** Thickness of the screen borders in pixels. */
    private static final int BORDER_SIZE = 20;
    /** Width of the GUI window in pixels. */
    private static final int GUI_WIDTH = 800;
    /** Number of hit regions on the paddle. */
    private static final int NUM_REGIONS = 5;
    /** Speed of the paddle in pixels per frame. */
    private static final int PADDLE_SPEED = 8;
    /** Angle returned when ball hits region 1. */
    private static final int REGION1_ANGLE = 300;
    /** Angle returned when ball hits region 2. */
    private static final int REGION2_ANGLE = 330;
    /** Angle returned when ball hits region 4. */
    private static final int REGION4_ANGLE = 30;
    /** Angle returned when ball hits region 5. */
    private static final int REGION5_ANGLE = 60;
    /** Index of paddle region 1. */
    private static final int REGION1 = 1;
    /** Index of paddle region 2. */
    private static final int REGION2 = 2;
    /** Index of paddle region 3 (center). */
    private static final int REGION3 = 3;
    /** Index of paddle region 4. */
    private static final int REGION4 = 4;
    /** Index of paddle region 5. */
    private static final int REGION5 = 5;

    private static final int ONE = 1;

    /**
     * Creates a new paddle.
     *
     * @param aKeyboard the keyboard sensor for reading key presses.
     * @param aRect     the rectangle representing the paddle.
     * @param aColor    the color of the paddle.
     */
    public Paddle(final biuoop.KeyboardSensor aKeyboard,
                  final Rectangle aRect, final Color aColor) {
        this.rect = aRect;
        this.color = aColor;
        this.keyboard = aKeyboard;
    }

    /**
     * Moves the paddle horizontally by the given amount.
     *
     * @param dx the amount to move the paddle.
     */
    private void movePaddle(final double dx) {
        double newX = this.rect.getUpperLeft().getX() + dx;
        if (newX < BORDER_SIZE) {
            newX = GUI_WIDTH - BORDER_SIZE - this.rect.getWidth();
        }
        if (newX + this.rect.getWidth() > GUI_WIDTH - BORDER_SIZE) {
            newX = BORDER_SIZE;
        }
        this.rect = new Rectangle(
                new Point(newX, this.rect.getUpperLeft().getY()),
                this.rect.getWidth(),
                this.rect.getHeight());
    }

    /**
     * Moves the paddle to the left.
     */
    public void moveLeft() {
        movePaddle(-PADDLE_SPEED);
    }

    /**
     * Moves the paddle to the right.
     */
    public void moveRight() {
        movePaddle(PADDLE_SPEED);
    }

    /**
     * Moves the paddle based on key presses.
     */
    public void timePassed() {
        if (keyboard.isPressed(biuoop.KeyboardSensor.LEFT_KEY)) {
            moveLeft();
        }
        if (keyboard.isPressed(biuoop.KeyboardSensor.RIGHT_KEY)) {
            moveRight();
        }
    }

    /**
     * Draws the paddle on the given DrawSurface.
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
     * Returns the collision rectangle of the paddle.
     *
     * @return the rectangle of the paddle.
     */
    public Rectangle getCollisionRectangle() {
        return this.rect;
    }

    /**
     * Returns the new velocity after a ball hits the paddle.
     * The paddle is divided into 5 regions, each returning a
     * different angle.
     *
     * @param hitter          the ball that hit the paddle.
     * @param collisionPoint  the point at which the collision occurred.
     * @param currentVelocity the velocity before the hit.
     * @return the new velocity after the hit.
     */
    public Velocity hit(final Ball hitter, final Point collisionPoint,
                        final Velocity currentVelocity) {
        double left = this.rect.getUpperLeft().getX();
        double regionSize = this.rect.getWidth() / NUM_REGIONS;
        int region = (int) ((collisionPoint.getX() - left)
                / regionSize) + ONE;
        double dx = currentVelocity.getDx();
        double dy = currentVelocity.getDy();
        double speed = Math.sqrt(dx * dx + dy * dy);
        if (region == REGION1) {
            return Velocity.fromAngleAndSpeed(REGION1_ANGLE, speed);
        }
        if (region == REGION2) {
            return Velocity.fromAngleAndSpeed(REGION2_ANGLE, speed);
        }
        if (region == REGION3) {
            return new Velocity(currentVelocity.getDx(),
                    -currentVelocity.getDy());
        }
        if (region == REGION4) {
            return Velocity.fromAngleAndSpeed(REGION4_ANGLE, speed);
        }
        if (region == REGION5) {
            return Velocity.fromAngleAndSpeed(REGION5_ANGLE, speed);
        }
        return new Velocity(currentVelocity.getDx(),
                -currentVelocity.getDy());
    }

    /**
     * Adds the paddle to the game as both a sprite and a collidable.
     *
     * @param g the game to add the paddle to.
     */
    public void addToGame(final Game g) {
        g.addSprite(this);
        g.addCollidable(this);
    }
}
