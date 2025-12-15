package vehicle.accessory.factory;

import vehicle.Vehicle;

/**
 * Interface for Accessory Factory objects
 */
public interface AccessoryFactory {
    /**
     * Decorate the given vehicle
     * @param vehicle - the given vehicle
     * @return the decorated vehicle
     */
    public Vehicle decorate(Vehicle vehicle);
}
