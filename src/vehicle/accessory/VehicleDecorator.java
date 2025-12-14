package vehicle.accessory;

import vehicle.Vehicle;

/**
 * Class for VehicleDecorator objects
 */
public abstract class VehicleDecorator extends Vehicle {
    /** The vehicle we want to add a Decorator */
    protected Vehicle base;

    /**
     * Decore the given vehicle with the decorator
     * @param base - the vehicle we want to decorate with the decorator
     */
    public VehicleDecorator(Vehicle base) {
        super();
        this.base = base;
    }
}
