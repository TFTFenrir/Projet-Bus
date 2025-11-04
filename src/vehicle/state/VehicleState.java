package vehicle.state;
import vehicle.Vehicle;
import exception.VehicleStateException;

/**
 * interface for VehicleState representing the State of a Vehicle
 */
public interface VehicleState {

    /**
     * rent the given Vehicle 
     * @param vehicle - the given Vehicle
     */
    public void rent(Vehicle vehicle) throws VehicleStateException;

    /**
     * deposit the given Vehicle
     * @param vehicle - the given Vehicle
     */
    public void deposit(Vehicle vehicle) throws VehicleStateException;

    /**
     * repair the given Vehicle
     * @param vehicle - the given Vehicle
     */
    public void repair(Vehicle vehicle) throws VehicleStateException;

    /**
     * steal the given Vehicle
     * @param vehicle - the given Vehicle
     */
    public void steal(Vehicle vehicle) throws VehicleStateException; 
}