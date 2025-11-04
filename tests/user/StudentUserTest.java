package user;

public class StudentUserTest extends UserTest {

    protected User createUser() {
        StudentUser user = new StudentUser("All Might");
        this.money = StudentUser.STUDENTUSER_BASEMONEY;
        this.reduction = StudentUser.STUDENTUSER_REDUCTION;
        return user;
    }
}