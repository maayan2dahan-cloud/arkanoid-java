package collision;
import geometry.Rectangle;
import geometry.Point;
import geometry.Velocity;
import sprites.Ball;

/**
 * Represents an object that can be collided with.
 */
public interface Collidable {
    /**
     * Returns the collision shape of the object.
     *
     * @return the rectangle representing the collision shape.
     */
    Rectangle getCollisionRectangle();

    /**
     * Notifies the object that a collision occurred at the given point.
     * Returns the new velocity after the hit.
     *
     * @param hitter          the ball that caused the collision.
     * @param collisionPoint  the point at which the collision occurred.
     * @param currentVelocity the velocity of the object before the hit.
     * @return the new velocity after the hit.
     */
    Velocity hit(Ball hitter, Point collisionPoint,
                 Velocity currentVelocity);
}
