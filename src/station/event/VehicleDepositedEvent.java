package station.event;
import java.util.EventObject;
import station.Station;
import vehicle.Vehicle;

/**
 * Class for VehicleDepositedEvent object
 */
public class VehicleDepositedEvent extends EventObject {
    /** The Deposited vehicle */
    private Vehicle vehicle;
    
    /**
     * Build a VehicleDepositedEvent object with the given Station source
     * @param source - the station source
     * @param vehicle - the deposited vehicle
     */
    public VehicleDepositedEvent(Station source,Vehicle vehicle) {
        super(source);
        this.vehicle = vehicle;
    }

    /**
     * get the deposited vehicle
     * @return the deposited vehicle
     */
    public Vehicle getDepositedVehicle() {
        return this.vehicle;
    }
}