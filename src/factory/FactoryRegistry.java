package factory;

import user.factory.UserFactory;
import vehicle.accessory.factory.AccessoryFactory;
import vehicle.factory.VehicleFactory;

import java.util.ArrayList;
import java.util.List;

/**
 * A registry for all Vehicle Factory
 */
public class FactoryRegistry {
    /** List of all Vehicle Factories */
    private static final List<VehicleFactory> vehicleFactories = new ArrayList<>();
    /** List of all User Factories */
    private static final List<UserFactory> userFactories = new ArrayList<>();
    /** List of all Accessory Factories */
    private static final List<AccessoryFactory> accessoryFactories = new ArrayList<>();

    /**
     * Build a FactoryRegistry object. NEVER USED. Wrote only for doc
     */
    public FactoryRegistry() {}

    /**
     * Register a new Vehicle Factory to the list
     * @param factory - the factory we want to register
     */
    public static void register(VehicleFactory factory) {
        vehicleFactories.add(factory);
    }

    /**
     * Register a new User Factory to the list
     * @param factory - the factory we want to register
     */
    public static void register(UserFactory factory) {
        userFactories.add(factory);
    }

    /**
     * Register a new Accessory Factory to the list
     * @param factory - the factory we want to register
     */
    public static void register(AccessoryFactory factory) {
        accessoryFactories.add(factory);
    }

    /**
     * Get the registered Vehicle factories list
     * @return the list
     */
    public static List<VehicleFactory> getVehicleFactories() {
        return List.copyOf(vehicleFactories);
    }

    /**
     * Get the registered User factories list
     * @return the list
     */
    public static List<UserFactory> getUserFactories() {
        return List.copyOf(userFactories);
    }

    /**
     * Get the registered Accessory factories list
     * @return the list
     */
    public static List<AccessoryFactory> getAccessoryFactories() {
        return List.copyOf(accessoryFactories);
    }
}
