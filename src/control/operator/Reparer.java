package control.operator;

import java.util.ArrayDeque;
import java.util.Deque;

import exception.NotBrokenException;
import exception.VehicleStateException;
import vehicle.Vehicle;
import vehicle.state.BrokenVehicle;

/** 
 * Singleton class for Reparer object
 */
public class Reparer {
    /** The single instance of Reparer */
    private static Reparer instance;
    /** The queue of needed reparation vehicles */
    private Deque<Vehicle> vehicles;
    /** Initial waiting time */
    public static int INITIAL_WAITING = 2;
    /** Waiting time for a vehicle to be repaired */
    public static int WAITING;
    

    /**
     * Build a Reparer object with an empty list
     */
    private Reparer() {
        this.vehicles = new ArrayDeque<>();
        WAITING = INITIAL_WAITING;
    }

    /**
     * Create an instance of Reparer if it does not exist, otherwise return the existing one
     * @return the single instance of Reparer
     */
    public static Reparer getInstance() {
        if (instance == null) {
            instance = new Reparer(); 
        }
        return instance;
    }

    /** 
     * Reset the Reparer instance, only used for tests !!
     */
    public static void reset() {
        instance = null;
    }

    /**
     * Get the queue of needed reparation vehicles
     * @return the queue
     */
    public Deque<Vehicle> getQueue() {
        return this.vehicles;
    }

    /**
     * Add a vehicle to the queue of needed reparation vehicles
     * @param vehicle - the vehicle we want to add
     * @exception NotBrokenException - if the vehicle we want to add isn't Broken
     */
    public void addVehicleToQueue(Vehicle vehicle) throws NotBrokenException {
        if (!(vehicle.getState() instanceof BrokenVehicle)) {
            throw new NotBrokenException("This vehicle isn't broken ! Canno't be add to the list");
        }
        this.vehicles.add(vehicle);
    }

    /** 
     * Repair the first Vehicle in the queue only if the waiting time is at 0
     * Otherwise decrement the waiting time
     */
    public void repairVehicle() {
        if (this.getQueue().isEmpty()) {
            return;
        }
        if (WAITING > 0) {
            WAITING--;
            return;
        } 
        try {
            Vehicle v = this.vehicles.remove();
            v.repair();
            WAITING = INITIAL_WAITING;
        } catch (VehicleStateException e) {
            System.err.println(e.getMessage());
        }
    }

}
