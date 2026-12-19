package sprites;

import biuoop.DrawSurface;

/**
 * Represents a sprite -- a game object that can be drawn to the screen.
 */
public interface Sprite {
    /**
     * Draws the sprite to the given DrawSurface.
     *
     * @param d the surface to draw on.
     */
    void drawOn(DrawSurface d);

    /**
     * Notifies the sprite that time has passed.
     */
    void timePassed();
}
