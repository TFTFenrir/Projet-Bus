package vehicle.accessory.factory;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import vehicle.accessory.BasketVehicle;

public class BasketVehicleFactoryTest extends AccessoryFactoryTest{

    @Override
    public AccessoryFactory createFactory() {
        return new BasketVehicleFactory();
    }

    @Test
    public void decoratedVehicleHasABasket() {
        assertFalse(this.vehicle instanceof BasketVehicle);
        this.vehicle = this.factory.decorate(this.vehicle);
        assertTrue(this.vehicle instanceof  BasketVehicle);
    }

}
