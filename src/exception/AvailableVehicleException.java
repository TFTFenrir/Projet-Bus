package exception;
/**
 * class for Available Vehicle Exception
 */
public class AvailableVehicleException extends VehicleStateException {
    /**
     * Build a AvailableVehicleException object
     */
    public AvailableVehicleException() {
        super();
    }

    /**
     * Build a AvailableVehicleException object with the given message
     * @param message - the given message
     */
    public AvailableVehicleException(String message) {
        super(message);
    }
}