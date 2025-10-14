package vehicle;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import vehicle.state.AvailableVehicle;

public abstract class VehicleTest {

    protected Vehicle vehicle;

    protected int supplement;

    protected int price;

    protected abstract Vehicle createVehicle();

    @BeforeEach 
    public void before() {
        this.supplement = 0;
        this.price = 0;
        this.vehicle = createVehicle();   
    }

    @Test
    public void getPriceIsOK() {
        assertEquals(this.vehicle.getPrice(), this.price + this.supplement);
    }

    @Test
    public void vehicleIsAvailableAtCreation() {
        assertTrue(this.vehicle.getState() instanceof AvailableVehicle);
    }


}