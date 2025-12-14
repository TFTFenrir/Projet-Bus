package control.redistribution;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import control.ControlCenter;
import exception.FreeSpotException;
import factory.FactoryRegistry;
import factory.VehicleBuilder;
import station.Spot;
import station.Station;
import vehicle.Vehicle;
import vehicle.factory.VehicleFactory;
import vehicle.state.AvailableVehicle;

/**
 * Abstract class for Redistribution Strategy object
 */
public abstract class RedistributionStrategy {

    /**
     * Build a RedistributionStrategy object. NEVER USED. Wrote only for doc
     */
    public RedistributionStrategy() {}

    /**
     * Get the vehicle list from all the stations
     * @param stations - the list of stations
     * @return the vehicles list
     */
    protected List<Vehicle> getVehiclesList(List<Station> stations) {
        List<Vehicle> vehicles = new ArrayList<>();
        for (Station station : stations) {
            for (Spot spot : station.getSpots()) {
                try {
                    if (!spot.isFree() && (spot.getVehicle().getState() instanceof AvailableVehicle)) {
                        vehicles.add(spot.remove());
                    }
                } catch (FreeSpotException e) {
                    System.err.println("Error while getting the vehicles list !");
                }
            }
        }
        if (vehicles.size() < ControlCenter.NB_VEHICLE) {
            int size = vehicles.size();
            List<VehicleFactory> factories = FactoryRegistry.getVehicleFactories();
            Random random = new Random();
            VehicleFactory factory;
            VehicleBuilder builder = new VehicleBuilder();
            for (int i = 0; i < (ControlCenter.NB_VEHICLE - size); i++) {
                factory = factories.get(random.nextInt(factories.size()));
                builder.setBaseVehicle(factory.createVehicle());
                vehicles.add(builder.buildRandom());
            }
        }
        return vehicles;
    }

    /**
     * execute the redistribution strategy
     * @param stations - the list of stations
     */
    public abstract void redistribution(List<Station> stations);
}