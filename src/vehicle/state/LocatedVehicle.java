package vehicle.state;
import exception.LocatedVehicleException;
import vehicle.Vehicle;

/**
 * class for the LocatedVehicle State
 */
public class LocatedVehicle implements VehicleState {

    /**
     * Build a LocatedVehicle object. NEVER USED. Wrote only for doc
     */
    public LocatedVehicle() {}

    /**
     * rent the given Vehicle 
     * @param vehicle - the given Vehicle
     * @exception LocatedVehicleException - an already Located vehicle cannot be rent
     * @see VehicleState#rent(Vehicle)
     */  
    public void rent(Vehicle vehicle) throws LocatedVehicleException{
        throw new LocatedVehicleException("This vehicle is already located and cannot be rent !");
    }

    /**
     * deposit the given Vehicle
     * @param vehicle - the given Vehicle
     * @see VehicleState#deposit(Vehicle)
     */
    public void deposit(Vehicle vehicle){
        int nbBeforeHs = vehicle.getNbBeforeHs();
        int newNbBeforeHs = nbBeforeHs - 1;
        vehicle.setNbBeforeHs(newNbBeforeHs);
        if (newNbBeforeHs != 0) {
            vehicle.changeState(new AvailableVehicle());
        } else {
            vehicle.changeState(new BrokenVehicle());
            System.out.println(vehicle + " is now Broken...");
        }
    }

    /**
     * repair the given Vehicle
     * @param vehicle - the given Vehicle
     * @exception LocatedVehicleException - an already Located vehicle cannot be repaired
     * @see VehicleState#repair(Vehicle)
     */
    public void repair(Vehicle vehicle) throws LocatedVehicleException{
        throw new LocatedVehicleException("This vehicle is located and cannot be repaired !");
    }

    /**
     * steal the given Vehicle
     * @param vehicle - the given Vehicle
     * @exception LocatedVehicleException - a located vehicle cannot be steal
     * @see VehicleState#steal(Vehicle)
     */
    public void steal(Vehicle vehicle) throws LocatedVehicleException{
        throw new LocatedVehicleException("This vehicle is located and can't be steal !");
    }
}