package control.operator;

import org.junit.jupiter.api.Test;
import station.Spot;
import station.Station;
import control.ControlCenter;
import vehicle.Bike;
import vehicle.Vehicle;
import vehicle.state.BrokenVehicle;

import static org.junit.jupiter.api.Assertions.*;

public class ReparerTest {

    @Test
    public void repairerRepairsBrokenVehicle() throws Exception {
        ControlCenter cc = ControlCenter.getInstance(1);
        Station station = cc.getStations().get(0);

        Vehicle bike = new Bike();
        bike.changeState(new BrokenVehicle());
        station.depositVehicle(bike);

        Reparer reparer = new Reparer(cc);
        reparer.act();

        // Vehicle is back in the station
        Spot spot = station.getSpots().stream().filter(s -> !s.isFree()).findFirst().orElse(null);
        assertNotNull(spot);

        // Vehicle is repaired
        assertFalse(spot.isFree());
        assertFalse(spot.getVehicle().getState() instanceof BrokenVehicle);
    }
}
