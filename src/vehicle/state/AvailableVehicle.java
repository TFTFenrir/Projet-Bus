package vehicle.state;
import exception.AvailableVehicleException;
import vehicle.Vehicle;

/**
 * class for the AvailableVehicle State
 */

public class AvailableVehicle implements VehicleState {
    
    /**
     * rent the given Vehicle 
     * @param vehicle - the given Vehicle
     * @see VehicleState.rent()
     */  
    public void rent(Vehicle vehicle) {
        vehicle.changeState(new LocatedVehicle());
    }

    /**
     * deposit the given Vehicle
     * @param vehicle - the given Vehicle
     * @exception AvailableVehicleException - an Available vehicle cannot be deposit
     * @see VehicleState.deposit()
     */
    public void deposit(Vehicle vehicle) throws AvailableVehicleException{
        throw new AvailableVehicleException("This vehicle is available and can't be deposit !");
    }

    /**
     * repair the given Vehicle
     * @param vehicle - the given Vehicle
     * @exception AvailableVehicleException - an available vehicle cannot be repaired because it's not broken
     * @see VehicleState.repair()
     */
    public void repair(Vehicle vehicle) throws AvailableVehicleException{
        throw new AvailableVehicleException("This vehicle is available and doesn't need to be repaired !");
    }

    /**
     * steal the given Vehicle
     * @param vehicle - the given Vehicle
     * @see VehicleState.steal()
     */
    public void steal(Vehicle vehicle) {
        vehicle.changeState(new StolenVehicle());
    }
}