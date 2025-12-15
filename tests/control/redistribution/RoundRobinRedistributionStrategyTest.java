package control.redistribution;
import java.util.List;

import control.ControlCenter;
import station.Spot;
import station.Station;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import vehicle.state.AvailableVehicle;

public class RoundRobinRedistributionStrategyTest extends RedistributionStrategyTest {

    @Override
    protected RedistributionStrategy createRedistributionStrategy() {
        return new RoundRobinRedistributionStrategy();
    }

    @Test 
    public void redistributionIsBalanced() {
        this.redistributionStrategy.redistribution(this.stations);
        int equilibre = 0;
        for (Spot spot : this.stations.getFirst().getSpots()) {
            equilibre+=(!spot.isFree() && spot.getVehicle().getState() instanceof AvailableVehicle)?1:0;
        };
        boolean areBalanced = true;
        int count;
        for (Station station : this.stations) {
            count = 0;
            for (Spot spot : station.getSpots()) {
                count +=(!spot.isFree() && spot.getVehicle().getState() instanceof AvailableVehicle)?1:0;
            }
            areBalanced = areBalanced && (count == equilibre || count == (equilibre + 1) || count == (equilibre-1));
        }
        assertTrue(areBalanced);
    }

}