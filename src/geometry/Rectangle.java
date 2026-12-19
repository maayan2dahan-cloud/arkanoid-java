package geometry;

/**
 * Represents a rectangle with a location, width, and height.
 */
public final class Rectangle {
    /** The upper-left corner of this rectangle. */
    private final Point upperLeft;
    /** The width of this rectangle. */
    private final double width;
    /** The height of this rectangle. */
    private final double height;

    /**
     * Creates a new rectangle with the given location and dimensions.
     *
     * @param aUpperLeft the upper-left point of the rectangle.
     * @param aWidth     the width of the rectangle.
     * @param aHeight    the height of the rectangle.
     */
    public Rectangle(final Point aUpperLeft, final double aWidth,
                     final double aHeight) {
        this.upperLeft = aUpperLeft;
        this.width = aWidth;
        this.height = aHeight;
    }

    /**
     * Returns a list of intersection points between the rectangle and a line.
     * The list may be empty if there are no intersections.
     *
     * @param line the line to check for intersections.
     * @return a list of intersection points.
     */
    public java.util.List<Point> intersectionPoints(final Line line) {
        double x = upperLeft.getX();
        double y = upperLeft.getY();
        Line top = new Line(x, y, x + width, y);
        Line bottom = new Line(x, y + height, x + width, y + height);
        Line left = new Line(x, y, x, y + height);
        Line right = new Line(x + width, y, x + width, y + height);
        java.util.List<Point> intersections = new java.util.ArrayList<>();
        if (top.intersectionWith(line) != null) {
            intersections.add(top.intersectionWith(line));
        }
        if (bottom.intersectionWith(line) != null) {
            intersections.add(bottom.intersectionWith(line));
        }
        if (left.intersectionWith(line) != null) {
            intersections.add(left.intersectionWith(line));
        }
        if (right.intersectionWith(line) != null) {
            intersections.add(right.intersectionWith(line));
        }
        return intersections;
    }

    /**
     * Returns the width of the rectangle.
     *
     * @return the width of the rectangle.
     */
    public double getWidth() {
        return this.width;
    }

    /**
     * Returns the height of the rectangle.
     *
     * @return the height of the rectangle.
     */
    public double getHeight() {
        return this.height;
    }

    /**
     * Returns the upper-left point of the rectangle.
     *
     * @return the upper-left point.
     */
    public Point getUpperLeft() {
        return this.upperLeft;
    }
}
