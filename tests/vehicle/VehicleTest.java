package vehicle;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import vehicle.state.*;
import exception.*;

public abstract class VehicleTest {

    protected Vehicle vehicle;

    protected int supplement;

    protected int price;

    protected abstract Vehicle createVehicle();

    @BeforeEach 
    public void before() {
        this.supplement = 0;
        this.price = 0;
        this.vehicle = createVehicle();   
    }

    @Test
    public void getPriceIsOK() {
        assertEquals(this.vehicle.getPrice(), this.price + this.supplement);
    }
     
    @Test
    public void vehicleIsAvailableAtCreation() {
        assertTrue(this.vehicle.getState() instanceof AvailableVehicle);
    }

    @Test 
    public void changeStateCorrectlyChangeTheStateOfAVehicle() {
        assertTrue(this.vehicle.getState() instanceof AvailableVehicle);
        this.vehicle.changeState(new BrokenVehicle());
        assertFalse(this.vehicle.getState() instanceof AvailableVehicle);
        assertTrue(this.vehicle.getState() instanceof BrokenVehicle);
    }

    @Test
    public void rentIsOkayIfItIsAvailableVehicle() throws VehicleStateException{
        VehicleState stateBefore = this.vehicle.getState();
        this.vehicle.rent();
        VehicleState stateAfter = this.vehicle.getState();
        assertTrue(stateBefore instanceof AvailableVehicle);
        assertTrue(stateAfter instanceof LocatedVehicle);
    }

    @Test
    public void rentThrowExceptionIfLocatedVehicle() {
        this.vehicle.changeState(new LocatedVehicle());
        VehicleState stateBefore = this.vehicle.getState();
        assertTrue(stateBefore instanceof LocatedVehicle);
        assertThrows(LocatedVehicleException.class, () -> {this.vehicle.rent();});
    }

    @Test
    public void rentThrowExceptionIfBrokenVehicle() {
        this.vehicle.changeState(new BrokenVehicle());
        VehicleState stateBefore = this.vehicle.getState();
        assertTrue(stateBefore instanceof BrokenVehicle);
        assertThrows(BrokenVehicleException.class, () -> {this.vehicle.rent();});
    }

    @Test
    public void rentThrowExceptionIfStolenVehicle() {
        this.vehicle.changeState(new StolenVehicle());
        VehicleState stateBefore = this.vehicle.getState();
        assertTrue(stateBefore instanceof StolenVehicle);
        assertThrows(StolenVehicleException.class, () -> {this.vehicle.rent();});
    }

    @Test
    public void depositIsOkayIfItIsALocatedVehicle() throws VehicleStateException {
        this.vehicle.changeState(new LocatedVehicle());
        VehicleState stateBefore = this.vehicle.getState();
        int nbBeforeHsBefore = this.vehicle.getNbBeforeHs();
        this.vehicle.deposit();
        VehicleState stateAfter = this.vehicle.getState();
        int nbBeforeHsAfter = this.vehicle.getNbBeforeHs();
        assertEquals(nbBeforeHsAfter, nbBeforeHsBefore - 1);
        assertTrue(stateBefore instanceof LocatedVehicle);
        if (nbBeforeHsAfter != 0) {
            assertTrue(stateAfter instanceof AvailableVehicle);
        } else {
            assertTrue(stateAfter instanceof BrokenVehicle);
            assertEquals(0,nbBeforeHsAfter);
        }
    } 

    @Test
    public void depositThrowExceptionIfAvailableVehicle() {
        VehicleState stateBefore = this.vehicle.getState();
        assertTrue(stateBefore instanceof AvailableVehicle);
        assertThrows(AvailableVehicleException.class, () -> {this.vehicle.deposit();});
    }

    @Test
    public void depositThrowExceptionIfBrokenVehicle() {
        this.vehicle.changeState(new BrokenVehicle());
        VehicleState stateBefore = this.vehicle.getState();
        assertTrue(stateBefore instanceof BrokenVehicle);
        assertThrows(BrokenVehicleException.class, () -> {this.vehicle.deposit();});
    }

    @Test
    public void depositThrowExceptionIfStolenVehicle() {
        this.vehicle.changeState(new StolenVehicle());
        VehicleState stateBefore = this.vehicle.getState();
        assertTrue(stateBefore instanceof StolenVehicle);
        assertThrows(StolenVehicleException.class, () -> {this.vehicle.deposit();});
    }

    @Test
    public void repairIsOkayIfItIsABrokenVehicle() throws VehicleStateException{
        this.vehicle.changeState(new BrokenVehicle());
        this.vehicle.setNbBeforeHs(0);
        VehicleState stateBefore = this.vehicle.getState();
        int nbBeforeHsBefore = this.vehicle.getNbBeforeHs();
        this.vehicle.repair();
        VehicleState stateAfter = this.vehicle.getState();
        int nbBeforeHsAfter = this.vehicle.getNbBeforeHs();
        assertTrue(stateBefore instanceof BrokenVehicle);
        assertTrue(stateAfter instanceof AvailableVehicle);
        assertEquals(nbBeforeHsBefore,0);
        assertFalse(nbBeforeHsAfter==0);
    } 

    @Test
    public void repairThrowExceptionIfAvailableVehicle() {
        VehicleState stateBefore = this.vehicle.getState();
        assertTrue(stateBefore instanceof AvailableVehicle);
        assertThrows(AvailableVehicleException.class, () -> {this.vehicle.repair();});
    }

    @Test
    public void repairThrowExceptionIfLocatedVehicle() {
        this.vehicle.changeState(new LocatedVehicle());
        VehicleState stateBefore = this.vehicle.getState();
        assertTrue(stateBefore instanceof LocatedVehicle);
        assertThrows(LocatedVehicleException.class, () -> {this.vehicle.repair();});
    }

    @Test
    public void repairThrowExceptionIfStolenVehicle() {
        this.vehicle.changeState(new StolenVehicle());
        VehicleState stateBefore = this.vehicle.getState();
        assertTrue(stateBefore instanceof StolenVehicle);
        assertThrows(StolenVehicleException.class, () -> {this.vehicle.repair();});
    }

    @Test 
    public void stealIsOkayIfItIsAnAvailableVehicle() throws VehicleStateException{
        this.vehicle.changeState(new AvailableVehicle());
        VehicleState stateBefore = this.vehicle.getState();
        this.vehicle.steal();
        VehicleState stateAfter = this.vehicle.getState();
        assertTrue(stateBefore instanceof AvailableVehicle);
        assertTrue(stateAfter instanceof StolenVehicle);
    }

    @Test 
    public void stealThrowExceptionIfLocatedVehicle() {
        this.vehicle.changeState(new LocatedVehicle());
        VehicleState stateBefore = this.vehicle.getState();
        assertTrue(stateBefore instanceof LocatedVehicle);
        assertThrows(LocatedVehicleException.class, () -> {this.vehicle.steal();});
    }

    @Test 
    public void stealThrowExceptionIfBrokenVehicle() {
        this.vehicle.changeState(new BrokenVehicle());
        VehicleState stateBefore = this.vehicle.getState();
        assertTrue(stateBefore instanceof BrokenVehicle);
        assertThrows(BrokenVehicleException.class, () -> {this.vehicle.steal();});
    }

    @Test 
    public void stealThrowExceptionIfStolenVehicle() {
        this.vehicle.changeState(new StolenVehicle());
        VehicleState stateBefore = this.vehicle.getState();
        assertTrue(stateBefore instanceof StolenVehicle);
        assertThrows(StolenVehicleException.class, () -> {this.vehicle.steal();});
    }
    
}