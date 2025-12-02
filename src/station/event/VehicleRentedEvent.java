package station.event;
import java.util.EventObject;
import station.Station;
import vehicle.Vehicle;
import user.User;

/**
 * Class for VehicleRentedEvent object
 */
public class VehicleRentedEvent extends EventObject {
    /** The rented vehicle */
    private Vehicle vehicle;
    /** The user who rent */
    private User user;

    /**
     * Build a VehicleRentedEvent object with the given Station source
     * @param source - the station source
     * @param vehicle - the rented vehicle
     * @param user - the user who rent
     */
    public VehicleRentedEvent(Station source, Vehicle vehicle, User user) {
        super(source);
        this.vehicle = vehicle;
        this.user = user;
    }

    /**
     * Get the rented vehicle
     * @return the rented vehicle
     */
    public Vehicle getRentedVehicle() {
        return this.vehicle;
    }

    /**
     * Get the user who rent
     * @return the user who rent
     */
    public User getUserRent() {
        return this.user;
    }
}