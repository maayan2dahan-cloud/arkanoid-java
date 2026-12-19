package listeners;

/**
 * A simple integer counter that can be increased or decreased.
 */
public final class Counter {
    /** The current count value. */
    private int count;

    /**
     * Creates a new Counter with the given initial value.
     *
     * @param initial the starting value of the counter.
     */
    public Counter(final int initial) {
        this.count = initial;
    }

    /**
     * Increases the counter by the given amount.
     *
     * @param number the amount to add.
     */
    public void increase(final int number) {
        this.count += number;
    }

    /**
     * Decreases the counter by the given amount.
     *
     * @param number the amount to subtract.
     */
    public void decrease(final int number) {
        this.count -= number;
    }

    /**
     * Returns the current value of the counter.
     *
     * @return the current count.
     */
    public int getValue() {
        return this.count;
    }
}
