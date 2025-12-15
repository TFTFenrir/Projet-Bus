package vehicle.factory;
import factory.FactoryRegistry;
import vehicle.Vehicle;
import vehicle.Bike;

/**
 * Factory for Bike vehicles
 */
public class BikeFactory implements VehicleFactory {

    /**
     * Build a BikeFactory object. NEVER USED. Wrote only for doc
     */
    public BikeFactory() {}

    /**
     * Register the Bike Factory to the global registry
     */
    static {
        FactoryRegistry.register(new BikeFactory());
    }

    /**
     * Create a Bike vehicle
     * @return the created Bike vehicle
     */
    @Override
    public Vehicle createVehicle() {
        return new Bike();
    }

}