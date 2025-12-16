package control;

import factory.FactoryLoader;
import vehicle.Vehicle;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Random;

import station.Spot;
import station.Station;
import station.listener.StationListener;
import station.event.*;
import station.StationTracker;
import control.operator.Voleur;
import control.redistribution.RedistributionStrategy;
import user.User;


/**
 * Singleton class for ControlCenter object
 */
public class ControlCenter implements StationListener{
    /** The single instance of ControlCenter */
    private static ControlCenter instance; 
    /** The station List */
    private List<Station> stations;
    /** Map that associate Stations with a Tracker */
    private HashMap<Station,StationTracker> trackers;
    /** The redistribution strategy */
    private RedistributionStrategy redistributionStrategy;
    /** Min Capacity of each Station */
    public static int STATION_CAPACITY_MIN = 10;
    /** Count before Redistribution */
    public static int REDIS_COUNT = 2;
    /** Number of Vehicle to create, start at 0 and calculated after the creation of all stations */
    public static int NB_VEHICLE;
    /** Represent the first time the ControlCenter Use the distribution */
    public static boolean FIRST_TIME;

    /**
     * Build a ControlCenter object with the given number of stations
     * @param nbStations - the number of stations
     */
    private ControlCenter(int nbStations) {
        ControlCenter.NB_VEHICLE = 0;
        ControlCenter.FIRST_TIME = true;
        FactoryLoader.loadFactories();
        this.createStation(nbStations);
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
     */
    private void createStation(int nbStations) {
        Random random = new Random();
        this.stations = new ArrayList<>();
        this.trackers = new HashMap<>();
        for (int i = 0; i < nbStations; i++) {
            int capacity = random.nextInt(ControlCenter.STATION_CAPACITY_MIN+1) + ControlCenter.STATION_CAPACITY_MIN;
            Station s = new Station("" + i, capacity);
            ControlCenter.NB_VEHICLE += capacity;
            s.addListener(this);
            this.stations.add(s);
            this.trackers.put(s,new StationTracker());
        }
        ControlCenter.NB_VEHICLE = ControlCenter.NB_VEHICLE/2;
    }

    /**
     * Operate the redistribution by the strategy
     */
    public void redistribution() {
        this.redistributionStrategy.redistribution(stations);
        for (StationTracker tracker : this.trackers.values()) {
            tracker.reset();
        }
    }

    /**
     * Act when a vehicle is deposited in a station
     * @param event - the VehicleDepositedEvent
     */
    public void vehicleDeposited(VehicleDepositedEvent event) {
        Station source = (Station) event.getSource();
        this.trackers.get(source).reset();
        Vehicle vehicle = event.getDepositedVehicle();
        System.out.println("A Vehicle have been deposited : " + vehicle + " in Station[" + source.getId() + "]");
    }

    /**
     * Act when a vehicle is rented in a station
     * @param event - the VehicleRentedEvent
     */
    public void vehicleRented(VehicleRentedEvent event) {
        Station source = (Station) event.getSource();
        this.trackers.get(source).reset();
        Vehicle vehicle = event.getRentedVehicle();
        User user = event.getUserRent();
        System.out.println("The user " + user.getName() + " rented the vehicle : " + vehicle + " in Station[" + source.getId() + "]");
    }

    /**
     * Act when a station is Full
     * @param event - the StationFullEvent
     */
    public void stationFull(StationFullEvent event) {
        Station station = (Station) event.getSource();
        if (this.trackers.get(station).getFull() == ControlCenter.REDIS_COUNT) {
            System.out.println("Station[" + station.getId() + "] is full since a long period. Starting Redistribution...");
            this.redistribution();
            System.out.println("Redistribution is over !");
        } else {
            this.trackers.get(station).incrFull();
        }
    }

    /**
     * Act when a station is empty
     * @param event - the StationEmptyEvent
     */
    public void stationEmpty(StationEmptyEvent event) {
        Station station = (Station) event.getSource();
        if (this.trackers.get(station).getEmpty() == ControlCenter.REDIS_COUNT) {
            System.out.println("Station[" + station.getId() + "] is empty since a long period. Starting Redistribution...");
            this.redistribution();
            System.out.println("Redistribution is over !");
        } else {
            this.trackers.get(station).incrEmpty();
        }
    }

    /**
     * Act when a station contains a single vehicle for a long period of time.
     * After a given number of time units, a thief is sent to steal the vehicle.
     * @param event the StationAloneEvent
     */
    public void stationAlone(StationAloneEvent event) {
        Station station = (Station) event.getSource();
        StationTracker tracker = this.trackers.get(station);
        if (tracker.getAlone() == ControlCenter.REDIS_COUNT) {
            Voleur voleur = new Voleur();
            for (Spot spot : station.getSpots()) {
                if (!spot.isFree()) {
                    spot.getVehicle().accept(voleur);
                    try{ spot.remove();} catch (Exception e) {};
                    break;
                }
            }
            tracker.resetAlone();
        } else {
            tracker.incrAlone();
        }

    }
}
   