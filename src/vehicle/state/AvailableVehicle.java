package vehicle.state;
import exception.AvailableVehicleException;
import vehicle.Vehicle;

/**
 * class for the AvailableVehicle State
 */
public class AvailableVehicle implements VehicleState {

    /**
     * Build a AvailableVehicle object. NEVER USED. Wrote only for doc
     */
    public AvailableVehicle() {}

    /**
     * rent the given Vehicle 
     * @param vehicle - the given Vehicle
     * @see VehicleState#rent(Vehicle)
     */  
    public void rent(Vehicle vehicle) {
        vehicle.changeState(new LocatedVehicle());
    }

    /**
     * deposit the given Vehicle
     * @param vehicle - the given Vehicle
     * @exception AvailableVehicleException - an Available vehicle cannot be deposited
     * @see VehicleState#deposit(Vehicle)
     */
    public void deposit(Vehicle vehicle) throws AvailableVehicleException{
        throw new AvailableVehicleException("This vehicle is available and can't be deposit !");
    }

    /**
     * repair the given Vehicle
     * @param vehicle - the given Vehicle
     * @exception AvailableVehicleException - an available vehicle cannot be repaired because it's not broken
     * @see VehicleState#repair(Vehicle)
     */
    public void repair(Vehicle vehicle) throws AvailableVehicleException{
        throw new AvailableVehicleException("This vehicle is available and doesn't need to be repaired !");
    }

    /**
     * steal the given Vehicle
     * @param vehicle - the given Vehicle
     * @see VehicleState#steal(Vehicle)
     */
    public void steal(Vehicle vehicle) {
        vehicle.changeState(new StolenVehicle());
    }
}