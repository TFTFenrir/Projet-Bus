package vehicle.accessory.factory;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import vehicle.accessory.LampVehicle;

public class LampVehicleFactoryTest extends AccessoryFactoryTest{

    @Override
    public AccessoryFactory createFactory() {
        return new LampVehicleFactory();
    }

    @Test
    public void decoratedVehicleHasALamp() {
        assertFalse(this.vehicle instanceof LampVehicle);
        this.vehicle = this.factory.decorate(this.vehicle);
        assertTrue(this.vehicle instanceof  LampVehicle);
    }

}
