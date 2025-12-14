package user.factory;

import factory.FactoryRegistry;
import user.StudentUser;
import user.User;

/**
 * Class for StudentUserFactory object
 */
public class StudentUserFactory implements UserFactory{
    /**
     * Build a StudentUserFactory object
     */
    public StudentUserFactory() {}

    /**
     * Add the factory to the global factoryList
     */
    static {
        FactoryRegistry.register(new StudentUserFactory());
    }

    /**
     * Create a StudentUser object with the given name
     * @param name - the user's name
     * @return a StudentUser object
     */
    public User createUser(String name) {
        return new StudentUser(name);
    }
}
