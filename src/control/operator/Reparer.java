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
 * repairs them, and puts them back in their station.
 */
public class Reparer implements Operator{

    private ControlCenter controlCenter;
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
     * Inspect all stations and repair broken vehicles.
     */
    public void act() {
        for (Station station : controlCenter.getStations()) {
            for (Spot spot : station.getSpots()) {
                if (!spot.isFree() && spot.getVehicle().getState() instanceof BrokenVehicle) {
                    repairVehicle(station, spot);
                }
            }
        }
    }

    /**
     * Repair a broken vehicle from a spot and put it back
     * @param station the station
     * @param spot the spot containing the broken vehicle
     */
    private void repairVehicle(Station station, Spot spot) {
        try {
            Vehicle v = spot.remove();
            vehiclesToRepair.add(v);
            v.repair();
            spot.park(v);
            vehiclesToRepair.remove(v);
        } catch (Exception ignored) {}
    }
}
