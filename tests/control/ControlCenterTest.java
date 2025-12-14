package control;

import control.redistribution.*;
import station.Station;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class ControlCenterTest {

    private ControlCenter controlCenter;
    private RedistribMock strat;
    private final int NBSTATION = 5;

    @BeforeEach
    public void before() {
        ControlCenter.reset();
        this.controlCenter = ControlCenter.getInstance(NBSTATION);
        this.strat = new RedistribMock();
        RedistribMock.REDISTRIB_COUNT = 0;
    }

    @Test
    public void getInstanceReturnTheSameObject() {
        ControlCenter anotherControlCenter = ControlCenter.getInstance(4);
        assertSame(this.controlCenter, anotherControlCenter);
    }

    @Test 
    public void numberOfStationsIsCorrect() {
        assertEquals(this.controlCenter.getStations().size(), NBSTATION);
    }

    @Test 
    public void redistrStrategyIsNullAtCreation() {
        assertNull(this.controlCenter.getRedistributionStrategy());
    }

    @Test
    public void setRedistrStrategyIsCorrect() {
        RedistributionStrategy stratBefore = this.controlCenter.getRedistributionStrategy();
        this.controlCenter.setRedistributionStrategy(new RandomRedistributionStrategy());
        RedistributionStrategy stratAfter = this.controlCenter.getRedistributionStrategy();
        assertNotSame(stratBefore, stratAfter);
    }

    @Test
    public void redistributionCallTheRedistribStrategyMethod() {
        this.controlCenter.setRedistributionStrategy(this.strat);
        int countBefore = RedistribMock.REDISTRIB_COUNT;
        this.controlCenter.redistribution();
        int countAfter = RedistribMock.REDISTRIB_COUNT;
        assertEquals(countAfter,countBefore + 1);
    }

    @Test
    public void nbVehicleIsCorrectAtCreation() {
        int nb = 0;
        for (Station station : this.controlCenter.getStations()) {
            nb += station.getSpots().size();
        }
        assertEquals(nb/2, ControlCenter.NB_VEHICLE);
    }
    

}