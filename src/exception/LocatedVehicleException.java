package exception;
/**
 * class for Located Vehicle Exception
 */
public class LocatedVehicleException extends VehicleStateException {
    /**
     * Build a LocatedVehicleException object
     */
    public LocatedVehicleException() {
        super();
    }

    /**
     * Build a LocatedVehicleException object with the given message
     * @param message - the given message
     */
    public LocatedVehicleException(String message) {
        super(message);
    }
}