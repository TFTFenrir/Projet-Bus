package user.factory;

import user.User;

/**
 * Interface for UserFactoryObjects
 */
public interface UserFactory {
    /**
     * Create a User object with the given name
     * @param name - the given name
     * @return the User object
     */
    public User createUser(String name);
}
