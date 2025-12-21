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
        bike.changeState(new vehicle.state.LocatedVehicle()); 
        spot.park(bike);
        bike.changeState(new BrokenVehicle()); 
    }

    @Test
    public void repairRepairsAndPutBackVehicle() {
        reparer.act();
        assertTrue(
            (spot.getVehicle().getState() instanceof AvailableVehicle) || (reparer.getVehiclesToRepair().get(spot.getVehicle()) > 0),
            "Vehicle should be repaired"
        );
    }
}
