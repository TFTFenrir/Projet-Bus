package control.operator;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import exception.NotBrokenException;
import vehicle.Bike;
import vehicle.Vehicle;
import vehicle.state.AvailableVehicle;
import vehicle.state.BrokenVehicle;
import vehicle.state.VehicleState;
import java.util.Deque;
import java.util.ArrayDeque;

public class ReparerTest {
    
    private Reparer reparer;

    @BeforeEach
    public void before() {
        Reparer.reset();
        this.reparer = Reparer.getInstance();
    }

    @Test 
    public void getInstanceReturnTheSameObject() {
        Reparer anotherReparer = Reparer.getInstance();
        assertSame(this.reparer, anotherReparer);
    }

    @Test 
    public void waitingVehicleQueueIsEmptyAtStart() {
        assertTrue(this.reparer.getQueue().isEmpty());
    }

    @Test
    public void addVehicleToWaitingQueueIsOkayIfBroken() throws NotBrokenException{
        Vehicle v = new Bike();
        v.changeState(new BrokenVehicle());
        this.reparer.addVehicleToQueue(v);
        assertSame(v, this.reparer.getQueue().getLast());
    }

    @Test 
    public void addVehicleThrowExceptionIfNotBroken() {
        Vehicle v  = new Bike();
        assertThrows(NotBrokenException.class, () -> {this.reparer.addVehicleToQueue(v);});
    }

    @Test 
    public void repairDoNotDecrementWaitingIfEmptyQueue() {
        assertTrue(this.reparer.getQueue().isEmpty());
        int waitingBefore = Reparer.WAITING;
        assertTrue(waitingBefore > 0);
        this.reparer.repairVehicle();
        int waitingAfter = Reparer.WAITING;
        assertEquals(waitingAfter,waitingBefore);
    }

    @Test 
    public void repairDecrementWaitingIfNotToZeroAndDoNotRepair() {
        Vehicle v = new Bike();
        v.changeState(new BrokenVehicle());
        try {
            this.reparer.addVehicleToQueue(v);
        } catch (NotBrokenException e) {
            fail();
        }
        Vehicle firstVBefore = this.reparer.getQueue().getFirst();
        int waitingBefore = Reparer.WAITING;
        assertTrue(waitingBefore > 0);
        this.reparer.repairVehicle();
        Vehicle firstVAfter = this.reparer.getQueue().getFirst();
        int waitingAfter = Reparer.WAITING;
        assertSame(firstVAfter,firstVBefore);
        assertEquals(waitingBefore -1, waitingAfter);
    }

    @Test 
    public void repairVehicleIfWaitingAtZeroAndSetWaitingBackToInitial() {
        Vehicle v1 = new Bike();
        v1.changeState(new BrokenVehicle());
        Vehicle v2 = new Bike();
        v2.changeState(new BrokenVehicle());
        try {
            this.reparer.addVehicleToQueue(v1);
            this.reparer.addVehicleToQueue(v2);
        } catch (NotBrokenException e) {
            fail();
        }
        Vehicle firstVBefore = this.reparer.getQueue().getFirst();
        VehicleState stateBefore = firstVBefore.getState();
        Reparer.WAITING = 0;
        assertEquals(Reparer.WAITING,0);
        this.reparer.repairVehicle();
        Vehicle firstVAfter = this.reparer.getQueue().getFirst();
        VehicleState stateAfter = firstVBefore.getState();
        assertNotSame(firstVAfter,firstVBefore);
        assertTrue(stateBefore instanceof BrokenVehicle);
        assertTrue(stateAfter instanceof AvailableVehicle);
        assertEquals(Reparer.WAITING, Reparer.INITIAL_WAITING);
    }
}