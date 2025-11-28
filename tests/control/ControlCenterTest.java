package control;

import control.redistribution.*;
import station.Station;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class ControlCenterTest {

    private ControlCenter controlCenter;
    private final int NBSTATION = 5;

    @BeforeEach
    public void before() {
        ControlCenter.reset();
        this.controlCenter = ControlCenter.getInstance(NBSTATION);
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
    

}