package control.redistribution;
import java.util.List;

import station.Spot;
import station.Station;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class RoundRobinRedistributionStrategyTest extends RedistributionStrategyTest {

    @Override
    protected RedistributionStrategy createRedistributionStrategy() {
        return new RoundRobinRedistributionStrategy();
    }

    @Test 
    public void redistributionIsBalanced() {
        int bikeNumber = 0;
        for (Station station : this.stations) {
            for (Spot spot : station.getSpots()) {
                bikeNumber += (spot.isFree())?0:1;
            }
        }
        int equilibre = bikeNumber/ this.stations.size();
        this.redistributionStrategy.redistribution(this.stations);
        boolean areBalanced = true;
        int count;
        for (Station station : this.stations) {
            count = 0;
            for (Spot spot : station.getSpots()) {
                count += (spot.isFree())?0:1;
            }
            areBalanced = areBalanced && (count == equilibre || count == (equilibre + 1));
        }
        assertTrue(areBalanced);
    }

}