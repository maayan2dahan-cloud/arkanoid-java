package sprites;

import java.util.ArrayList;
import java.util.List;
import biuoop.DrawSurface;

/**
 * Represents a collection of sprites in the game.
 */
public final class SpriteCollection {
    /** The list of sprites managed by this collection. */
    private final List<Sprite> sprites = new ArrayList<>();

    /**
     * Adds a sprite to the collection.
     *
     * @param s the sprite to add.
     */
    public void addSprite(final Sprite s) {
        sprites.add(s);
    }

    /**
     * Removes a sprite from the collection.
     *
     * @param s the sprite to remove.
     */
    public void removeSprite(final Sprite s) {
        sprites.remove(s);
    }

    /**
     * Notifies all sprites that time has passed.
     * Iterates over a copy of the list so that listeners which remove
     * sprites during a timePassed() call do not cause a
     * ConcurrentModificationException.
     */
    public void notifyAllTimePassed() {
        List<Sprite> copy = new ArrayList<>(this.sprites);
        for (Sprite s : copy) {
            s.timePassed();
        }
    }

    /**
     * Draws all sprites on the given DrawSurface.
     *
     * @param d the surface to draw on.
     */
    public void drawAllOn(final DrawSurface d) {
        for (Sprite s : sprites) {
            s.drawOn(d);
        }
    }
}
