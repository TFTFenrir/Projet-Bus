package vehicle.state;
import exception.BrokenVehicleException;
import vehicle.Vehicle;

/**
 * class for the BrokenVehicle State
 */
public class BrokenVehicle implements VehicleState {

    /**
     * Build a BrokenVehicle object. NEVER USED. Wrote only for doc
     */
    public BrokenVehicle() {}

    /**
     * rent the given Vehicle 
     * @param vehicle - the given Vehicle
     * @exception BrokenVehicleException - a broken vehicle cannot be rent
     * @see VehicleState#rent(Vehicle)
     */  
    public void rent(Vehicle vehicle) throws BrokenVehicleException{
        throw new BrokenVehicleException("This vehicle is broken and can't be rent !");
    }

    /**
     * deposit the given Vehicle
     * @param vehicle - the given Vehicle
     * @exception BrokenVehicleException - a broken vehicle cannot be deposit
     * @see VehicleState#deposit(Vehicle)
     */
    public void deposit(Vehicle vehicle) throws BrokenVehicleException{
        throw new BrokenVehicleException("This vehicle is broken and can't be deposit !");
    }

    /**
     * repair the given Vehicle
     * @param vehicle - the given Vehicle
     * @see VehicleState#repair(Vehicle)
     */
    public void repair(Vehicle vehicle){
        vehicle.changeState(new AvailableVehicle());
        vehicle.generateNbBeforeHs();
        System.out.println(vehicle  +" has been repaired !");
    }

    /**
     * steal the given Vehicle
     * @param vehicle - the given Vehicle
     * @exception BrokenVehicleException - a broken vehicle cannot be steal
     * @see VehicleState#steal(Vehicle)
     */
    public void steal(Vehicle vehicle) throws BrokenVehicleException{
        throw new BrokenVehicleException("This vehicle is broken and can't be steal !");
    }
}