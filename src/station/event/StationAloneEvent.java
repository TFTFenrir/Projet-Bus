package station.event;

import java.util.EventObject;

import station.Station;

/**
 * Event fired when a station contains exactly one vehicle
 */
public class StationAloneEvent extends EventObject {

    /**
     * Build a new StationAloneEvent for the given station
     * @param station the station containing a single vehicle
     */
    public StationAloneEvent(Station station) {
        super(station);
    }
}
