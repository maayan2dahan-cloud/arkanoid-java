/*
 * Name: Maayan Rachel Dahan
 * ID: 214141707
 */
package sprites;
import geometry.Point;
import geometry.Line;
import geometry.Velocity;
import collision.CollisionInfo;
import collision.GameEnvironment;
import game.Game;
import biuoop.DrawSurface;

/**
 * The Ball class represents a circle with a center point, radius, and color.
 * It maintains a velocity to handle movement and can draw itself.
 */
public final class Ball implements Sprite {
    /** The center point of the ball. */
    private Point center;
    /** The radius of the ball in pixels. */
    private int radius;
    /** The color of the ball. */
    private java.awt.Color color;
    /** The current velocity of the ball. */
    private Velocity velocity;
    /** The game environment used for collision detection. */
    private GameEnvironment environment;

    /** Small offset used to avoid re-collision after a hit. */
    private static final double EPSILON = 1.5;
    /** Minimum absolute value of dy to prevent horizontal trapping. */
    private static final double MIN_DY = 1.5;

    /**
     * Creates a new Ball with a specific center point, radius, and color.
     *
     * @param aCenter the center point of the ball.
     * @param r       the radius of the ball.
     * @param aColor  the color of the ball.
     */
    public Ball(final Point aCenter, final int r,
                final java.awt.Color aColor) {
        this.center = aCenter;
        this.radius = r;
        this.color = aColor;
    }

    /**
     * Returns the x-coordinate of the ball's center.
     *
     * @return the x-coordinate cast to an integer.
     */
    public int getX() {
        return (int) this.center.getX();
    }

    /**
     * Returns the y-coordinate of the ball's center.
     *
     * @return the y-coordinate cast to an integer.
     */
    public int getY() {
        return (int) this.center.getY();
    }

    /**
     * Returns the size (radius) of the ball.
     *
     * @return the radius of the ball.
     */
    public int getSize() {
        return this.radius;
    }

    /**
     * Returns the color of the ball.
     *
     * @return the color of the ball.
     */
    public java.awt.Color getColor() {
        return this.color;
    }

    /**
     * Sets the color of the ball.
     *
     * @param aColor the new color.
     */
    public void setColor(final java.awt.Color aColor) {
        this.color = aColor;
    }

    /**
     * Draws the ball on the given DrawSurface.
     *
     * @param surface the surface to draw the ball on.
     */
    public void drawOn(final DrawSurface surface) {
        surface.setColor(this.color);
        surface.fillCircle(this.getX(), this.getY(), this.radius);
        surface.setColor(java.awt.Color.BLACK);
        surface.drawCircle(this.getX(), this.getY(), this.radius);
    }

    /**
     * Sets the velocity of the ball using a Velocity object.
     *
     * @param v the new velocity of the ball.
     */
    public void setVelocity(final Velocity v) {
        this.velocity = v;
    }

    /**
     * Sets the velocity of the ball using dx and dy values.
     *
     * @param dx the change in x position per step.
     * @param dy the change in y position per step.
     */
    public void setVelocity(final double dx, final double dy) {
        this.velocity = new Velocity(dx, dy);
    }

    /**
     * Returns the current velocity of the ball.
     *
     * @return the velocity of the ball.
     */
    public Velocity getVelocity() {
        return this.velocity;
    }

    /**
     * Moves the ball one step based on its velocity and the game environment.
     */
    public void moveOneStep() {
        Point nextStep = this.velocity.applyToPoint(this.center);
        Line trajectory = new Line(this.center, nextStep);
        CollisionInfo info =
                this.environment.getClosestCollision(trajectory);
        if (info == null) {
            this.center = nextStep;
        } else {
            double dx = this.velocity.getDx();
            double dy = this.velocity.getDy();
            this.center = new Point(
                    info.collisionPoint().getX() - dx * EPSILON,
                    info.collisionPoint().getY() - dy * EPSILON);
            this.velocity = info.collisionObject().hit(
                    this, info.collisionPoint(), this.velocity);
            if (Math.abs(this.velocity.getDy()) < MIN_DY) {
                double sign = (this.velocity.getDy() >= 0) ? 1 : -1;
                this.velocity = new Velocity(
                        this.velocity.getDx(), sign * MIN_DY);
            }
        }
    }

    /**
     * Notifies the ball that time has passed and moves it one step.
     */
    public void timePassed() {
        this.moveOneStep();
    }

    /**
     * Sets the game environment for the ball.
     *
     * @param anEnvironment the game environment.
     */
    public void setEnvironment(final GameEnvironment anEnvironment) {
        this.environment = anEnvironment;
    }

    /**
     * Adds the ball to the game as a sprite.
     *
     * @param g the game to add the ball to.
     */
    public void addToGame(final Game g) {
        g.addSprite(this);
    }

    /**
     * Removes the ball from the game.
     *
     * @param g the game to remove the ball from.
     */
    public void removeFromGame(final Game g) {
        g.removeSprite(this);
    }
}
