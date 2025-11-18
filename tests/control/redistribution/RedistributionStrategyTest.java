package control.redistribution;
import java.util.List;
import station.Station;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public abstract class RedistributionStrategyTest {

    protected RedistributionStrategy redistributionStrategy;

    protected abstract RedistributionStrategy createRedistributionStrategy();

    @BeforeEach
    public void before() {
        this.redistributionStrategy = createRedistributionStrategy();
    }

}