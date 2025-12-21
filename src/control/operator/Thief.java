package control.operator;

import control.ControlCenter;
import station.Station;
import station.Spot;
import vehicle.Vehicle;
import vehicle.state.AvailableVehicle;
import java.util.Random;



public class Thief implements Operator {

    private ControlCenter controlCenter;
    private Random random;

    // Constructeur utilisé en production
    public Thief(ControlCenter controlCenter) {
        this(controlCenter, new Random());
    }

    // Constructeur utilisé pour les tests (injection du Random)
    public Thief(ControlCenter controlCenter, Random random) {
        this.controlCenter = controlCenter;
        this.random = random;
    }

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
