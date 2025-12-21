package control.operator;

import control.ControlCenter;
import station.Station;
import station.Spot;
import vehicle.Vehicle;
import vehicle.state.BrokenVehicle;

import java.util.ArrayList;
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
    private List<Vehicle> vehiclesToRepair;

    /**
     * Build a repairer linked to the control center
     * @param controlCenter the control center
     */
    public Reparer(ControlCenter controlCenter) {
        this.controlCenter = controlCenter;
        this.vehiclesToRepair = new ArrayList<>();
    }

    /**
     * Inspect all stations and collect broken vehicles.
     * Vehicles are removed from their spot and stored for later repair.
     */
    public void act() {
        for (Station station : controlCenter.getStations()) {
            for (Spot spot : station.getSpots()) {
                if (!spot.isFree() && spot.getVehicle().getState() instanceof BrokenVehicle) {
                    try {
                        Vehicle v = spot.getVehicle();
                        vehiclesToRepair.add(v);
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
        vehiclesToRepair.get(0).repair();
        vehiclesToRepair.remove(0);
        } catch (Exception ignored) {} 
    }
}
