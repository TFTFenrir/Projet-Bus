package vehicule.accessory;

/**
 * class for the decorator LampVehicule object
 */
public class LampVehicule extends Vehicule {
    /** The vehicule we want to add a lamp */
    private Vehicule base;

    /** The lamp's price*/
    public static int LAMP_PRICE = 3;

    /**
     * Decore the given vehicule with a lamp
     * @param base - the vehicule we want to decorate with the lamp
     */
    public LampVehicule(Vehicule base) {
        super();
        this.base = base;
    }

    /**
     * Get the price of the vehicule + the price of the lamp
     * @return the price of the vehicule + the price of the lamp
     * @see Vehicule.getPrice()
     */
    @Override
    public int getPrice() {
        return this.base.getPrice() + LampVehicule.LAMP_PRICE;
    }
}