package vehicle.factory;

import vehicle.Vehicle;

/**
 * Interface for Vehicle Factory
 */
public interface VehicleFactory {
    /**
     * Create a vehicle
     * @return the created vehicle
     */
    public Vehicle createVehicle();
}