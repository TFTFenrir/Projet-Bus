package vehicle.accessory;
import vehicle.*;

/**
 * class for the decorator LampVehicle object
 */
public class LampVehicle extends VehicleDecorator {

    /** The lamp's price*/
    public static int LAMP_PRICE = 3;

    /**
     * Decore the given vehicle with a lamp
     * @param base - the vehicle we want to decorate with the lamp
     */
    public LampVehicle(Vehicle base) {
        super(base);
    }

    /**
     * Get the price of the vehicle + the price of the lamp
     * @return the price of the vehicle + the price of the lamp
     * @see Vehicle#getPrice()
     */
    @Override
    public int getPrice() {
        return this.base.getPrice() + LampVehicle.LAMP_PRICE;
    }

    /**
     * Give a string representation of a vehicle
     * @return a String representation
     */
    public String toString() {
        return base.toString() + "+LAMP";
    }
}