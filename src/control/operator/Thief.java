package control.operator;

import control.ControlCenter;
import station.Station;
import station.Spot;
import vehicle.Vehicle;
import vehicle.state.AvailableVehicle;

import java.util.Random;

/**
 * Class representing a thief operator.
 * The thief inspects stations, and if a station has exactly one vehicle,
 * it has a chance to steal it. Stolen vehicles are removed from their spot.
 */
public class Thief implements Operator {

    private ControlCenter controlCenter;
    private Random random;

    /**
     * Build a thief linked to the control center
     * @param controlCenter the control center
     */
    public Thief(ControlCenter controlCenter) {
        this.controlCenter = controlCenter;
        this.random = new Random();
    }

    /**
     * Inspect all stations and steal vehicles alone in a station
     */
    public void act() {
        for (Station station : controlCenter.getStations()) {
            long occupied = station.getSpots().stream().filter(s -> !s.isFree()).count();
            if (occupied == 1) { 
                Spot spot = station.getSpots().stream().filter(s -> !s.isFree()).findFirst().orElse(null);
                if (spot != null && random.nextInt(3) == 0) { // 1/3 chance
                    stealVehicle(spot);
                }
            }
        }
    }

    /**
     * Steal the vehicle from the spot
     * @param spot the spot containing the vehicle
     */
    private void stealVehicle(Spot spot) {
        try {
            Vehicle v = spot.getVehicle();
            if (v.getState() instanceof AvailableVehicle) {
                v.steal();       // change state to StolenVehicle
                spot.remove();   // remove from the station
                System.out.println(v + " has been stolen!");
            }
        } catch (Exception ignored) {}
    }
}
