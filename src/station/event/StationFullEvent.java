package station.event;
import java.util.EventObject;
import station.Station;

/**
 * Class for StationFullEvent object
 */
public class StationFullEvent extends EventObject {
    /**
     * Build a StationFullEvent object with the given Station source
     * @param source - the station source
     */
    public StationFullEvent(Station source) {
        super(source);
    }
}