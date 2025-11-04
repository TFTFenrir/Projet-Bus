package exception;
/**
 * class for TakenSpot Exception 
 */
public class TakenSpotException extends Exception {
    /**
     * Build a TakenSpotException object
     */
    public TakenSpotException() {
        super();
    }

    /**
     * Build a TakenSpotException object with the given message
     * @param message - the given message
     */
    public TakenSpotException(String message) {
        super(message);
    }
}