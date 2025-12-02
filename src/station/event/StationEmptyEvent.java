package station.event;
import java.util.EventObject;
import station.Station;

/**
 * Class for StationEmptyEvent object
 */
public class StationEmptyEvent extends EventObject {
    /**
     * Build a StationEmptyEvent object with the given Station source
     * @param source - the station source
     */
    public StationEmptyEvent(Station source) {
        super(source);
    }
}