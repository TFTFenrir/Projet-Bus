package station;

import exception.*;
import station.Spot;
import station.listener.StationListener;
import user.User;
import vehicle.Bike;
import control.ControlCenter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import vehicle.Vehicle;
import vehicle.state.AvailableVehicle;
import vehicle.state.LocatedVehicle;

import static org.junit.jupiter.api.Assertions.*;

public class StationTest {

    private Station station;
    private Vehicle vTest;

    @BeforeEach
    public void init() {
        this.station = new Station("La Station Test",1);
        this.vTest = new Bike();
        this.vTest.changeState(new LocatedVehicle());
    }

    @Test
    public void depositIsCorrectIfStationNotFull() throws FullStationException, TakenSpotException, VehicleStateException{
        assertTrue(this.station.hasFreeSpot());
        this.station.depositVehicle(this.vTest);
        assertFalse(this.station.hasFreeSpot());
        assertEquals(this.vTest, this.station.getSpots().getFirst().getVehicle());
    }

    @Test
    public void depositThrowExceptionIfStationFull()  throws TakenSpotException {
        try {
            this.station.depositVehicle(this.vTest);
        } catch (Exception e) {
            fail();
        }
        assertFalse(this.station.hasFreeSpot());
        assertThrows(FullStationException.class, () -> {this.station.depositVehicle(this.vTest);});
    }

    @Test
    public void rentIsCorrectIfStationNotEmpty() throws EmptyStationException, FullStationException, VehicleStateException, TakenSpotException, FreeSpotException{
        this.station.depositVehicle(this.vTest);
        this.vTest.changeState(new AvailableVehicle());
        assertTrue(this.station.hasOccupiedSpot());
        assertTrue(!this.station.getSpots().getFirst().isFree());
        this.station.rentVehicle(new User("All Might"));
        assertFalse(this.station.hasOccupiedSpot());
    }

    @Test
    public void rentThrowExceptionIfStationEmpty() throws VehicleStateException {
        assertFalse(this.station.hasOccupiedSpot());
        assertThrows(EmptyStationException.class, () -> {this.station.rentVehicle(new User("All Might"));});
    }

    @Test 
    public void addListenerIsWellAddingAListener() {
        ControlCenter cc = ControlCenter.getInstance(0);
        assertTrue(this.station.getListeners().isEmpty());
        this.station.addListener(cc);
        assertFalse(this.station.getListeners().isEmpty());
        assertEquals(this.station.getListeners().getFirst(), cc);
        ControlCenter.reset();
    }

    @Test
    public void removeListenerIsWellRemovingAListener() {
        ControlCenter cc = ControlCenter.getInstance(0);
        this.station.addListener(cc);
        assertTrue(this.station.getListeners().contains(cc));
        this.station.removeListener(cc);
        assertFalse(this.station.getListeners().contains(cc));
        ControlCenter.reset();
    }


}