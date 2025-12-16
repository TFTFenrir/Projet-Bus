package station;

import vehicle.*;
import user.*;
import exception.*;
/**
 * Represents a single spot in a station — may hold one Vehicle or be empty.
 */
public class Spot {

    /** The vehicle currently parked on this spot (null if empty) */
    private Vehicle vehicle;

    /** Build an empty Spot */
    public Spot() {
        this.vehicle = null;
    }

    /**
     * Get the vehicle on this spot
     * @return the vehicle on this spot
     */
    public Vehicle getVehicle() {
        return this.vehicle;
    }

    /**
     * Check whether the spot is free
     * @return true if the spot is free, else false
     */
    public boolean isFree() {
        return this.vehicle == null;
    }

    /**
     * Place a vehicle on this spot
     * @param vehicle - the given vehicle
     * @throws TakenSpotException if the spot is already occupied
     * @throws VehicleStateException if the vehicle cannot be deposited
     */
    public void park(Vehicle vehicle) throws TakenSpotException, VehicleStateException {
        if (!isFree()) {
            throw new TakenSpotException("This spot is already occupied!");
        }
        this.vehicle = vehicle;
        vehicle.deposit();
    }

    /**
     * Add the given vehicle on the spot
     * @param vehicle - the given vehicle
     * @throws TakenSpotException if the spot is already occupied
     */
    public void add(Vehicle vehicle) throws TakenSpotException {
        if (!isFree()) {
            throw new TakenSpotException("This spot is already occupied!");
        }
        this.vehicle = vehicle;
    }

    /**
     * Remove and return the vehicle from this spot
     * @return the vehicle from this spot
     * @throws FreeSpotException if the spot is not occupied
     */
    public Vehicle remove() throws FreeSpotException{
        if (isFree()) {
            throw new FreeSpotException("This spot is already empty!");
        }
        Vehicle v = this.vehicle;
        this.vehicle = null;
        return v;
    }

    /**
     * Make the given user rent the vehicle set on the spot
     * @throws FreeSpotException if the spot is not occupied
     * @throws VehicleStateException if the vehicle on the spot cannot be rented
     * @return the rented vehicle
     */
    public Vehicle rent() throws FreeSpotException, VehicleStateException {
        if (isFree()) {
            throw new FreeSpotException("This spot is already empty!");
        }
        Vehicle v = this.vehicle;
        v.rent();
        this.vehicle = null;
        return v;
    }

    /**
     * Give a string representation of a Spot
     * @return a string representation
     */
    @Override
    public String toString() {
        return isFree() ? "Spot[empty]" : "Spot[" + vehicle.toString() + "]";
    }
}
