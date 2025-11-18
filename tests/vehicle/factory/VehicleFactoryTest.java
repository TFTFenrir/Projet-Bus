package vehicle.factory;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import vehicle.Vehicle;

public abstract class VehicleFactoryTest {

    protected VehicleFactory vehicleFactory;

    protected abstract VehicleFactory createVehicleFactory();

    @BeforeEach
    public void before() {
        this.vehicleFactory = createVehicleFactory();
    }

    @Test
    public void createVehicleIsNotNull() {
        Vehicle vehicle = this.vehicleFactory.createVehicle();
        assertNotNull(vehicle);
    }
}