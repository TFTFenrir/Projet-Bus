package station;

/**
 * Class for the Station Tracking
 */
public class StationTracker {
    /** Count for the Full State */
    int full;
    /** Count for the Empty State */
    int empty;

    /**
     * Build a new Station Tracker with an initialization to 0
     */
    public StationTracker() {
        this.reset();
    }

    /**
     * Reset each count to 0
     */
    public void reset() {
        this.full = 0;
        this.empty = 0;
    }

    /**
     * Increment the full count
     */
    public void incrFull() {
        this.full++;
    }

    /**
     * Increment the empty count
     */
    public void incrEmpty() {
        this.empty++;
    }

    /**
     * Get the full count
     * @return the full count
     */
    public int getFull() {
        return this.full;
    }

    /**
     * Get the empty count
     * @return the empty count
     */
    public int getEmpty() {
        return this.empty;
    }
}
