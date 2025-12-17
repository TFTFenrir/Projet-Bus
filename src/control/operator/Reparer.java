package control.operator;

import control.ControlCenter;
import station.Station;
import station.Spot;
import vehicle.Vehicle;
import vehicle.state.BrokenVehicle;

import java.util.HashMap;
import java.util.Map;

/**
 * Class representing a repair operator.
 * The repairer collects broken vehicles,
 * then repairs them and puts them back in their original spot.
 */
public class Reparer implements Operator {

    /** Control center used to inspect stations */
    private ControlCenter controlCenter;

    /** Vehicles to repair with their original spot */
    private Map<Vehicle, Spot> vehiclesToRepair;

    /**
     * Build a repairer linked to the control center
     * @param controlCenter the control center
     */
    public Reparer(ControlCenter controlCenter) {
        this.controlCenter = controlCenter;
        this.vehiclesToRepair = new HashMap<>();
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
                        Vehicle v = spot.remove();
                        vehiclesToRepair.put(v, spot);
                    } catch (Exception ignored) {}
                }
            }
        }
    }

    /**
     * Repair all collected vehicles and put them back in their original spot.
     */
    public void repair() {
        for (Map.Entry<Vehicle, Spot> entry : vehiclesToRepair.entrySet()) {
            try {
                Vehicle vehicle = entry.getKey();
                Spot spot = entry.getValue();
                vehicle.repair();
                spot.park(vehicle);
            } catch (Exception ignored) {}
        }
        vehiclesToRepair.clear();
    }
}
