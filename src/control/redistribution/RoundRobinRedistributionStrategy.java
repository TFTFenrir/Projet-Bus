package control.redistribution;

import java.util.List;
import exception.TakenSpotException;
import station.Spot;
import station.Station;
import vehicle.Vehicle; 
/**
 * class for Round Robin Redistribution Strategy
 */
public class RoundRobinRedistributionStrategy extends RedistributionStrategy {

    /**
     * Build a RoundRobinRedistributionStrategy object.
     */
    public RoundRobinRedistributionStrategy() {
        super();
    }

    /**
     * execute the round robin redistribution strategy
     * @param stations - the list of stations
     */
    @Override
    public void redistribution(List<Station> stations) {
        System.out.println("--- Starting Redistribution ---");
        List<Vehicle> vehicles = this.getVehiclesList(stations);
        int index = 0;
        try {
            while (!vehicles.isEmpty()) {
                Station actual = stations.get(index);
                if (actual.hasFreeSpot()) {
                    Vehicle vehicle = vehicles.remove(0);
                    for (Spot spot : actual.getSpots()) {
                        if (spot.isFree()) {
                            spot.add(vehicle);
                            System.out.println("<" + this + "> -- " + vehicle + " has been placed in Station[" + actual.getId() + "] !");
                            break;
                        }
                    }
                }
                index = (index == stations.size() - 1)?0:index+1;
            }
        } catch (Exception e) {
            System.err.println("Error while redistributing Vehicles !");
        }
        System.out.println("--- End of Redistribution ---");
    }

    /**
     * Get a string representation for the strategy
     * @return a String representation
     */
    public String toString(){
        return "RoundRobinRedistribution";
    }
}