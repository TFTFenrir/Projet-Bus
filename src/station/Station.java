package station;

import vehicle.Vehicle;
import user.User;
import control.CCObserver;
import exception.TakenSpotException;
import exception.VehicleStateException;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Represents a station containing multiple spots
 */
public class Station implements StationSubject {

    private final String id;
    private final List<Spot> spots;
    private CCObserver observer;   
    private final Random random = new Random();

    /**
     * Create a station with given id and capacity
     * @param id unique identifier
     * @param capacity number of spots (10 to 20)
     */
    public Station(String id, int capacity) {
        this.id = id;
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
                // notifyControlCenter();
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
        notifyCC(user.getName() + " has rented a vehicle !");
    }
/**
*    /**
*    * Notify the control center about a change
*     
*    private void notifyControlCenter() {
*        if (controlCenter != null) {
*            controlCenter.stationStateChanged(this);
*        }
*    }
*/
    @Override
    public String toString() {
        long free = spots.stream().filter(Spot::isFree).count();
        long occupied = spots.size() - free;
        return "Station[" + id + "] Free: " + free + ", Occupied: " + occupied;
    }

    /**
     * Add an Observer
     * @param obs - the observer we want to add
     */
    @Override
    public void attach(CCObserver obs){
        this.observer = obs;
    }

    /**
     * Remove an Observer
     * @param obs - the observer we want to remove
     */
    @Override
    public void detach(CCObserver obs) {
        this.observer = null;
    }

    /**
     * Notify the Observer 
     */
    @Override
    public void notifyCC(String message,Station station) {
        String fullMessage = "Station["+id+"] :" + message;
        this.observer.update(message);
    }
}
