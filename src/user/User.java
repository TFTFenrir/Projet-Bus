package user;

import vehicle.Vehicle;
import exception.VehicleStateException;
import exception.NotEnoughMoneyException;

/**
 * Represents a user who can rent vehicles and has a certain amount of money.
 */
public class User {

    /** Base Money for a Standard User */
    public static int USER_BASEMONEY = 400;

    /** The amount of money currently owned by the user.*/
    protected double money;

    /** Number of vehicles rented by the user */
    protected int nbRented;

    /** Reduction earned by the user */
    protected double reduction;
    
    /** The name of the user */
    protected String name;
    

    /**
     * Constructs a new user with the given name and the default starting money.
     * 
     * @param name the name of the user
     */
    public User(String name) {
        this.money = User.USER_BASEMONEY;
        this.nbRented = 0;
        this.reduction = 0;
        this.name = name;
    }

    /**
     * Returns the amount of money the user currently has.
     * 
     * @return the user's current money
     */
    public double getMoney() {
        return this.money;
    }

    /**
     * Set the amount of money earned by the user
     * 
     * @param amount - the amount of money
     */
    public void setMoney(double amount) {
        this.money = amount;
    }

    /**
     * Returns the name of the user.
     * 
     * @return the user's name
     */
    public String getName() {
        return this.name;
    }

    /**
     * Returns the number of rented vehicle by the user
     * 
     * @return the number of rented vehicles
     */
    public int getNbRented() {
        return this.nbRented;
    }

    /**
     * Set the number of rented Vehicle by the user
     * 
     * @param number - number of rented vehicle
     */
    public void setNbRented(int number) {
        this.nbRented = number;
    }

    /**
     * Rents a vehicle and subtracts its price from the user's money.
     * 
     * @param v the vehicle to rent
     * @throws NotEnoughMoneyException if the user does not have enough money
     */
    public void rentAVehicle(Vehicle v) throws NotEnoughMoneyException {
        int price = v.getPrice();
        double paiedPrice = price - (price * reduction);
        if (this.money > paiedPrice) {
            try {
                v.rent();
                this.setMoney(this.money -paiedPrice);
                this.setNbRented(this.getNbRented() + 1);
            } catch (VehicleStateException e) {
                System.err.println(e.getMessage());
            }
        } else {
            throw new NotEnoughMoneyException(this.name + " doesn't have enough money to rent this vehicle !");
        }
    }

    /**
     * Give a String representation of a User object
     * @return a string representation
     */
    public String toString() {
        return this.name + "(Standard User)";
    }
}
