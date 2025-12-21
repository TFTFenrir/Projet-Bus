package vehicle;
import org.junit.jupiter.api.*;
import vehicle.Vehicle;
public class BikeTest extends VehicleTest {
    
    protected Vehicle createVehicle() {
        Bike v = new Bike();
        this.price = Bike.BIKE_PRICE;
        return v;
    }
}
