package control.operator;

import static org.junit.jupiter.api.Assertions.*;

import control.ControlCenter;
import station.Station;
import station.Spot;
import vehicle.Bike;
import vehicle.Vehicle;
import vehicle.state.BrokenVehicle;
import vehicle.state.AvailableVehicle;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ReparerTest {

    private ControlCenter controlCenter;
    private Reparer reparer;
    private Station station;
    private Spot spot;
    private Vehicle bike;

    @BeforeEach
    public void setup() throws Exception {
        ControlCenter.reset();
        controlCenter = ControlCenter.getInstance(1);
        reparer = new Reparer(controlCenter);
        station = controlCenter.getStations().get(0);
        spot = station.getSpots().get(0);
        bike = new Bike();
        bike.changeState(new BrokenVehicle());
        spot.park(bike);
    }

    @Test
    public void actCollectsBrokenVehicle() {
        reparer.act();
        assertTrue(spot.isFree(), "Spot should be empty after collection");
    }

    @Test
    public void repairRepairsAndPutBackVehicle() {
        reparer.act();
        reparer.repair();
        assertFalse(spot.isFree(), "Spot should contain the vehicle again");
        assertTrue(
            spot.getVehicle().getState() instanceof AvailableVehicle,
            "Vehicle should be repaired"
        );
    }
}
