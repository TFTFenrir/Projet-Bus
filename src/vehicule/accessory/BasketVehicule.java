package vehicule.accessory;

/**
 * class for the decorator BasketVehicule object
 */
public class BasketVehicule extends Vehicule {
    /** The vehicule we want to add a basket */
    private Vehicule base;

    /** The basket's price */
    public static int BASKET_PRICE = 5;

    /**
     * Decore the given vehicule with a Basket
     * @param base - the vehicule we want to decorate with the basket
     */
    public BasketVehicule(Vehicule base) {
        super();
        this.base = base;
    }

    /**
     * Get the price of the vehicule + the price of the basket
     * @return the price of the vehicule + the price of the basket
     * @see Vehicule.getPrice()
     */
    @Override
    public int getPrice() {
        return this.base.getPrice() + BasketVehicule.BASKET_PRICE;
    }

}