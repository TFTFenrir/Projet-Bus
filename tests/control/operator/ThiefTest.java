package control.operator;

import control.ControlCenter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import station.Spot;
import station.Station;
import vehicle.Bike;
import vehicle.Vehicle;
import vehicle.state.AvailableVehicle;
import vehicle.state.StolenVehicle;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
 
public class ThiefTest {

    private ControlCenter cc;
    private Station station;
    private Vehicle bike;
    private Random mockRandom;

    @BeforeEach
    public void setUp() throws Exception {
        cc = ControlCenter.getInstance(1);
        station = cc.getStations().get(0);
        bike = new Bike();
        bike.changeState(new vehicle.state.LocatedVehicle());
        station.depositVehicle(bike);
        mockRandom = mock(Random.class);
    }


    @Test
    public void thiefStealsVehicleWhenRandomIsZero() {
        when(mockRandom.nextInt(3)).thenReturn(0);
        Thief thief = new Thief(cc, mockRandom);
        thief.act();
        assertTrue(bike.getState() instanceof StolenVehicle);
        assertTrue(station.getSpots().stream().allMatch(Spot::isFree));
    }

    @Test
    public void thiefDoesNotStealVehicleWhenRandomIsNotZero() {
        when(mockRandom.nextInt(3)).thenReturn(1);
        Thief thief = new Thief(cc, mockRandom);
        thief.act();
        assertTrue(bike.getState() instanceof AvailableVehicle);
        assertFalse(station.getSpots().stream().allMatch(Spot::isFree));
    }
}
