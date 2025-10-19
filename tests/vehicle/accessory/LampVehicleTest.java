package vehicle.accessory;
import org.junit.jupiter.api.*;
import vehicle.*;
import vehicle.VehicleTest;

public class LampVehicleTest extends VehicleTest {
    
    protected Vehicle createVehicle() {
        Bike v = new Bike();
        this.price = Bike.BIKE_PRICE;
        this.supplement = LampVehicle.LAMP_PRICE;
        LampVehicle lv = new LampVehicle(v);
        return lv;
    }
}
