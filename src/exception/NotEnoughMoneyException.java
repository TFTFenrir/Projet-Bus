package exception;
/**
 * class for NotEnoughMoney Exception
 */
public class NotEnoughMoneyException extends VehicleStateException {
    /**
     * Build a NotEnoughMoneyException object
     */
    public NotEnoughMoneyException() {
        super();
    }

    /**
     * Build a NotEnoughMoneyException object with the given message
     * @param message - the given message
     */
    public NotEnoughMoneyException(String message) {
        super(message);
    }
}