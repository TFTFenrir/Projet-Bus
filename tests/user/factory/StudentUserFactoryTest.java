package user.factory;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import user.StudentUser;

public class StudentUserFactoryTest extends UserFactoryTest {

    public UserFactory createFactory() {
        return new StudentUserFactory();
    }

    @Test
    public void userCreatedByFactoryIsAStudentUser() {
        assertTrue(this.userFactory.createUser(this.name) instanceof StudentUser);
    }
}