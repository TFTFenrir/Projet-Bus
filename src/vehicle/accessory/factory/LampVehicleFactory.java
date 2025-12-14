package vehicle.accessory.factory;

import factory.FactoryRegistry;
import vehicle.Vehicle;

import vehicle.accessory.LampVehicle;

/**
 * Class for LampVehicleFactory objects
 */
public class LampVehicleFactory implements AccessoryFactory{
    /**
     * Register the Lamp Vehicle Factory to the global registry
     */
    static {
        FactoryRegistry.register(new LampVehicleFactory());
    }

    /**
     * Decorate the given vehicle with a Lamp
     * @param vehicle - the given vehicle
     */
    public Vehicle decorate(Vehicle vehicle) {
        return new LampVehicle(vehicle);
    }
}
