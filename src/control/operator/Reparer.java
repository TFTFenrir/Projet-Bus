package control.operator;

import control.ControlCenter;
import station.Station;
import station.Spot;
import vehicle.Vehicle;
import vehicle.state.BrokenVehicle;

import java.util.Map;
import java.util.HashMap;
import java.util.Random;
import java.util.List;

/**
 * Class representing a repair operator.
 * The repairer collects broken vehicles,
 * then repairs them and puts them back in their original spot.
 */
public class Reparer implements Operator {

    /** Control center used to inspect stations */
    private ControlCenter controlCenter;

    /** Vehicles to repair with their original spot */
    private Map<Vehicle,Integer> vehiclesToRepair;

    /** Minimum iteration for a Vehicle to be repaired */
    public final static int MIN_REP = 2;

    /** Maximum iteration for a Vehicle to be repaired */
    public final static int MAX_REP = 5;

    /**
     * Build a repairer linked to the control center
     * @param controlCenter the control center
     */
    public Reparer(ControlCenter controlCenter) {
        this.controlCenter = controlCenter;
        this.vehiclesToRepair = new HashMap<>();
    }

    /**
     * Get the Map of all Vehicle to Repair
     * @return the map  
     */
    public Map<Vehicle,Integer> getVehiclesToRepair(){
        return this.vehiclesToRepair;
    } 

    /**
     * Inspect all stations and collect broken vehicles.
     * Vehicles are removed from their spot and stored for later repair.
     */
    public void act() {
        Random random = new Random();
        for (Station station : controlCenter.getStations()) {
            for (Spot spot : station.getSpots()) {
                if (!spot.isFree() && spot.getVehicle().getState() instanceof BrokenVehicle) {
                    try {
                        Vehicle v = spot.getVehicle();
                        if (vehiclesToRepair.containsKey(v)){
                            continue;
                        } 
                        vehiclesToRepair.put(v,random.nextInt(MAX_REP - MIN_REP) + MIN_REP);
                    } catch (Exception ignored) {}
                }
            }
        }
        repair();
    }

    /**
     * Repair all collected vehicles and put them back in their original spot.
     */
    public void repair() {
        try{
            if (vehiclesToRepair.isEmpty()) {
                System.out.println("No vehicles to repair.");
                return;
            }
            for (Vehicle vehicle : List.copyOf(this.vehiclesToRepair.keySet())){
                int count = this.vehiclesToRepair.get(vehicle);
                this.vehiclesToRepair.remove(vehicle);
                if (count -1 == 0){
                    vehicle.repair();
                    continue;
                } 
                this.vehiclesToRepair.put(vehicle,count-1);
            } 
        } catch (Exception ignored) {} 
    }
}
