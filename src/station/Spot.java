package station;
import vehicule.*;

/**
 * Class for Spot objects
 */
public class Spot {
    
    /** The Vehicule set on the Spot */
    private Vehicule vehicule;

    /**
     * Build a Spot object
     */
    public Spot() {
        this.vehicule = null;
    }

    /**
     * Get the vehicule setted on the Spot
     * @return the Vehicule setted on the Spot
     */
    public Vehicule getVehicule() {
        return this.vehicule;
    }

    /**
     * Get if the Spot is free or not
     * A spot is free when there's no Vehicule set on it
     * @return true if the Spot is free, else false
     */
    public boolean isFree() {
        return this.getVehicule() == null;
    }

    /**
     * Make the given User rent the Vehicule setted on the Spot
     * @param user - the user who want to rent the Vehicule
     */
    
}