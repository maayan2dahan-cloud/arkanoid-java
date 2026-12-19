/*
 * Name: Maayan Rachel Dahan
 * ID: 214141707
 */
package geometry;
import java.util.List;

/**
 * Represents a line segment in a 2D space.
 */
public final class Line {
    /** The starting point of this line segment. */
    private final Point start;
    /** The ending point of this line segment. */
    private final Point end;
    /** Tolerance for floating-point comparisons. */
    private static final double EPSILON = 0.000001;
    /** Divisor used when computing the midpoint. */
    private static final double MIDPOINT_DIVISOR = 2.0;

    /**
     * Constructs a new line segment using two existing points.
     *
     * @param aStart the starting point of the line segment.
     * @param anEnd  the ending point of the line segment.
     */
    public Line(final Point aStart, final Point anEnd) {
        this.start = aStart;
        this.end = anEnd;
    }

    /**
     * Constructs a new line segment from four coordinate values.
     *
     * @param x1 the x coordinate of the starting point.
     * @param y1 the y coordinate of the starting point.
     * @param x2 the x coordinate of the ending point.
     * @param y2 the y coordinate of the ending point.
     */
    public Line(final double x1, final double y1,
                final double x2, final double y2) {
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    /**
     * Calculates the length of the line segment.
     *
     * @return the length of the line.
     */
    public double length() {
        return start.distance(end);
    }

    /**
     * Returns the middle point of the line segment.
     *
     * @return the midpoint of the line as a Point object.
     */
    public Point middle() {
        double midX = (start.getX() + end.getX()) / MIDPOINT_DIVISOR;
        double midY = (start.getY() + end.getY()) / MIDPOINT_DIVISOR;
        return new Point(midX, midY);
    }

    /**
     * Returns the starting point of the line segment.
     *
     * @return the start point of the line.
     */
    public Point start() {
        return this.start;
    }

    /**
     * Returns the ending point of the line segment.
     *
     * @return the end point of the line.
     */
    public Point end() {
        return this.end;
    }

    /**
     * Checks if this line segment intersects with another line segment.
     *
     * @param other the other line segment to check for intersection.
     * @return true if the segments intersect, false otherwise.
     */
    public boolean isIntersecting(final Line other) {
        if (this.intersectionWith(other) != null) {
            return true;
        }
        return doLinesOverlap(other);
    }

    /**
     * Checks if this line intersects both given lines.
     *
     * @param other1 the first line to check.
     * @param other2 the second line to check.
     * @return true if this line intersects both lines, false otherwise.
     */
    public boolean isIntersecting(final Line other1, final Line other2) {
        return this.isIntersecting(other1) && this.isIntersecting(other2);
    }

    /**
     * Finds the point where this line and another line meet.
     *
     * @param other the second line to check for a meeting point.
     * @return the meeting point, or null if the lines do not meet.
     */
    public Point intersectionWith(final Line other) {
        double x1 = this.start.getX();
        double y1 = this.start.getY();
        double x2 = this.end.getX();
        double y2 = this.end.getY();
        double x3 = other.start.getX();
        double y3 = other.start.getY();
        double x4 = other.end.getX();
        double y4 = other.end.getY();
        double det = (x1 - x2) * (y3 - y4) - (y1 - y2) * (x3 - x4);
        if (Math.abs(det) < EPSILON) {
            return null;
        }
        double meetX = ((x1 * y2 - y1 * x2) * (x3 - x4)
                - (x1 - x2) * (x3 * y4 - y3 * x4)) / det;
        double meetY = ((x1 * y2 - y1 * x2) * (y3 - y4)
                - (y1 - y2) * (x3 * y4 - y3 * x4)) / det;
        Point p = new Point(meetX, meetY);
        if (this.isPointOnSegment(p) && other.isPointOnSegment(p)) {
            return p;
        }
        return null;
    }

    /**
     * Checks if this line equals another line.
     *
     * @param other the other line to compare with.
     * @return true if the lines are equal, false otherwise.
     */
    public boolean equals(final Line other) {
        if (other == null) {
            return false;
        }
        return (this.start.equals(other.start)
                && this.end.equals(other.end))
                || (this.start.equals(other.end)
                && this.end.equals(other.start));
    }

    /**
     * Checks if a point lies within the boundaries of this line segment.
     *
     * @param p the point to check.
     * @return true if the point is on the segment, false otherwise.
     */
    private boolean isPointOnSegment(final Point p) {
        return p.getX() >= Math.min(start.getX(), end.getX()) - EPSILON
                && p.getX()
                <= Math.max(start.getX(), end.getX()) + EPSILON
                && p.getY()
                >= Math.min(start.getY(), end.getY()) - EPSILON
                && p.getY()
                <= Math.max(start.getY(), end.getY()) + EPSILON;
    }

    /**
     * Checks if two lines overlap each other.
     *
     * @param other the second line to check for overlap.
     * @return true if the lines overlap, false otherwise.
     */
    private boolean doLinesOverlap(final Line other) {
        if (!areOnSameLine(other)) {
            return false;
        }
        return this.isPointOnSegment(other.start)
                || this.isPointOnSegment(other.end)
                || other.isPointOnSegment(this.start)
                || other.isPointOnSegment(this.end);
    }

    /**
     * Checks if this line and another lie on the same infinite path.
     *
     * @param other the second line to check.
     * @return true if both lines lie on the same infinite line.
     */
    private boolean areOnSameLine(final Line other) {
        double area1 = computeArea(this.start, this.end, other.start);
        double area2 = computeArea(this.start, this.end, other.end);
        return Math.abs(area1) < EPSILON && Math.abs(area2) < EPSILON;
    }

    /**
     * Calculates a value based on three points to check their orientation.
     *
     * @param a the first point.
     * @param b the second point.
     * @param c the third point.
     * @return a numerical value representing the area/orientation.
     */
    private double computeArea(final Point a, final Point b,
                               final Point c) {
        return (b.getY() - a.getY()) * (c.getX() - b.getX())
                - (b.getX() - a.getX()) * (c.getY() - b.getY());
    }

    /**
     * Returns the closest intersection point to the start of this line
     * with the given rectangle. Returns null if there is no intersection.
     *
     * @param rect the rectangle to check for intersections.
     * @return the closest intersection point, or null if none exists.
     */
    public Point closestIntersectionToStartOfLine(final Rectangle rect) {
        List<Point> points = rect.intersectionPoints(this);
        if (points.isEmpty()) {
            return null;
        }
        Point nearPoint = points.get(0);
        for (Point p : points) {
            if (p.distance(this.start) < nearPoint.distance(this.start)) {
                nearPoint = p;
            }
        }
        return nearPoint;
    }
}
