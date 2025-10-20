package vehicle;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import vehicle.state.*;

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

    public void rentIsOkayIfItIsAvailableVehicle() {
        VehicleState stateBefore = this.vehicle.getState();
        this.vehicle.rent();
        VehicleState stateAfter = this.vehicle.getState();
        assertTrue(stateBefore instanceof AvailableVehicle);
        assertTrue(stateAfter instanceof LocatedVehicle);
    }

    public void rentThrowExceptionIfLocatedVehicle() {
        this.vehicle.setState(new LocatedVehicle());
        VehicleState stateBefore = this.vehicle.getState();
        assertTrue(stateBefore instanceof LocatedVehicle);
        assertThrows(LocatedVehicleException.class, () -> {this.vehicle.rent();});
    }

    public void rentThrowExceptionIfBrokenVehicle() {
        this.vehicle.setState(new BrokenVehicle());
        VehicleState stateBefore = this.vehicle.getState();
        assertTrue(stateBefore instanceof BrokenVehicle);
        assertThrows(BrokenVehicleException.class, () -> {this.vehicle.rent();});
    }

    public void rentThrowExceptionIfStolenVehicle() {
        this.vehicle.setState(new StolenVehicle());
        VehicleState stateBefore = this.vehicle.getState();
        assertTrue(stateBefore instanceof StolenVehicle);
        assertThrows(StolenVehicleException.class, () -> {this.vehicle.rent();});
    }

    public void depositIsOkayIfItIsALocatedVehicle() {
        this.vehicle.setState(new LocatedVehicle());
        VehicleState stateBefore = this.vehicle.getState();
        this.vehicle.deposit();
        VehicleState stateAfter = this.vehicle.getState();
        assertTrue(stateBefore instanceof LocatedVehicle);
        assertTrue(stateAfter instanceof AvailableVehicle);
    } 

    public void depositThrowExceptionIfAvailableVehicle() {
        VehicleState stateBefore = this.vehicle.getState();
        assertTrue(stateBefore instanceof AvailableVehicle);
        assertThrows(AvailableVehicleException.class, () -> {this.vehicle.deposit()});
    }

    public void depositThrowExceptionIfBrokenVehicle() {
        this.vehicle.setState(new BrokenVehicle());
        VehicleState stateBefore = this.vehicle.getState();
        assertTrue(stateBefore instanceof BrokenVehicle);
        assertThrows(BrokenVehicleException.class, () -> {this.vehicle.deposit()});
    }

    public void depositThrowExceptionIfStolenVehicle() {
        this.vehicle.setState(new StolenVehicle());
        VehicleState stateBefore = this.vehicle.getState();
        assertTrue(stateBefore instanceof StolenVehicle);
        assertThrows(StolenVehicleException.class, () -> {this.vehicle.deposit()});
    }

    public void repairIsOkayIfItIsABrokenVehicle() {
        this.vehicle.setState(new BrokenVehicle());
        VehicleState stateBefore = this.vehicle.getState();
        this.vehicle.deposit();
        VehicleState stateAfter = this.vehicle.getState();
        assertTrue(stateBefore instanceof BrokenVehicle);
        assertTrue(stateAfter instanceof AvailableVehicle);
    } 

    public void repairThrowExceptionIfAvailableVehicle() {
        VehicleState stateBefore = this.vehicle.getState();
        assertTrue(stateBefore instanceof AvailableVehicle);
        assertThrows(AvailableVehicleException.class, () -> {this.vehicle.repair()});
    }

    public void repairThrowExceptionIfLocatedVehicle() {
        this.vehicle.setState(new LocatedVehicle());
        VehicleState stateBefore = this.vehicle.getState();
        assertTrue(stateBefore instanceof LocatedVehicle);
        assertThrows(LocatedVehicleException.class, () -> {this.vehicle.repair()});
    }

    public void repairThrowExceptionIfStolenVehicle() {
        this.vehicle.setState(new StolenVehicle());
        VehicleState stateBefore = this.vehicle.getState();
        assertTrue(stateBefore instanceof StolenVehicle);
        assertThrows(StolenVehicleException.class, () -> {this.vehicle.repair()});
    }
    
}