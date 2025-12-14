package exception;

/**
 * Class for EmptyStationException objects
 */
public class EmptyStationException extends Exception {
    /**
     * Build an EmptyStationException object
     */
    public EmptyStationException() {
        super();
    }

    /**
     * Build an EmptyStationException object with the given message
     * @param message - the given message
     */
    public EmptyStationException(String message) {
        super(message);
    }
}
