/*
 * Name: Maayan Rachel Dahan
 * ID: 214141707
 */

package game;
import geometry.Point;
import geometry.Rectangle;
import sprites.Ball;
import sprites.Block;
import sprites.Paddle;
import sprites.SpriteCollection;
import sprites.ScoreIndicator;
import sprites.Sprite;
import collision.Collidable;
import collision.GameEnvironment;
import listeners.BlockRemover;
import listeners.BallRemover;
import listeners.ScoreTrackingListener;
import listeners.Counter;
import java.awt.Color;
import biuoop.DrawSurface;

/**
 * Represents the game, holding the sprites and collidables
 * and running the animation loop.
 */
public final class Game {
    /** The collection of all sprites in the game. */
    private SpriteCollection sprites;
    /** The game environment holding all collidables. */
    private GameEnvironment environment;
    /** The GUI window. */
    private biuoop.GUI gui;
    /** Sleeper used for frame timing. */
    private biuoop.Sleeper sleeper;
    /** Counter for blocks still in play. */
    private Counter remainingBlocks;
    /** Counter for balls still in play. */
    private Counter remainingBalls;
    /** Counter for the player's score. */
    private Counter score;

    /** Width of the GUI window in pixels. */
    private static final int GUI_WIDTH = 800;
    /** Height of the GUI window in pixels. */
    private static final int GUI_HEIGHT = 600;
    /** Thickness of the border blocks in pixels. */
    private static final int BORDER_SIZE = 20;
    /** Target frames per second. */
    private static final int FRAMES_PER_SECOND = 60;
    /** Radius of each ball in pixels. */
    private static final int BALL_RADIUS = 5;
    /** Width of each game block in pixels. */
    private static final int BLOCK_WIDTH = 50;
    /** Height of each game block in pixels. */
    private static final int BLOCK_HEIGHT = 20;
    /** Width of the paddle in pixels. */
    private static final int PADDLE_WIDTH = 100;
    /** Height of the paddle in pixels. */
    private static final int PADDLE_HEIGHT = 20;
    /** Y coordinate where the first row of blocks starts. */
    private static final int BLOCKS_START_Y = 100;
    /** X coordinate of ball 1's starting position. */
    private static final int BALL1_X = 350;
    /** Y coordinate of ball 1's starting position. */
    private static final int BALL1_Y = 500;
    /** X coordinate of ball 2's starting position. */
    private static final int BALL2_X = 450;
    /** Y coordinate of ball 2's starting position. */
    private static final int BALL2_Y = 480;
    /** Speed of each ball in pixels per frame. */
    private static final double BALL_VELOCITY = 4;
    /** X coordinate of the paddle's starting position. */
    private static final int PADDLE_X = 350;
    /** Y coordinate of the paddle's starting position. */
    private static final int PADDLE_Y = 560;
    /** Number of rows of game blocks. */
    private static final int NUM_ROWS = 6;
    /** Maximum number of blocks in the first row. */
    private static final int MAX_BLOCKS_IN_ROW = 12;
    /** Milliseconds conversion factor. */
    private static final int MILLISECONDS_IN_SECOND = 1000;
    /** Bonus score awarded for clearing all blocks. */
    private static final int LEVEL_CLEAR_BONUS = 100;

    /** Number of blocks in row 2. */
    private static final int ROW2_BLOCKS = 11;
    /** Number of blocks in row 3. */
    private static final int ROW3_BLOCKS = 10;
    /** Number of blocks in row 4. */
    private static final int ROW4_BLOCKS = 9;
    /** Number of blocks in row 5. */
    private static final int ROW5_BLOCKS = 8;
    /** Number of blocks in row 6. */
    private static final int ROW6_BLOCKS = 7;

    /** Red component of the border color. */
    private static final int BORDER_R = 30;
    /** Green component of the border color. */
    private static final int BORDER_G = 130;
    /** Blue component of the border color. */
    private static final int BORDER_B = 30;
    /** Border color — dark green. */
    private static final Color BORDER_COLOR =
            new Color(BORDER_R, BORDER_G, BORDER_B);

