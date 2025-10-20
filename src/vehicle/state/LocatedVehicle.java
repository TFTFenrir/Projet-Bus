package vehicle.state;
import exception.LocatedVehicleException;
import vehicle.Vehicle;

/**
 * class for the LocatedVehicle State
 */
public class LocatedVehicle implements VehicleState {
    
    /**
     * rent the given Vehicle 
     * @param vehicle - the given Vehicle
     * @exception LocatedVehicleException - an already Located vehicle cannot be rent
     * @see VehicleState.rent()
     */  
    public void rent(Vehicle vehicle) throws LocatedVehicleException{
        throw new LocatedVehicleException("This vehicle is already located and cannot be rent !");
    }

    /**
     * deposit the given Vehicle
     * @param vehicle - the given Vehicle
     * @see VehicleState.deposit()
     */
    public void deposit(Vehicle vehicle){
        vehicle.changeState(new AvailableVehicle());
        /* Implémenter le code nécessaire pour casser le véhicule si l'attribut nbBeforeHs du vehicule est tombé à 0 */
    }

    /**
     * repair the given Vehicle
     * @param vehicle - the given Vehicle
     * @exception LocatedVehicleException - an already Located vehicle cannot be repaired
     * @see VehicleState.repair()
     */
    public void repair(Vehicle vehicle) throws LocatedVehicleException{
        throw new LocatedVehicleException("This vehicle is located and cannot be repaired !");
    }
}