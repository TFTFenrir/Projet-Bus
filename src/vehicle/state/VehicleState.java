package vehicle.state;

/**
 * interface for VehicleState representing the State of a Vehicle
 */
public interface VehicleState {

    /**
     * rent the given Vehicle 
     * @param vehicle - the given Vehicle
     */
    public void rent(Vehicle vehicle);

    /**
     * deposit the given Vehicle
     * @param vehicle - the given Vehicle
     */
    public void deposit(Vehicle vehicle);

    /**
     * repair the given Vehicle
     * @param vehicle - the given Vehicle
     */
    public void repair(Vehicle vehicle);
}