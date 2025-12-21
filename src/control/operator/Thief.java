package control.operator;

import control.ControlCenter;
import station.Station;
import station.Spot;
import vehicle.Vehicle;
import vehicle.state.AvailableVehicle;
import java.util.Random;


/**
 * Class for Thief Operator objects
 */
public class Thief implements Operator {

    /** The control center the thief operate on*/
    private ControlCenter controlCenter;
    /** Random object */
    private Random random;

    /**
     * Build a Thief object with the given ControlCenter
     * @param controlCenter - the given ControlCenter
     */
    public Thief(ControlCenter controlCenter) {
        this(controlCenter, new Random());
    }

    /**
     * Build a Thief object with a given ControlCenter and a given Random object
     * ONLY USE FOR TESTS
     * @param controlCenter - the given ControlCenter
     * @param random - the given random object
     */
    public Thief(ControlCenter controlCenter, Random random) {
        this.controlCenter = controlCenter;
        this.random = random;
    }

    /**
     * Made his action on his ControlCenter
     * @see Operator#act()
     */
    public void act() {
        for (Station station : controlCenter.getStations()) {
            long occupied = station.getSpots().stream().filter(s -> !s.isFree()).count();
            if (occupied == 1) {
                Spot spot = station.getSpots().stream()
                        .filter(s -> !s.isFree())
                        .findFirst()
                        .orElse(null);

                if (spot != null && random.nextInt(3) == 0) {
                    stealVehicle(spot);
                }
            }
        }
    }

    /**
     * Steal the vehicle on the given spot
     * @param spot - the given spot
     */
    private void stealVehicle(Spot spot) {
        try {
            Vehicle v = spot.getVehicle();
            if (v.getState() instanceof AvailableVehicle) {
                v.steal();
                spot.remove();
                System.out.println(v + " has been stolen!");
            }
        } catch (Exception ignored) {}
    }
}
