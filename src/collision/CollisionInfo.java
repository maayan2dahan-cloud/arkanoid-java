package collision;
import geometry.Point;

/**
 * Holds information about a collision that occurred.
 */
public final class CollisionInfo {
    /** The point at which the collision occurs. */
    private final Point point;
    /** The collidable object involved in the collision. */
    private final Collidable collidable;

    /**
     * Creates a new CollisionInfo object.
     *
     * @param aPoint      the point at which the collision occurs.
     * @param aCollidable the collidable object involved in the collision.
     */
    public CollisionInfo(final Point aPoint,
                         final Collidable aCollidable) {
        this.point = aPoint;
        this.collidable = aCollidable;
    }

    /**
     * Returns the point at which the collision occurs.
     *
     * @return the collision point.
     */
    public Point collisionPoint() {
        return this.point;
    }

    /**
     * Returns the collidable object involved in the collision.
     *
     * @return the collidable object.
     */
    public Collidable collisionObject() {
        return this.collidable;
    }
}
