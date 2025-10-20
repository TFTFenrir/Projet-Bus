package exception;
/**
 * class for Stolen Vehicle Exception
 */
public class StolenVehicleException extends VehicleStateException {
    /**
     * Build a StolenVehicleException object
     */
    public StolenVehicleException() {
        super();
    }

    /**
     * Build a StolenVehicleException object with the given message
     * @param message - the given message
     */
    public StolenVehicleException(String message) {
        super(message);
    }
}