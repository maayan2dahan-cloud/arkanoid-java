package geometry;

/**
 * Represents a point in a 2D space.
 */
public final class Point {
    /** The x coordinate of this point. */
    private final double x;
    /** The y coordinate of this point. */
    private final double y;
    /** Tolerance for floating-point equality comparisons. */
    private static final double EPSILON = 0.000001;

    /**
     * Creates a new point with the given coordinates.
     *
     * @param aX the x coordinate.
     * @param aY the y coordinate.
     */
    public Point(final double aX, final double aY) {
        this.x = aX;
        this.y = aY;
    }

    /**
     * Returns the distance between this point and another point.
     *
     * @param other the other point.
     * @return the distance between the two points.
     */
    public double distance(final Point other) {
        double dx = this.x - other.getX();
        double dy = this.y - other.getY();
        return Math.sqrt((dx * dx) + (dy * dy));
    }

    /**
     * Returns true if this point equals another point.
     *
     * @param other the other point.
     * @return true if the points are equal, false otherwise.
     */
    public boolean equals(final Point other) {
        if (other == null) {
            return false;
        }
        return (Math.abs(this.x - other.getX()) < EPSILON)
                && (Math.abs(this.y - other.getY()) < EPSILON);
    }

    /**
     * Returns the x coordinate of this point.
     *
     * @return the x coordinate.
     */
    public double getX() {
        return this.x;
    }

    /**
     * Returns the y coordinate of this point.
     *
     * @return the y coordinate.
     */
    public double getY() {
        return this.y;
    }
}
