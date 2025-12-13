package station;

import station.listener.StationListener;

/**
 * Interface for Station Subject objects
 */
public interface StationSubject {

    /**
     * Add a Listener to the listeners list
     * @param listener - the listener we want to add
     */
    public void addListener(StationListener listener);

    /**
     * Remove a Listener from the listeners list
     * @param listener - the listener we want to remove
     */
    public void removeListener(StationListener listener);
}
