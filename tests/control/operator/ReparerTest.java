package control.operator;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import vehicle.Vehicle;
import vehicle.Bike;
import vehicle.state.*;

/**
 * Unit tests for Reparer visitor
 */
public class ReparerTest {

    private Vehicle brokenBike;
    private Vehicle availableBike;
    private Reparer reparer;

    @BeforeEach
    public void setup() {
        brokenBike = new Bike();
        brokenBike.changeState(new BrokenVehicle());

        availableBike = new Bike();
        availableBike.changeState(new AvailableVehicle());

        reparer = new Reparer();
    }

    @Test
    public void repairBrokenBike() {
        brokenBike.accept(reparer);
        assertTrue(brokenBike.getState() instanceof AvailableVehicle, "Broken bike should be repaired");
    }

    @Test
    public void repairAvailableBike() {
        availableBike.accept(reparer);
        assertTrue(availableBike.getState() instanceof AvailableVehicle, "Available bike should remain unchanged");
    }
}
