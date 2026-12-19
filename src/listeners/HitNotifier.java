package listeners;

/**
 * Objects that can notify listeners about hits implement this interface.
 */
public interface HitNotifier {
    /**
     * Adds a HitListener to be notified of hits.
     *
     * @param hl the listener to add.
     */
    void addHitListener(HitListener hl);

    /**
     * Removes a HitListener so it is no longer notified.
     *
     * @param hl the listener to remove.
     */
    void removeHitListener(HitListener hl);
}
