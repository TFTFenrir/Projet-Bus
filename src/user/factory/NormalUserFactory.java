package user.factory;

import factory.FactoryRegistry;
import user.User;

/**
 * Class for NormalUserFactory object
 */
public class NormalUserFactory implements UserFactory{
    /**
     * Build a NormalUserFactory object
     */
    public NormalUserFactory() {}

    /**
     * Add the factory to the global factoryList
     */
    static {
        FactoryRegistry.register(new NormalUserFactory());
    }

    /**
     * Create a User object with the given name
     * @param name - the user's name
     * @return a User object
     */
    public User createUser(String name) {
        return new User(name);
    }
}
