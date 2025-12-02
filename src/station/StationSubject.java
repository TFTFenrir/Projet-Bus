package station;
import control.CCObserver;

/**
 * Interface for StationSubject objects
 */
public interface StationSubject {
    /**
     * Add an Observer
     * @param obs - the observer we want to add
     */
    public void attach(CCObserver obs);

    /**
     * Remove an Observer
     * @param obs - the observer we want to remove
     */
    public void detach(CCObserver obs);

    /**
     * Notify the Observer 
     */
    public void notifyCC(String message, StationSubject station);
}