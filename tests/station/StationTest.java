package station;

import station.Spot;
import station.listener.StationListener;
import vehicle.Bike;
import control.ControlCenter;
import exception.TakenSpotException;
import exception.FreeSpotException;
import exception.VehicleStateException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StationTest {

    private Station station;
    //private Vehicle vTest;

    @BeforeEach
    public void init() {
        this.station = new Station("La Station Test",1);
        //this.vTest = new Bike();
    }

    @Test 
    public void hasFreeSpotIsCorrect() {

    }

    @Test 
    public void addListenerIsWellAddingAListener() {
        ControlCenter cc = ControlCenter.getInstance(0);
        assertTrue(cc instanceof StationListener);
        assertTrue(this.station.getListeners().isEmpty());
        this.station.addListener(cc);
        assertFalse(this.station.getListeners().isEmpty());
        assertEquals(this.station.getListeners().get(0), cc);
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