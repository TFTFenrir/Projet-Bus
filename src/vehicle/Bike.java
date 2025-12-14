package vehicle;

/**
 * class for Bike object
 */
public class Bike extends Vehicle {

    /** Price for a Bike */
    public static int BIKE_PRICE = 10;

    /**
     * Build a bike object
     */
    public Bike() {
        super();
        this.price = BIKE_PRICE;
    }

    /**
     * Give a string representation of a vehicle
     * @return a String representation
     */
    public String toString() {
        return "Bike";
    }
}