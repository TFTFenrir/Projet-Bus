package vehicule;
import java.util.Random;

/**
 * Represents a basic vehicle with attributes such as price, 
 * broken state, theft status, and durability before breaking down.
 */
public class Vehicule {
    
    /** The price of the vehicle. */
    protected int price;

    /** True if the vehicle is broken (out of service). */
    protected boolean hs;

    /** True if the vehicle has been stolen. */
    protected boolean steal;

    /** Number of uses remaining before the vehicle breaks down. */
    protected int nbBeforeHs; 

    /**
     * Constructor of Vehicule.
     * Initializes the price to 10, hs and steal to false,
     * and sets a random number between 1 and 20 for nbBeforeHs.
     */
    public Vehicule(/* accessories */) {
        // this.accessories = accessories;
        this.price = 10;
        this.hs = false;
        this.steal = false;
        this.nbBeforeHs = (int) (Math.random() * 20) + 1;
    }

    /**
     * Returns the price of the vehicle.
     * @return the price
     */
    public int getPrice() {
        return this.price;
    }

    /**
     * Sets a new price for the vehicle.
     * @param newPrice the new price to set
     */
    public void setPrice(int newPrice) {
        this.price = newPrice;
    }

    /**
     * Returns true if the vehicle is broken.
     * @return the broken state
     */
    public boolean getHs() {
        return this.hs;
    }

    /**
     * Sets the broken state of the vehicle.
     * @param isHs true if the vehicle is broken
     */
    public void setHs(boolean isHs) {
        this.hs = isHs;
    }

    /**
     * Returns true if the vehicle has been stolen.
     * @return the theft state
     */
    public boolean getSteal() {
        return this.steal;
    }

    /**
     * Sets the theft state of the vehicle.
     * @param stolean true if the vehicle is stolen
     */
    public void setSteal(boolean stolean) {
        this.steal = stolean;
    }
    
    /**
     * Returns the number of uses before the vehicle breaks down.
     * @return the number of uses remaining
     */
    public int getNbBeforeHs() {
        return this.nbBeforeHs;
    }

    /**
     * Sets the number of uses before the vehicle breaks down.
     * @param newNbBeforeHs the new number of uses
     */
    public void setNbBeforeHs(int newNbBeforeHs) {
        this.nbBeforeHs = newNbBeforeHs;
    }


    /* public User


    */

}
