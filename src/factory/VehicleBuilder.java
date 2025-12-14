package factory;

import vehicle.Vehicle;
import vehicle.accessory.factory.AccessoryFactory;

import java.util.Random;

/**
 * Class for VehicleBuilder object
 */
public class VehicleBuilder {
    /** The vehicle base we want to decorate */
    private Vehicle vehicle;
    /** Random object */
    private final Random random = new Random();

    /**
     * Build a VehicleBuilder object. NEVER USED. Wrote only for doc
     */
    public VehicleBuilder() {}

    /**
     * Set the base vehicle we want to build
     * @param vehicle - the vehicle we want to build
     */
    public void setBaseVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    /**
     * Build a random vehicle from the based one
     * @return the built vehicle
     */
    public Vehicle buildRandom() {
        for (AccessoryFactory factory : FactoryRegistry.getAccessoryFactories()) {
            int r = this.random.nextInt(3);
            if ( r== 2) {
                this.vehicle = factory.decorate(this.vehicle);
            }
        }
        return this.vehicle;
    }

}