    /** Red component of the paddle color. */
    private static final int PADDLE_R = 0;
    /** Green component of the paddle color. */
    private static final int PADDLE_G = 100;
    /** Blue component of the paddle color. */
    private static final int PADDLE_B = 120;
    /** Paddle color — dark teal. */
    private static final Color PADDLE_COLOR =
            new Color(PADDLE_R, PADDLE_G, PADDLE_B);

    /** Red component of the score bar color. */
    private static final int SCORE_R = 70;
    /** Green component of the score bar color. */
    private static final int SCORE_G = 120;
    /** Blue component of the score bar color. */
    private static final int SCORE_B = 200;
    /** Score bar background color — blue. */
    private static final Color SCORE_BAR_COLOR =
            new Color(SCORE_R, SCORE_G, SCORE_B);

    /** Red component of block-row color 1 (purple). */
    private static final int C1R = 150;
    /** Green component of block-row color 1. */
    private static final int C1G = 100;
    /** Blue component of block-row color 1. */
    private static final int C1B = 210;
    /** Red component of block-row color 2 (pink). */
    private static final int C2R = 220;
    /** Green component of block-row color 2. */
    private static final int C2G = 100;
    /** Blue component of block-row color 2. */
    private static final int C2B = 130;
    /** Red component of block-row color 3 (red). */
    private static final int C3R = 200;
    /** Green component of block-row color 3. */
    private static final int C3G = 50;
    /** Blue component of block-row color 3. */
    private static final int C3B = 50;
    /** Red component of block-row color 4 (blue). */
    private static final int C4R = 50;
    /** Green component of block-row color 4. */
    private static final int C4G = 130;
    /** Blue component of block-row color 4. */
    private static final int C4B = 220;
    /** Red component of block-row color 5 (teal). */
    private static final int C5R = 0;
    /** Green component of block-row color 5. */
    private static final int C5G = 150;
    /** Blue component of block-row color 5. */
    private static final int C5B = 136;
    /** Red component of block-row color 6 (light blue). */
    private static final int C6R = 100;
    /** Green component of block-row color 6. */
    private static final int C6G = 200;
    /** Blue component of block-row color 6. */
    private static final int C6B = 220;

    private static final int ONE = 1;

    /**
     * Adds a collidable to the game environment.
     *
     * @param c the collidable to add.
     */
    public void addCollidable(final Collidable c) {
        environment.addCollidable(c);
    }

    /**
     * Adds a sprite to the game.
     *
     * @param s the sprite to add.
     */
    public void addSprite(final Sprite s) {
        sprites.addSprite(s);
    }

    /**
     * Removes a collidable from the game environment.
     *
     * @param c the collidable to remove.
     */
    public void removeCollidable(final Collidable c) {
        environment.removeCollidable(c);
    }

    /**
     * Removes a sprite from the game.
     *
     * @param s the sprite to remove.
     */
    public void removeSprite(final Sprite s) {
        sprites.removeSprite(s);
    }

    /**
     * Creates a new game.
     */
    public Game() {
        this.sprites = new SpriteCollection();
        this.environment = new GameEnvironment();
        this.sleeper = new biuoop.Sleeper();
    }

