package user;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import vehicle.*;
import exception.VehicleStateException;
import exception.NotEnoughMoneyException;

public abstract class UserTest {

    protected User user;

    protected double money;

    protected double reduction;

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
    public void setMoneyIsCorrect() {
        double moneyBefore = this.user.getMoney();
        double added = 55;
        this.user.setMoney(moneyBefore+added);
        double moneyAfter = this.user.getMoney();
        assertEquals(moneyAfter,moneyBefore+added);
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
    public void rentAVehicleIsOkayIfEnoughMoney() throws NotEnoughMoneyException{
        double moneyBefore = this.user.getMoney();
        int nbBefore = this.user.getNbRented();
        Vehicle bike = new Bike();
        double paiedPrice = bike.getPrice() - (bike.getPrice() * this.reduction);
        this.user.rentAVehicle(bike);
        double moneyAfter = this.user.getMoney();
        int nbAfter = this.user.getNbRented();
        assertEquals(moneyAfter, moneyBefore - paiedPrice);
        assertEquals(nbAfter, nbBefore + 1);
    }

    @Test 
    public void rentAVehicleThrowExceptionIfNotEnoughMoney() {
        Vehicle bike = new Bike();
        int bikePrice = bike.getPrice();
        this.user.setMoney(bikePrice - 5);
        double moneyBefore = this.user.getMoney();
        int nbBefore = this.user.getNbRented();
        assertThrows(NotEnoughMoneyException.class, () -> {this.user.rentAVehicle(bike);});
        double moneyAfter = this.user.getMoney();
        int nbAfter = this.user.getNbRented();
        assertEquals(moneyAfter,moneyBefore);
        assertEquals(nbAfter,nbBefore);
    }


}