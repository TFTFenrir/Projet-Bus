package control.redistribution;
import java.util.ArrayList;
import java.util.List;

import control.ControlCenter;
import station.Spot;
import station.Station;
import vehicle.factory.BikeFactory;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import exception.TakenSpotException;
import vehicle.state.AvailableVehicle;

public abstract class RedistributionStrategyTest {

    protected RedistributionStrategy redistributionStrategy;

    protected List<Station> stations;

    /** Replace ControlCenter.NB_VEHICLE */
    protected int nbVehicles;

    protected abstract RedistributionStrategy createRedistributionStrategy();

    @BeforeEach
    public void before() {
        this.redistributionStrategy = createRedistributionStrategy();
        this.stations = new ArrayList<>();
        this.nbVehicles = 0;
        for (int i = 0; i < 3; i++) {
            stations.add(new Station("("+i+")", 5));
            nbVehicles += 5;
        }
        BikeFactory factory = new BikeFactory();
        Station last = new Station("(3)", 5);
        nbVehicles+=5;
        for (int i = 0; i < 5; i++) {
            try {
                last.depositVehicle(factory.createVehicle());
            } catch (Exception e) {
                System.err.println("Error while init redistr tests");
            }
        }
        nbVehicles = nbVehicles /2;
        ControlCenter.NB_VEHICLE = nbVehicles;
        ControlCenter.FIRST_TIME = false;
        this.stations.add(last);
    }


    @Test
    public void numberOfOccupiedSpotsWithAvailableVehicleIsTheSameBeforeAndAfterRedistribution() {
        int numberOfOcSpotsBefore = 0;
        int numberOfOcSpotsAfter = 0;
        for (Station station : this.stations) {
            for (Spot spot : station.getSpots()) {
                numberOfOcSpotsBefore += (!spot.isFree() && spot.getVehicle().getState() instanceof AvailableVehicle)?1:0;
            }
        }
        this.redistributionStrategy.redistribution(this.stations);
        for (Station station : this.stations) {
            for (Spot spot : station.getSpots()) {
                numberOfOcSpotsAfter += (!spot.isFree() && spot.getVehicle().getState() instanceof AvailableVehicle)?1:0;
            }
        }
        assertEquals(numberOfOcSpotsBefore,numberOfOcSpotsAfter);
    }


    /**@Test
    public void numberOfOccupiedSpotsIsEqualToNBVEHICLEafterRedistribution() {
        int numberOfOcSpotsAfter = 0;
        this.redistributionStrategy.redistribution(this.stations);
        for (Station station : this.stations) {
            for (Spot spot : station.getSpots()) {
                numberOfOcSpotsAfter += (spot.isFree())?0:1;
            }
        }
        assertEquals(ControlCenter.NB_VEHICLE,numberOfOcSpotsAfter);
    }*/

}