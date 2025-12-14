package user.factory;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public abstract class UserFactoryTest {
    protected UserFactory userFactory;
    protected abstract UserFactory createFactory();
    protected String name = "All Might";

    @BeforeEach
    public void before() {
        this.userFactory = this.createFactory();
    }

    @Test
    public void factoryObjectIsNotNull() {
        assertNotNull(this.userFactory);
        assertNotNull(this.userFactory.createUser(this.name));
    }
}
