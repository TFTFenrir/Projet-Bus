package vehicle.accessory.factory;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import vehicle.Bike;
import vehicle.Vehicle;
import vehicle.accessory.*;

public abstract class AccessoryFactoryTest {
    protected AccessoryFactory factory;

    protected Vehicle vehicle;

    protected abstract AccessoryFactory createFactory();

    @BeforeEach
    public void before() {
        this.factory = this.createFactory();
    }

    @Test
    public void createdObjectIsNotNull() {
        vehicle = new Bike();
        vehicle = this.factory.decorate(vehicle);
        assertNotNull(vehicle);
    }
}
