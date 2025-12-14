package factory;

/**
 * Class for the FactoryLoading
 */
public class FactoryLoader {
    /**
     * Build a FactoryLoader object. NEVER USED. Wrote only for doc
     */
    public FactoryLoader(){}

    /**
     * Load all of the projects Factory
     */
    public static void loadFactories() {
        FactoryLoader.loadVehicleFactories();
        FactoryLoader.loadUserFactories();
        FactoryLoader.loadAccessoryFactories();
    }

    /**
     * Load all of the Vehicle Factories
     */
    public static void loadVehicleFactories() {
        try {
            Class.forName("vehicle.factory.BikeFactory");
            // ADD futures vehicle factory types HERE...
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    /**
     * Load all of the User Factories
     */
    public static void loadUserFactories() {
        try {
            Class.forName("user.factory.NormalUserFactory");
            Class.forName("user.factory.StudentUserFactory");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    /**
     * Load all of the Accessory Factories
     */
    public static void loadAccessoryFactories() {
        try {
            Class.forName("vehicle.accessory.factory.BasketVehicleFactory");
            Class.forName("vehicle.accessory.factory.LampVehicleFactory");
            // ADD futures accessory factory types HERE...
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
