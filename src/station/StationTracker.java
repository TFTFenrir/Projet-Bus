package station;

/**
 * Class used to track how long a station stays in specific states
 * such as full, empty or with a single vehicle.
 */
public class StationTracker {

    /** Number of consecutive full states */
    private int full;

    /** Number of consecutive empty states */
    private int empty;

    /** Number of consecutive states with exactly one vehicle */
    private int alone;

    /**
     * Build a new StationTracker with all counters initialized to 0
     */
    public StationTracker() {
        this.reset();
    }

    /**
     * Reset all counters to 0
     */
    public void reset() {
        this.full = 0;
        this.empty = 0;
        this.alone = 0;
    }

    /**
     * Increment the full state counter
     */
    public void incrFull() {
        this.full++;
    }

    /**
     * Increment the empty state counter
     */
    public void incrEmpty() {
        this.empty++;
    }

    /**
     * Increment the alone state counter
     */
    public void incrAlone() {
        this.alone++;
    }

    /**
     * Get the full state counter
     * @return the number of consecutive full states
     */
    public int getFull() {
        return this.full;
    }

    /**
     * Get the empty state counter
     * @return the number of consecutive empty states
     */
    public int getEmpty() {
        return this.empty;
    }

    /**
     * Get the alone state counter
     * @return the number of consecutive states with one vehicle
     */
    public int getAlone() {
        return this.alone;
    }

    /**
     * Reset only the alone counter
     */
    public void resetAlone() {
        this.alone = 0;
    }
}