    /**
     * Initializes the game: creates blocks, balls, paddle, borders,
     * death region, listeners, and the score indicator.
     */
    public void initialize() {
        this.gui = new biuoop.GUI("Arkanoid", GUI_WIDTH, GUI_HEIGHT);
        this.score = new Counter(0);
        this.remainingBlocks = new Counter(0);
        this.remainingBalls = new Counter(0);

        BlockRemover blockRemover =
                new BlockRemover(this, this.remainingBlocks);
        ScoreTrackingListener scoreTracker =
                new ScoreTrackingListener(this.score);

        Ball ball1 = new Ball(
                new Point(BALL1_X, BALL1_Y), BALL_RADIUS,
                java.awt.Color.WHITE);
        ball1.setVelocity(BALL_VELOCITY, -BALL_VELOCITY);
        ball1.setEnvironment(this.environment);
        ball1.addToGame(this);
        this.remainingBalls.increase(ONE);

        Ball ball2 = new Ball(
                new Point(BALL2_X, BALL2_Y), BALL_RADIUS,
                java.awt.Color.RED);
        ball2.setVelocity(-BALL_VELOCITY, -BALL_VELOCITY);
        ball2.setEnvironment(this.environment);
        ball2.addToGame(this);
        this.remainingBalls.increase(1);

        Block top = new Block(
                new Rectangle(new Point(0, BORDER_SIZE),
                        GUI_WIDTH, BORDER_SIZE), BORDER_COLOR, false);
        Block left = new Block(
                new Rectangle(new Point(0, 0),
                        BORDER_SIZE, GUI_HEIGHT), BORDER_COLOR, false);
        Block right = new Block(
                new Rectangle(new Point(GUI_WIDTH - BORDER_SIZE, 0),
                        BORDER_SIZE, GUI_HEIGHT), BORDER_COLOR, false);
        top.addToGame(this);
        left.addToGame(this);
        right.addToGame(this);

        Block bottomVisual = new Block(
                new Rectangle(
                        new Point(0, GUI_HEIGHT - BORDER_SIZE),
                        GUI_WIDTH, BORDER_SIZE), BORDER_COLOR);
        this.addSprite(bottomVisual);

        BallRemover ballRemover =
                new BallRemover(this, this.remainingBalls);
        Block deathRegion = new Block(
                new Rectangle(new Point(0, GUI_HEIGHT),
                        GUI_WIDTH, BORDER_SIZE), Color.BLACK, false);
        deathRegion.addHitListener(ballRemover);
        deathRegion.addToGame(this);

        biuoop.KeyboardSensor keyboard = gui.getKeyboardSensor();
        Paddle paddle = new Paddle(keyboard,
                new Rectangle(new Point(PADDLE_X, PADDLE_Y),
                        PADDLE_WIDTH, PADDLE_HEIGHT),
                PADDLE_COLOR);
        paddle.addToGame(this);

        Color[] colors = {
            new Color(C1R, C1G, C1B),
            new Color(C2R, C2G, C2B),
            new Color(C3R, C3G, C3B),
            new Color(C4R, C4G, C4B),
            new Color(C5R, C5G, C5B),
            new Color(C6R, C6G, C6B)
        };
        int[] blocksPerRow = {
            MAX_BLOCKS_IN_ROW, ROW2_BLOCKS, ROW3_BLOCKS,
            ROW4_BLOCKS, ROW5_BLOCKS, ROW6_BLOCKS
        };

        for (int row = 0; row < NUM_ROWS; row++) {
            int startX = (GUI_WIDTH - BORDER_SIZE)
                    - blocksPerRow[row] * BLOCK_WIDTH;
            int y = BLOCKS_START_Y + row * BLOCK_HEIGHT;
            for (int col = 0; col < blocksPerRow[row]; col++) {
                Block b = new Block(
                        new Rectangle(
                                new Point(startX + col * BLOCK_WIDTH, y),
                                BLOCK_WIDTH, BLOCK_HEIGHT),
                        colors[row]);
                b.addHitListener(blockRemover);
                b.addHitListener(scoreTracker);
                b.addToGame(this);
                this.remainingBlocks.increase(ONE);
            }
        }

        ScoreIndicator scoreIndicator =
                new ScoreIndicator(this.score, SCORE_BAR_COLOR);
        scoreIndicator.addToGame(this);
    }

    /**
     * Runs the game animation loop.
     * Exits when all blocks are cleared (win) or all balls fall off (lose).
     */
    public void run() {
        int millisecondsPerFrame =
                MILLISECONDS_IN_SECOND / FRAMES_PER_SECOND;
        while (true) {
            long startTime = System.currentTimeMillis();
            DrawSurface d = gui.getDrawSurface();
            this.sprites.drawAllOn(d);
            gui.show(d);
            this.sprites.notifyAllTimePassed();
            if (this.remainingBlocks.getValue() == 0) {
                this.score.increase(LEVEL_CLEAR_BONUS);
                System.out.println("You Win!\nYour score is: "
                        + this.score.getValue());
                gui.close();
                return;
            }
            if (this.remainingBalls.getValue() == 0) {
                System.out.println("Game Over.\nYour score is: "
                        + this.score.getValue());
                gui.close();
                return;
            }
            long usedTime = System.currentTimeMillis() - startTime;
            long milliSecondLeftToSleep =
                    millisecondsPerFrame - usedTime;
            if (milliSecondLeftToSleep > 0) {
                sleeper.sleepFor(milliSecondLeftToSleep);
            }
        }
    }
}
