package station;

import vehicle.Vehicle;
import user.User;
import exception.TakenSpotException;
import exception.VehicleStateException;
import station.event.*;
import station.listener.StationListener;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Represents a station containing multiple spots
 */
public class Station {

    /** Station unique id */
    private final String id;
    /** Spots list */
    private final List<Spot> spots;
    /** Listeners list */
    private List<StationListener> listeners;

    /** Random Attribute */
    private final Random random = new Random();

    /**
     * Create a station with given id and capacity
     * @param id unique identifier
     * @param capacity number of spots (10 to 20)
     */
    public Station(String id, int capacity) {
        this.id = id;
        this.listeners = new ArrayList<>();
        this.spots = new ArrayList<>(capacity);
        for (int i = 0; i < capacity; i++) {
            this.spots.add(new Spot());
        }
    }

    public String getId() {
        return this.id;
    }

    public List<Spot> getSpots() {
        return this.spots;
    }

    /**
     * Check if the station has at least one free spot
     */
    public boolean hasFreeSpot() {
        return spots.stream().anyMatch(Spot::isFree);
    }

    /**
     * Check if the station has at least one occupied spot
     */
    public boolean hasOccupiedSpot() {
        return spots.stream().anyMatch(spot -> !spot.isFree());
    }

    /**
     * Deposit a vehicle in a free spot
     */
    public void depositVehicle(Vehicle vehicle) throws  TakenSpotException {
        for (Spot spot : spots) {
            if (spot.isFree()) {
                spot.park(vehicle);
                this.fireVehicleDeposited(vehicle);
                return;
            }
        }
        System.out.println("Station " + id + " is full! Cannot deposit vehicle.");
    }

    /**
     * Rent a vehicle from a random occupied spot for the given user
     */
    public void rentVehicle(User user) throws  VehicleStateException {
        List<Spot> occupied = new ArrayList<>();
        for (Spot spot : spots) {
            if (!spot.isFree()) {
                occupied.add(spot);
            }
        }

        if (occupied.isEmpty()) {
            System.out.println("Station " + id + " is empty! No vehicle to rent.");
            return;
        }

        // Pick a random occupied spot
        Spot spot = occupied.get(random.nextInt(occupied.size()));
        //  spot.rent();
        //notifyCC(user.getName() + " has rented a vehicle !");
    }

    @Override
    public String toString() {
        long free = spots.stream().filter(Spot::isFree).count();
        long occupied = spots.size() - free;
        return "Station[" + id + "] Free: " + free + ", Occupied: " + occupied;
    }

    /**
     * Get the listeners list
     * @return the listeners list
     */
    public List<StationListener> getListeners() {
        return this.listeners;
    }

    /**
     * Add a Listener to the listeners list
     * @param listener - the listener we want to add
     */
    public synchronized void addListener(StationListener listener) {
        this.listeners.add(listener);
    }

    /**
     * Remove a Listener from the listeners list
     * @param listener - the listener we want to remove
     */
    public synchronized void removeListener(StationListener listener) {
        this.listeners.remove(listener);
    }

    /**
     * Fire the VehicleDepositedEvent with the given vehicle
     * @param vehicle - the deposited vehicle
     */
    private void fireVehicleDeposited(Vehicle vehicle) {
        ArrayList<StationListener> sl = (ArrayList<StationListener>) this.listeners.clone();
        if (sl.size() == 0) {return;}
        VehicleDepositedEvent event = new VehicleDepositedEvent(this,vehicle);
        for (StationListener listener : sl) {
            listener.vehicleDeposited(event);
        }
    }

    /**
     * Fire the VehicleRentedEvent with the given vehicle and user
     * @param vehicle - the rented vehicle
     * @param user - the renter
     */
    private void fireVehicleRented(Vehicle vehicle,User user) {
        ArrayList<StationListener> sl = (ArrayList<StationListener>) this.listeners.clone();
        if (sl.size() == 0) {return;}
        VehicleRentedEvent event = new VehicleRentedEvent(this,vehicle,user);
        for (StationListener listener : sl) {
            listener.vehicleRented(event);
        }
    }

    /**
     * Fire the StationFullEvent 
     */
    private void fireStationFull() {
        ArrayList<StationListener> sl = (ArrayList<StationListener>) this.listeners.clone();
        if (sl.size() == 0) {return;}
        StationFullEvent event = new StationFullEvent(this);
        for (StationListener listener : sl) {
            listener.stationFull(event);
        }
    }

    /**
     * Fire the StationEmptyEvent 
     */
    private void fireStationEmpty() {
        ArrayList<StationListener> sl = (ArrayList<StationListener>) this.listeners.clone();
        if (sl.size() == 0) {return;}
        StationEmptyEvent event = new StationEmptyEvent(this);
        for (StationListener listener : sl) {
            listener.stationEmpty(event);
        }
    }











}
