package sprites;
import listeners.Counter;
import game.Game;

import biuoop.DrawSurface;
import java.awt.Color;

/**
 * ScoreIndicator is a Sprite that displays the current score at the top
 * of the screen. It holds a reference to the score Counter, which is
 * updated by ScoreTrackingListener.
 */
public final class ScoreIndicator implements Sprite {
    /** Screen width used for drawing the score bar. */
    private static final int GUI_WIDTH = 800;
    /** Height of the score bar in pixels. */
    private static final int BAR_HEIGHT = 20;
    /** Font size for the score text. */
    private static final int FONT_SIZE = 14;
    /** X position of the score text. */
    private static final int TEXT_X = 350;
    /** Y position of the score text. */
    private static final int TEXT_Y = 14;

    /** The counter holding the player's current score. */
    private final Counter score;
    /** The background color of the score bar. */
    private final Color barColor;

    /**
     * Creates a new ScoreIndicator.
     *
     * @param aScore    the counter holding the player's current score.
     * @param aBarColor the background color of the score bar.
     */
    public ScoreIndicator(final Counter aScore, final Color aBarColor) {
        this.score = aScore;
        this.barColor = aBarColor;
    }

    /**
     * Draws the score bar at the top of the screen.
     *
     * @param d the surface to draw on.
     */
    public void drawOn(final DrawSurface d) {
        d.setColor(this.barColor);
        d.fillRectangle(0, 0, GUI_WIDTH, BAR_HEIGHT);
        d.setColor(Color.BLACK);
        d.drawRectangle(0, 0, GUI_WIDTH, BAR_HEIGHT);
        d.setColor(Color.WHITE);
        d.drawText(TEXT_X, TEXT_Y,
                   "Score: " + this.score.getValue(), FONT_SIZE);
    }

    /**
     * Nothing to update each frame for the score indicator.
     */
    public void timePassed() {
    }

    /**
     * Adds this ScoreIndicator to the game as a sprite.
     *
     * @param g the game to add to.
     */
    public void addToGame(final Game g) {
        g.addSprite(this);
    }
}
