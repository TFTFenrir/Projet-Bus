package vehicle.factory;
import vehicle.Vehicle;
import vehicle.Bike;

/**
 * Factory for Bike vehicles
 */
public class BikeFactory implements VehicleFactory {
    /**
     * Create a Bike vehicle
     * @return the created Bike vehicle
     */
    @Override
    public Vehicle createVehicle() {
        return new Bike();
    }
}