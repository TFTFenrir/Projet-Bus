package station;
import vehicle.*;

/**
 * Class for Spot objects
 */
public class Spot {
    
    /** The Vehicle set on the Spot */
    private Vehicle vehicle;

    /**
     * Build a Spot object
     */
    public Spot() {
        this.vehicle = null;
    }

    /**
     * Get the vehicule setted on the Spot
     * @return the Vehicle setted on the Spot
     */
    public Vehicle getVehicle() {
        return this.vehicle;
    }

    /**
     * Get if the Spot is free or not
     * A spot is free when there's no Vehicle set on it
     * @return true if the Spot is free, else false
     */
    public boolean isFree() {
        return this.getVehicle() == null;
    }

    /**
     * Make the given User rent the Vehicle setted on the Spot
     * @param user - the user who want to rent the Vehicle
     */
    public void rent(User user){
        this.vehicle.rented(user);
        
    }
}