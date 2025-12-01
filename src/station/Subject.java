package control.station;
import control.Observer;

/**
 * Interface for Subject objects
 */
public interface Subject {
    /**
     * Add an Observer
     * @param obs - the observer we want to add
     */
    public void attach(Observer obs);

    /**
     * Remove an Observer
     * @param obs - the observer we want to remove
     */
    public void detach(Observer obs);

    /**
     * Notify the Observer 
     */
    public void notify();
}