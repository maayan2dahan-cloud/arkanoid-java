package collision;
import geometry.Point;
import geometry.Line;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents the game environment, which holds all the collidable objects.
 */
public final class GameEnvironment {
    /** The list of collidable objects in this environment. */
    private final List<Collidable> collidables = new ArrayList<>();

    /**
     * Adds a collidable to the environment.
     *
     * @param c the collidable to add.
     */
    public void addCollidable(final Collidable c) {
        collidables.add(c);
    }

    /**
     * Removes a collidable from the environment.
     *
     * @param c the collidable to remove.
     */
    public void removeCollidable(final Collidable c) {
        collidables.remove(c);
    }

    /**
     * Returns the closest collision on the given trajectory.
     * Returns null if no collision will occur.
     *
     * @param trajectory the line representing the movement path.
     * @return the closest collision info, or null if none exists.
     */
    public CollisionInfo getClosestCollision(final Line trajectory) {
        Point closest = null;
        Collidable closestCollidable = null;
        for (Collidable c : collidables) {
            Point p = trajectory.closestIntersectionToStartOfLine(
                    c.getCollisionRectangle());
            if (p == null) {
                continue;
            }
            if (closest == null
                    || p.distance(trajectory.start())
                    < closest.distance(trajectory.start())) {
                closest = p;
                closestCollidable = c;
            }
        }
        if (closestCollidable == null) {
            return null;
        }
        return new CollisionInfo(closest, closestCollidable);
    }
}
