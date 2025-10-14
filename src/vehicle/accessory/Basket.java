package vehicule.accessory;

/**
 * Class for Basket object
 */
public class Basket implements Accessory {

    /** The price for a basket that will be added to the total price of a vehicule */
    private int price;

    /** Build a Basket object */
    public Basket() {
        this.price = 2;
    }

    /** 
     * Get the price of the Basket
     * @see Accessory.getPrice()
     */
    public int getPrice() {
        return this.price;
    }
}