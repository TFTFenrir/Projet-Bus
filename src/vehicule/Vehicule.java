package vehicule;

import vehicule.accessory.Accessory;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

/**
 * Represents a basic vehicle with attributes such as price, 
 * broken state, theft status, durability before breaking down, 
 * and a list of accessories.
 */
public class Vehicule {

    /** List of accessories associated with the vehicle. */
    protected List<Accessory> accessories;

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
     * Initializes the list of accessories, sets the price to 10, 
     * sets hs and steal to false, and assigns a random number 
     * between 1 and 20 to nbBeforeHs.
     *
     * @param accessories the list of accessories to associate with this vehicle
     */
    public Vehicule(List<Accessory> accessories) {
        this.accessories = accessories;
        this.price = 10;
        this.hs = false;
        this.steal = false;
        this.nbBeforeHs = (int) (Math.random() * 20) + 1;
    }

    /**
     * Returns the list of accessories.
     * @return the list of accessories
     */
    public List<Accessory> getAccessories() {
        return this.accessories;
    }

    /**
     * Sets a new list of accessories for the vehicle.
     * @param newAccessories the new list of accessories to set
     */
    public void setAccessory(List<Accessory> newAccessories) {
        this.accessories = newAccessories;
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
     * @return true if the vehicle is out of service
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
     * @return true if the vehicle is stolen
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

    /**
     * Adds a new accessory to the vehicle.
     * @param accessory the accessory to add
     */
    public void addAccessory(Accessory accessory) {
        this.accessories.add(accessory);
    }
}
