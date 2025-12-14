package vehicle.accessory;
import vehicle.*;

/**
 * class for the decorator BasketVehicle object
 */
public class BasketVehicle extends VehicleDecorator {

    /** The basket's price */
    public static int BASKET_PRICE = 5;

    /**
     * Decore the given vehicle with a Basket
     * @param base - the vehicle we want to decorate with the basket
     */
    public BasketVehicle(Vehicle base) {
        super(base);
    }

    /**
     * Get the price of the vehicle + the price of the basket
     * @return the price of the vehicle + the price of the basket
     * @see Vehicle.getPrice()
     */
    @Override
    public int getPrice() {
        return this.base.getPrice() + BasketVehicle.BASKET_PRICE;
    }

    /**
     * Give a string representation of a vehicle
     * @return a String representation
     */
    public String toString() {
        return base.toString() + "+BASKET";
    }
}