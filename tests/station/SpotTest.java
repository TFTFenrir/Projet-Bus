package station;

import station.Spot;
import vehicle.Bike;
import exception.TakenSpotException;
import exception.FreeSpotException;
import exception.VehicleStateException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SpotTest {

    protected Spot spot;
    protected Bike bike;

    @BeforeEach
    public void before(){
        this.spot = new Spot();
        this.bike = new Bike();
    }

    @Test
    public void getVehicleTestNull(){
        assertNull(this.spot.getVehicle());
    }

    @Test 
    public void isFreeOKTest(){
        assertTrue(this.spot.isFree());
    }

    @Test
    public void parkVehicleOKTest() throws TakenSpotException {
        this.spot.park(this.bike);
        assertEquals(this.bike, this.spot.getVehicle());
    }

    @Test
    public void parkVehicleNotFreeTest() throws TakenSpotException {
        this.spot.park(this.bike);
        assertThrows(TakenSpotException.class, () -> this.spot.park(this.bike));
    }

    @Test
    public void removeOKTest() throws TakenSpotException, FreeSpotException {
        this.spot.park(this.bike);
        Bike removed = (Bike) this.spot.remove();
        assertEquals(this.bike, removed);
        assertTrue(this.spot.isFree());
        assertNull(this.spot.getVehicle());
    }

    @Test
    public void removeOnEmptySpotTest(){
        assertThrows(FreeSpotException.class, () -> this.spot.remove());
    }

    @Test
    public void rentOKTest() throws FreeSpotException, VehicleStateException, TakenSpotException {
        this.spot.park(this.bike);
        this.spot.rent();

        assertTrue(this.spot.isFree());
        assertNull(this.spot.getVehicle());
        assertTrue(this.bike.isRented()); 
    }

    @Test
    public void rentNoVehicleTest() throws FreeSpotException, VehicleStateException {
        assertThrows(FreeSpotException.class, () -> this.spot.rent());
    }
}

