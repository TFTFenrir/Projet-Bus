package control.operator;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import vehicle.Vehicle;
import vehicle.Bike;
import vehicle.state.*;

/**
 * Unit tests for Repairer visitor
 */
public class RepairerTest {

    private Vehicle brokenBike;
    private Vehicle availableBike;
    private Repairer reparer;

    @BeforeEach
    public void setup() {
        brokenBike = new Bike();
        brokenBike.changeState(new BrokenVehicle());
        availableBike = new Bike();
        availableBike.changeState(new AvailableVehicle());
        reparer = new Repairer();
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
