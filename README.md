# Arkanoid Game (Java)

A 2D brick-breaker game written in Java from scratch, built with object-oriented design principles.

## Features
- Ball physics with velocity and collision detection against blocks, walls and the paddle
- Blocks are removed when hit, and the score updates in real time
- Balls that fall off the bottom of the screen are removed from the game
- The game ends when all blocks are cleared or all balls are lost

## Design Highlights
- **Observer pattern** – blocks notify registered listeners on every hit (`HitListener` / `HitNotifier`), keeping game logic (block removal, ball removal, score tracking) decoupled from the sprites themselves
- **Separation into packages** – `geometry` (points, lines, rectangles, velocity), `collision` (collision detection and environment), `sprites` (game objects), `listeners` (event handling), and `game` (game loop and setup)
- **Collision detection** – line–rectangle intersection to find the closest collision point and compute the ball's new velocity

## Project Structure
