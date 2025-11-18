package control.redistribution;
import java.util.List;
import station.Station;

/**
 * Interface for Redistribution Strategy
 */
public interface RedistributionStrategy {
    
    /**
     * execute the redistribution strategy
     * @param stations - the list of stations
     */
    public void redistribution(List<Station> stations);
}