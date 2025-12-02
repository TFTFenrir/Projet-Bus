package control;

import vehicle.Vehicle;

import java.util.ArrayList;
import java.util.List;
import station.Station;
import station.listener.StationListener;
import station.event.*;
import control.redistribution.RedistributionStrategy;

/**
 * Singleton class for ControlCenter object
 */
public class ControlCenter implements StationListener{
    /** The single instance of ControlCenter */
    private static ControlCenter instance; 
    /** The station List */
    private List<Station> stations;
    /** The redistribution strategy */
    private RedistributionStrategy redistributionStrategy;
    /** Capacity of each Station */
    public static int STATION_CAPACITY = 5; 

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
     * Reset the ControlCenter instance, only used for tests !!
     */
    public static void reset() {
        instance = null;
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
        List<Station> list = new ArrayList<>();
        for (int i = 0; i < nbStations; i++) {
            Station s = new Station("" + i + "", this.STATION_CAPACITY);
            s.addListener(this);
            list.add(s);
        }
        return list;
    }

    /**
     * Operate the redistribution by the strategy
     */
    public void redistribution() {
        this.redistributionStrategy.redistribution(stations);
    }

    /**
     * Act when a vehicle is deposited in a station
     * @param event - the VehicleDepositedEvent
     */
    public void vehicleDeposited(VehicleDepositedEvent event) {
        
    }

    /**
     * Act when a vehicle is rented in a station
     * @param event - the VehicleRentedEvent
     */
    public void vehicleRented(VehicleRentedEvent event) {

    }

    /**
     * Act when a station is Full
     * @param event - the StationFullEvent
     */
    public void stationFull(StationFullEvent event) {

    }

    /**
     * Act when a station is empty
     * @param event - the StationEmptyEvent
     */
    public void stationEmpty(StationEmptyEvent event) {

    }



    

}