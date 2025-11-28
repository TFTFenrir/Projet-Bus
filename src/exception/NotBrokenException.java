package exception;
/**
 * class for Not Broken Exception
 */
public class NotBrokenException extends VehicleStateException {
    /**
     * Build a NotBrokenException object
     */
    public NotBrokenException() {
        super();
    }

    /**
     * Build a NotBrokenException object with the given message
     * @param message - the given message
     */
    public NotBrokenException(String message) {
        super(message);
    }
}