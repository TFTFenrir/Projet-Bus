package exception;
/**
 * class for FreeSpot Exception 
 */
public class FreeSpotException extends Exception {
    /**
     * Build a FreeSpotException object
     */
    public FreeSpotException() {
        super();
    }

    /**
     * Build a FreeSpotException object with the given message
     * @param message - the given message
     */
    public FreeSpotException(String message) {
        super(message);
    }
}