package station;

import exception.*;
import vehicle.Vehicle;
import user.User;
import station.event.*;
import station.listener.StationListener;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Represents a station containing multiple spots
 */
public class Station implements StationSubject{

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

    /**
     * Get the station's id
     * @return the station's id
     */
    public String getId() {
        return this.id;
    }

    /**
     * Get the station's spots list
     * @return the list
     */
    public List<Spot> getSpots() {
        return this.spots;
    }

    /**
     * Check if the station has at least one free spot
     * @return true if the station has one free spot, else false
     */
    public boolean hasFreeSpot() {
        return spots.stream().anyMatch(Spot::isFree);
    }

    /**
     * Check if the station has at least one occupied spot
     * @return true if the station has one occupied spot, else false
     */
    public boolean hasOccupiedSpot() {
        return spots.stream().anyMatch(spot -> !spot.isFree());
    }


    /**
     * Deposit a vehicle in a free spot
     * @param vehicle - the vehicle we want to deposit
     * @throws FullStationException if the station is already full
     * @throws TakenSpotException from Spot.park()
     * @throws VehicleStateException from Spot.park()
     */
    public void depositVehicle(Vehicle vehicle) throws FullStationException,TakenSpotException, VehicleStateException {
        if (!this.hasFreeSpot()) {
            throw new FullStationException("This station is already full");
        }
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
     * @param user - the user who want to rent a vehicle
     * @return the vehicle rented by the user
     * @throws EmptyStationException if the station is empty
     * @throws VehicleStateException from Spot.rent()
     * @throws FreeSpotException from Spot.rent()
     */
    public Vehicle rentVehicle(User user) throws EmptyStationException, VehicleStateException, FreeSpotException {
        if (!this.hasOccupiedSpot()) {
            throw new EmptyStationException("This station is Empty");
        }
        List<Spot> occupied = new ArrayList<>();
        for (Spot spot : spots) {
            if (!spot.isFree()) {
                occupied.add(spot);
            }
        }
        // Pick a random occupied spot
        Spot spot = occupied.get(random.nextInt(occupied.size()));
        Vehicle v = null;
        try {
            v = spot.rent();
            this.fireVehicleRented(v, user);
        } catch (FreeSpotException e) {
            System.err.println(e.getMessage());
        }
        return v;
    }

    /**
     * Get a string representation of a Station
     * @return a string representation
     */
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
        ArrayList<StationListener> sl = new ArrayList<StationListener>(this.listeners);
        if (sl.size() == 0) {return;}
        VehicleDepositedEvent event = new VehicleDepositedEvent(this,vehicle);
        for (StationListener listener : sl) {
            listener.vehicleDeposited(event);
        }
        checkState();
    }

    /**
     * Fire the VehicleRentedEvent with the given vehicle and user
     * @param vehicle - the rented vehicle
     * @param user - the renter
     */
    private void fireVehicleRented(Vehicle vehicle,User user) {
        ArrayList<StationListener> sl = new ArrayList<StationListener>(this.listeners);
        if (sl.size() == 0) {return;}
        VehicleRentedEvent event = new VehicleRentedEvent(this,vehicle,user);
        for (StationListener listener : sl) {
            listener.vehicleRented(event);
        }
        checkState();
    }

    /**
     * Fire the StationFullEvent 
     */
    private void fireStationFull() {
        ArrayList<StationListener> sl = new ArrayList<StationListener>(this.listeners);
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
        ArrayList<StationListener> sl = new ArrayList<StationListener>(this.listeners);
        if (sl.size() == 0) {return;}
        StationEmptyEvent event = new StationEmptyEvent(this);
        for (StationListener listener : sl) {
            listener.stationEmpty(event);
        }
    }

    /**
     * Fire a StationAloneEvent when the station contains exactly one vehicle
     */
    private void fireStationAlone() {
        ArrayList<StationListener> sl = new ArrayList<>(this.listeners);
        if (sl.size() == 0) {
            return;
        }
        StationAloneEvent event = new StationAloneEvent(this);
        for (StationListener listener : sl) {
            listener.stationAlone(event);
        }
    }
    /**
     * Check the current state of the station and fire the corresponding events
     * depending on the number of occupied spots.
     */
    public void checkState() {
        long occupied = spots.stream().filter(s -> !s.isFree()).count();
        if (occupied == 0) {
            this.fireStationEmpty();
        }
        if (occupied == spots.size()) {
            this.fireStationFull();
        }
        if (occupied == 1) {
            this.fireStationAlone();
        }
    }

}
