package user;

import vehicle.Vehicle;

/**
 * Represents a user who can rent vehicles and has a certain amount of money.
 */
public class User {
    
    /**
     * The starting amount of money every user begins with.
     */
    public static float STARTMONEY = 300;
    
    /**
     * The amount of money currently owned by the user.
     */
    protected float money;

    /** Number of vehicles rented by the user */
    protected int nbRented;

    /** Reduction earned by the user */
    protected float reduction;
    
    /**
     * The name of the user.
     */
    protected String name;
    

    /**
     * Constructs a new user with the given name and the default starting money.
     * 
     * @param name the name of the user
     */
    public User(String name) {
        this.money = STARTMONEY;
        this.nbRented = 0;
        this.reduction = 0;
        this.name = name;
    }

    /**
     * Returns the amount of money the user currently has.
     * 
     * @return the user's current money
     */
    public float getMoney() {
        return this.money;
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
     */
    public void rentAVehicle(Vehicle v) {
        this.money -= v.getPrice();
    }
}
