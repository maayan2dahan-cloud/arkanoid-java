/*
 * Name: Maayan Rachel Dahan
 * ID: 214141707
 */

import game.Game;

/**
 * Entry point for Assignment 5 — Arkanoid with block removal and scoring.
 */
public final class Ass5Game {
    /**
     * Private constructor to prevent instantiation of utility class.
     */
    private Ass5Game() {
    }

    /**
     * Main method — creates and starts the game.
     *
     * @param args command-line arguments (unused).
     */
    public static void main(final String[] args) {
        Game game = new Game();
        game.initialize();
        game.run();
    }
}
