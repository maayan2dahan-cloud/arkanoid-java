/*
 * Name: Maayan Rachel Dahan
 * ID: 214141707
 */
package geometry;

/**
 * Velocity specifies the change in position on the x and the y axes.
 */
public final class Velocity {
    /** The change in x position per step. */
    private final double dx;
    /** The change in y position per step. */
    private final double dy;

    /**
     * Creates a new Velocity with the given dx and dy values.
     *
     * @param aDx the change in the x-axis.
     * @param aDy the change in the y-axis.
     */
    public Velocity(final double aDx, final double aDy) {
        this.dx = aDx;
        this.dy = aDy;
    }

    /**
     * Returns the change in the y-axis.
     *
     * @return the dy value.
     */
    public double getDy() {
        return this.dy;
    }

    /**
     * Returns the change in the x-axis.
     *
     * @return the dx value.
     */
    public double getDx() {

        return this.dx;
    }

    /**
     * Applies this velocity to a point, returning the new position.
     *
     * @param p the original point.
     * @return a new point with position (x+dx, y+dy).
     */
    public Point applyToPoint(final Point p) {
        return new Point(p.getX() + this.dx, p.getY() + this.dy);
    }

    /**
     * Creates a new Velocity from an angle and speed.
     * Angle 0 points upward; angles increase clockwise.
     *
     * @param angle the angle of direction in degrees.
     * @param speed the speed (magnitude) of the movement.
     * @return a new Velocity based on the given angle and speed.
     */
    public static Velocity fromAngleAndSpeed(final double angle,
                                             final double speed) {
        double aDx = speed * Math.sin(Math.toRadians(angle));
        double aDy = -speed * Math.cos(Math.toRadians(angle));
        return new Velocity(aDx, aDy);
    }
}
