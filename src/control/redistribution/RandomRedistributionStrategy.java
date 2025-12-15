package control.redistribution;
import java.util.List;
import station.Station;
import java.util.Random;
import vehicle.Vehicle;
import exception.TakenSpotException;

/**
 * class for Random Redistribution Strategy
 */
public class RandomRedistributionStrategy extends RedistributionStrategy {

    /**
     * Build a RandomRedistributionStrategy object
     */
    public RandomRedistributionStrategy() {
        super();
    }

    /**
     * execute the random redistribution strategy
     * @param stations - the list of stations
     */
    @Override
    public void redistribution(List<Station> stations) {
        List<Vehicle> vehicles = this.getVehiclesList(stations);
        Random random = new Random();
        Station actual;
        try {
            while (!vehicles.isEmpty()) {
                actual = stations.get(random.nextInt(stations.size()));
                if (actual.hasFreeSpot()) {
                    actual.depositVehicle(vehicles.remove(0));
                }
            }
        } catch (Exception e) {
            System.err.println("Error while redistributing Vehicles !");
        }
    }
}