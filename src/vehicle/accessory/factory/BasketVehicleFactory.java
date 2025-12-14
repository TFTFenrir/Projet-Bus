package vehicle.accessory.factory;

import factory.FactoryRegistry;
import vehicle.Vehicle;
import vehicle.accessory.BasketVehicle;

/**
 * Class for BasketVehicleFactory objects
 */
public class BasketVehicleFactory implements AccessoryFactory{
    /**
     * Register the Basket Vehicle Factory to the global registry
     */
    static {
        FactoryRegistry.register(new BasketVehicleFactory());
    }

    /**
     * Decorate the given vehicle with a Basket
     * @param vehicle - the given vehicle
     */
    public Vehicle decorate(Vehicle vehicle) {
        return new BasketVehicle(vehicle);
    }
}
