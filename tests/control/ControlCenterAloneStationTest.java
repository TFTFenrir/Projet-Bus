package control;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

import control.operator.Voleur;
import station.Station;
import station.Spot;
import vehicle.Bike;
import vehicle.Vehicle;
import vehicle.state.LocatedVehicle;
import vehicle.state.StolenVehicle;

public class ControlCenterAloneStationTest {

    private ControlCenter controlCenter;
    private Station station;

    @BeforeEach
    public void before() throws Exception {
        ControlCenter.reset();
        controlCenter = ControlCenter.getInstance(1);
        station = controlCenter.getStations().get(0);
    }

    @Test
    public void vehicleIsStolenAfterTwoAloneStates() throws Exception {
        Vehicle bike = new Bike();
        bike.changeState(new LocatedVehicle());
        station.depositVehicle(bike);
        // First time unit: station has 1 vehicle
        station.checkState();
        // Second time unit: station still has 1 vehicle
        station.checkState();
        // After 2 "alone" states, bike should be stolen
        assertTrue(bike.getState() instanceof StolenVehicle);
    }
}
