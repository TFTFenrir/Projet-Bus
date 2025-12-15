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
     * @throws VehicleStateException if the vehicle cannot be rented
     */
    public void rent(Vehicle vehicle) throws VehicleStateException;

    /**
     * deposit the given Vehicle
     * @param vehicle - the given Vehicle
     * @throws VehicleStateException if the vehicle cannot be deposited
     */
    public void deposit(Vehicle vehicle) throws VehicleStateException;

    /**
     * repair the given Vehicle
     * @param vehicle - the given Vehicle
     * @throws VehicleStateException if the vehicle cannot be repaired
     */
    public void repair(Vehicle vehicle) throws VehicleStateException;

    /**
     * steal the given Vehicle
     * @param vehicle - the given Vehicle
     * @throws VehicleStateException if the vehicle cannot be stolen
     */
    public void steal(Vehicle vehicle) throws VehicleStateException; 
}