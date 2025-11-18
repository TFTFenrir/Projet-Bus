package control.redistribution;
import java.util.List;
import station.Station;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class RandomRedistributionStrategyTest extends RedistributionStrategyTest {

    @Override
    protected RedistributionStrategy createRedistributionStrategy() {
        return new RandomRedistributionStrategy();
    }

}