package control;

import vehicle.Vehicle;
import java.util.Random;
import java.util.List;
import station.Station;
import control.redistribution.RedistributionStrategy;

/**
 * Singleton class for ControlCenter object
 */
public class ControlCenter {
    /** The single instance of ControlCenter */
    private static ControlCenter instance; 
    /** The station List */
    private List<Station> stations;
    /** The redistribution strategy */
    private RedistributionStrategy redistributionStrategy;

    /**
     * Build a ControlCenter object with the given number of stations
     * @param nbStations - the number of stations
     */
    private ControlCenter(int nbStations) {
        this.stations = createStation(nbStations);
    }

    /**
     * Create an instance of ControlCenter if it does not exist, otherwise return the existing one
     * @param nbStations - the number of stations
     * @return the single instance of ControlCenter
     */ 
    public static ControlCenter getInstance(int nbStations) {
        if (instance == null) {
            instance = new ControlCenter(nbStations); 
        }
        return instance;
    }

    /**
     * Get the list of stations
     * @return the list of stations
     */
    public List<Station> getStations() {
        return this.stations;
    }

    /**
     * Set the redistribution strategy
     * @param strategy - the redistribution strategy
     */
    public void setRedistributionStrategy(RedistributionStrategy strategy) {
        this.redistributionStrategy = strategy;
    }

    /**
     * Get the redistribution strategy
     * @return the redistribution strategy  
     */
    public RedistributionStrategy getRedistributionStrategy() {
        return this.redistributionStrategy;
    }

    /**
     * Create a list of stations
     * @param nbStations - the number of stations
     * @return the list of stations
     */
    private List<Station> createStation(int nbStations) {
        // TODO
        return null;
    }


    public void redistribution() {
        // TODO
    }

    public void SendOperator(){
        // TODO
    }

    public void FreeToRented(Vehicle vehicle){
        // TODO
    }
}