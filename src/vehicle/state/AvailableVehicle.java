package vehicle.state;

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
     * @see VehicleState.deposit()
     */
    public void deposit(Vehicle vehicle){
        throw new NotRentedVehicleException();
    }

    /**
     * repair the given Vehicle
     * @param vehicle - the given Vehicle
     */
    public void repair(Vehicle vehicle){
        
    }
}