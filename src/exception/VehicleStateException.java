package exception;
/**
 * class for VehicleState Exception
 */
public abstract class VehicleStateException extends Exception {
    /**
     * Build a VehicleStateException object
     */
    public VehicleStateException() {
        super();
    }

    /**
     * Build a VehicleStateException object with the given message
     * @param message - the given message
     */
    public VehicleStateException(String message) {
        super(message);
    }
}