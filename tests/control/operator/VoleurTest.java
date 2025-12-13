package control.operator;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import vehicle.Vehicle;
import vehicle.Bike;
import vehicle.state.*;

/**
 * Unit tests for Voleur visitor
 */
public class VoleurTest {

    private Vehicle locatedBike;
    private Vehicle brokenBike;
    private Vehicle availableBike;
    private Vehicle stolenBike;
    private Voleur voleur;

    @BeforeEach
    public void setup() {
        locatedBike = new Bike();
        locatedBike.changeState(new LocatedVehicle());

        brokenBike = new Bike();
        brokenBike.changeState(new BrokenVehicle());

        availableBike = new Bike();
        availableBike.changeState(new AvailableVehicle());

        stolenBike = new Bike();
        stolenBike.changeState(new StolenVehicle());

        voleur = new Voleur();
    }

    @Test
    public void stealLocatedBike() {
        locatedBike.accept(voleur);
        assertTrue(locatedBike.getState() instanceof StolenVehicle, "Located bike should be stolen");
    }

    @Test
    public void stealOtherStates() {
        brokenBike.accept(voleur);
        availableBike.accept(voleur);
        stolenBike.accept(voleur);

        assertTrue(brokenBike.getState() instanceof BrokenVehicle, "Broken bike cannot be stolen");
        assertTrue(availableBike.getState() instanceof AvailableVehicle, "Available bike cannot be stolen");
        assertTrue(stolenBike.getState() instanceof StolenVehicle, "Already stolen bike remains stolen");
    }
}
