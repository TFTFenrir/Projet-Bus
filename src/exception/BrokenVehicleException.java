package exception;
/**
 * class for Broken Vehicle Exception
 */
public class BrokenVehicleException extends VehicleStateException {
    /**
     * Build a BrokenVehicleException object
     */
    public BrokenVehicleException() {
        super();
    }

    /**
     * Build a BrokenVehicleException object with the given message
     * @param message - the given message
     */
    public BrokenVehicleException(String message) {
        super(message);
    }
}