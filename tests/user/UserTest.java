package user;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public abstract class UserTest {

    protected User user;

    protected float money;

    protected float reduction;

    protected abstract User createUser();

    @BeforeEach
    public void before() {
        this.money = 0;
        this.reduction = 0;
        this.user = createUser();
    }

    @Test 
    public void getMoneyIsOkay() {
        assertEquals(this.user.getMoney(), this.money);
    }

    @Test
    public void getNbRentedIs0AtCreation() {
        assertEquals(0,this.user.getNbRented());
    }

    @Test
    public void setNbRentedIsCorrect() {
        int nbBefore = this.user.getNbRented();
        int added = 5;
        this.user.setNbRented(nbBefore + added);
        int nbAfter = this.user.getNbRented();
        assertEquals(nbAfter, nbBefore + added);
    }

    @Test 
    public void rentAVehicleIsOkayIfEnoughMoney() {
        float moneyBefore = this.user.getMoney();
        int nbBefore = this.user.getNbRented();
        Vehicle bike = new Bike();
        float paiedPrice = bike.getPrice() - (bike.getPrice() * this.reduction);
        this.user.rentAVehicle(bike);
        float moneyAfter = this.user.getMoney();
        int nbAfter = this.user.getNbRented();
        assertEquals(moneyAfter, moneyBefore - paiedPrice);
        assertEquals(nbAfter, nbBefore + 1)
    }


}