package vehicle.factory;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import vehicle.Bike;
import vehicle.Vehicle;

public class BikeFactoryTest extends VehicleFactoryTest {

    @Override
    protected VehicleFactory createVehicleFactory() {
        return new BikeFactory();
    }

    @Test
    public void createdVehicleIsABike() {
        Vehicle vehicle = this.vehicleFactory.createVehicle();
        assertTrue(vehicle instanceof Bike);
    }
}