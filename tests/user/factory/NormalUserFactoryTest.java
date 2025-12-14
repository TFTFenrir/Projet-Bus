package user.factory;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import user.User;

public class NormalUserFactoryTest extends UserFactoryTest {

    public UserFactory createFactory() {
        return new NormalUserFactory();
    }

    @Test
    public void userCreatedByFactoryIsAUser() {
        assertTrue(this.userFactory.createUser(this.name) instanceof User);
    }
}
