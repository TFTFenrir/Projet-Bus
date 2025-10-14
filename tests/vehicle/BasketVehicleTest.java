package vehicle;
import org.junit.jupiter.api.*;
import vehicle.VehicleTest;
import vehicle.*;
import vehicle.accessory.*;

public class BasketVehicleTest extends VehicleTest{
    
    protected Vehicle createVehicle() {
        Bike v = new Bike();
        this.price = Bike.BIKE_PRICE;
        this.supplement = BasketVehicle.BASKET_PRICE;
        BasketVehicle bv = new BasketVehicle(v);
        return bv;
    }
}
