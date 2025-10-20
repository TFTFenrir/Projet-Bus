package vehicle;
import user.User;
import vehicle.state.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

/**
 * Represents a basic vehicle with attributes such as price, 
 * broken state, theft status, durability before breaking down, 
 * and a list of accessories.
 */
public abstract class Vehicle {

    /** The price of the vehicle. */
    protected int price;

    /** The actual state of the vehicle */
    protected VehicleState state;
  
    /** Number of uses remaining before the vehicle breaks down. */
    protected int nbBeforeHs; 

    /**
     * Constructor of Vehicle.
     * Initializes the list of accessories, sets the price to 10, 
     * sets hs and steal to false, and assigns a random number 
     * between 1 and 20 to nbBeforeHs.
     *
     * @param accessories the list of accessories to associate with this vehicle
     */
    public Vehicle() {
        this.price = 10;
        this.state = AvailableVehicle;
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
     * Get the state of this vehicle
     * @return the state of this Vehicle
     */
    public VehicleState getState() {
        return this.state;
    }

    /**
     * Change the state of this vehicle with the new given state
     * @param newState - the given state
     */
    public void changeState(VehicleState newState) {
        this.state = newState;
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
     * Rent the vehicle
     * This method work and change the vehicle's state only if the actual vehicle's state is good to be rent
     * Otherwise it throw an Exception
     */
    public void rent(){
        try {
            this.state.rent(this);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    /** 
     * Deposit the vehicle
     * This method work and change the vehicle's state only if the actual vehicle's state is good to be deposit
     * Otherwise it throw an Exception
     */
    public void deposit(){
        try {
            this.state.deposit(this);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    /** 
     * Repair the vehicle
     * This method work and change the vehicle's state only if the actual vehicle's state is good to be repair
     * Otherwise it throw an Exception
     */
    public void repair(){
        try {
            this.state.repair(this);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
