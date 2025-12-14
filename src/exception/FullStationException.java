package exception;

/**
 * Class for FullStationException objects
 */
public class FullStationException extends Exception {
    /**
     * Build a FullStationException object
     */
    public FullStationException(){
        super();
    }

    /**
     * Build a FullStationException object with the given message
     * @param message - the given message
     */
    public FullStationException(String message) {
        super(message);
    }
}
