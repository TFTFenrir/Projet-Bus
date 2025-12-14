package control.operator;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import vehicle.Bike;
import vehicle.Vehicle;
import vehicle.state.AvailableVehicle;
import vehicle.state.StolenVehicle;

public class VoleurTest {

    @Test
    public void voleurStealsAvailableVehicle() throws Exception {
        Vehicle bike = new Bike();
        bike.changeState(new AvailableVehicle());
        Voleur voleur = new Voleur();
        bike.accept(voleur);
        assertTrue(bike.getState() instanceof StolenVehicle);
    }

    @Test
    public void voleurDoesNotStealNonAvailableVehicle() throws Exception {
        Vehicle bike = new Bike();
        bike.changeState(new StolenVehicle());
        Voleur voleur = new Voleur();
        bike.accept(voleur);
        assertTrue(bike.getState() instanceof StolenVehicle);
    }
}
