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

    /** Get the vehicle on this spot */
    public Vehicle getVehicle() {
        return this.vehicle;
    }

    /** Check whether the spot is free */
    public boolean isFree() {
        return this.vehicle == null;
    }

    /** Place a vehicle on this spot */
    public void park(Vehicle vehicle) throws TakenSpotException {
        if (!isFree()) {
            throw new TakenSpotException("This spot is already occupied!");
        }
        this.vehicle = vehicle;
    }

    /** Remove and return the vehicle from this spot */
    public Vehicle remove() throws FreeSpotException{
        if (isFree()) {
            throw new FreeSpotException("This spot is already empty!");
        }
        Vehicle v = this.vehicle;
        this.vehicle = null;
        return v;
    }

    /** Make the given user rent the vehicle set on the spot 
     * @throws FreeSpotException 
     * @throws VehicleStateException */
    public void rent() throws FreeSpotException, VehicleStateException {
        if (isFree()) {
            throw new FreeSpotException("This spot is already empty!");
        }
        this.vehicle.rent();
        this.vehicle = null; // remove from spot
        // TODO: notify station or control center
    }



    @Override
    public String toString() {
        return isFree() ? "Spot[empty]" : "Spot[" + vehicle.toString() + "]";
    }
}
