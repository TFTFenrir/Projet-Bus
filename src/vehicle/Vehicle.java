package vehicle;

import vehicle.state.*;
import exception.VehicleStateException;
import control.operator.Operator;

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
     */
    public Vehicle() {
        this.price = 0;
        this.state = new AvailableVehicle();
        this.nbBeforeHs = 0;
        this.generateNbBeforeHs();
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
     * Generate a new nbBeforeHs for the vehicle
     */
    public void generateNbBeforeHs() {
        int newNbBeforeHs = (int) (Math.random() * 20) + 1;
        setNbBeforeHs(newNbBeforeHs);
    }


    /** 
     * Rent the vehicle
     * This method work and change the vehicle's state only if the actual vehicle's state is good to be rent
     * Otherwise it throw an Exception
     * @throws VehicleStateException if the state of the vehicle make it unable to be rented
     */
    public void rent() throws VehicleStateException{
        this.state.rent(this);
    }

    /** 
     * Get if the vehicle is rented or not
     * @return true if the vehicle is rented, else false
     */
    public boolean isRented() {
        return this.getState() instanceof LocatedVehicle;
    }

    /** 
     * Deposit the vehicle
     * This method work and change the vehicle's state only if the actual vehicle's state is good to be deposit
     * Otherwise it throw an Exception
     * @throws VehicleStateException if the state of the vehicle make it unable to be deposited
     */
    public void deposit() throws VehicleStateException{
        this.state.deposit(this);
    }

    /** 
     * Repair the vehicle
     * This method work and change the vehicle's state only if the actual vehicle's state is good to be repair
     * Otherwise it throw an Exception
     * @throws VehicleStateException if the state of the vehicle make it unable to be repaired
     */
    public void repair() throws VehicleStateException{
        this.state.repair(this);
    }

    /**
     * Steal the vehicle 
     * This method work and change the vehicle's state only if the actual vehicle's state is good to be steal
     * Otherwise it throw an Exception
     * @throws VehicleStateException if the state of the vehicle make it unable to be stolen
     */
    public void steal() throws VehicleStateException{
        this.state.steal(this);
    }

    /**
     * Accept a visitor operator to perform an action on this vehicle.
     * @param operator the visitor
     */
    public void accept(Operator operator) {
        operator.visit(this);
    }

    /**
     * Give a string representation of a vehicle
     * @return a String representation
     */
    public abstract String toString();
}
