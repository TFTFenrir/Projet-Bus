package control.redistribution;
import java.util.ArrayList;
import java.util.List;

import exception.FreeSpotException;
import station.Spot;
import station.Station;
import vehicle.Vehicle;
import vehicle.state.AvailableVehicle;

/**
 * Abstract class for Redistribution Strategy object
 */
public abstract class RedistributionStrategy {
    
    /**
     * Get the vehicle list from all the stations
     * @param stations - the list of stations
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
        return vehicles;
    }

    /**
     * execute the redistribution strategy
     * @param stations - the list of stations
     */
    public abstract void redistribution(List<Station> stations);
}