package vehicle.state;
import exception.StolenVehicleException;
import vehicle.Vehicle;

/**
 * class for the StolenVehicle State
 */
public class StolenVehicle implements VehicleState {
    
    /**
     * rent the given Vehicle 
     * @param vehicle - the given Vehicle
     * @exception StolenVehicleException - a stolen vehicle cannot be rend
     * @see VehicleState.rent()
     */  
    public void rent(Vehicle vehicle) throws StolenVehicleException{
        throw new StolenVehicleException("This vehicle is  Stolen and cannot be rent !");
    }

    /**
     * deposit the given Vehicle
     * @param vehicle - the given Vehicle
     * @exception StolenVehicleException - a stolen vehicle cannot be deposit
     * @see VehicleState.deposit()
     */
    public void deposit(Vehicle vehicle) throws StolenVehicleException{
        throw new StolenVehicleException("This vehicle is Stolen and cannot be deposit !");
    }

    /**
     * repair the given Vehicle
     * @param vehicle - the given Vehicle
     * @exception StolenVehicleException - a stolen vehicle cannot be repaired
     * @see VehicleState.repair()
     */
    public void repair(Vehicle vehicle) throws StolenVehicleException{
        throw new StolenVehicleException("This vehicle is Stolen and cannot be repaired !");
    }

    /**
     * steal the given Vehicle
     * @param vehicle - the given Vehicle
     * @exception StolenVehicleException - a stolen vehicle cannot be steal
     * @see VehicleState.steal()
     */
    public void steal(Vehicle vehicle) throws StolenVehicleException{
        throw new StolenVehicleException("This vehicle is already stolen and can't be steal !");
    }
}