package user;

import vehicle.Vehicle;

/**
 * Represents a user who can rent vehicles and has a certain amount of money.
 */
public class User {
    
    /**
     * The starting amount of money every user begins with.
     */
    public static Integer STARTMONEY = 300;
    
    /**
     * The amount of money currently owned by the user.
     */
    protected Integer money;
    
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
        this.name = name;
    }

    /**
     * Returns the amount of money the user currently has.
     * 
     * @return the user's current money
     */
    public Integer getMoney() {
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
     * Rents a vehicle and subtracts its price from the user's money.
     * 
     * @param v the vehicle to rent
     */
    public void rentAVehicle(Vehicle v) {
        this.money -= v.getPrice();
    }
}
