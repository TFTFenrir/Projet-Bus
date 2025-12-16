package control.operator;

import org.junit.jupiter.api.Test;
import station.Spot;
import station.Station;
import control.ControlCenter;
import vehicle.Bike;
import vehicle.Vehicle;
import vehicle.state.AvailableVehicle;
import vehicle.state.StolenVehicle;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ThiefTest {

    @Test
    public void thiefStealsVehicleWhenRandomIsZero() throws Exception {
        ControlCenter cc = ControlCenter.getInstance(1);
        Station station = cc.getStations().get(0);

        Vehicle bike = new Bike();
        bike.changeState(new AvailableVehicle());
        station.depositVehicle(bike);

        // Mock Random
        Random mockRandom = mock(Random.class);
        when(mockRandom.nextInt(3)).thenReturn(0); // always trigger theft

        Thief thief = new Thief(cc, mockRandom);
        thief.act();

        assertTrue(bike.getState() instanceof StolenVehicle);
        assertTrue(station.getSpots().stream().allMatch(Spot::isFree));
    }

    @Test
    public void thiefDoesNotStealVehicleWhenRandomIsNotZero() throws Exception {
        ControlCenter cc = ControlCenter.getInstance(1);
        Station station = cc.getStations().get(0);

        Vehicle bike = new Bike();
        bike.changeState(new AvailableVehicle());
        station.depositVehicle(bike);

        Random mockRandom = mock(Random.class);
        when(mockRandom.nextInt(3)).thenReturn(1); // theft will not occur

        Thief thief = new Thief(cc, mockRandom);
        thief.act();

        assertTrue(bike.getState() instanceof AvailableVehicle);
        assertFalse(station.getSpots().stream().allMatch(Spot::isFree));
    }
}
