package vehicle.factory;
import factory.FactoryRegistry;
import vehicle.Vehicle;
import vehicle.Bike;

/**
 * Factory for Bike vehicles
 */
public class BikeFactory implements VehicleFactory {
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

    public String toString() {
        return "oui";
    }
}