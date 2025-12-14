package control.operator;

import vehicle.Vehicle;
import vehicle.state.*;

/**
 * Concrete Visitor class for repairing a vehicle.
 * This operator can repair vehicles that are broken.
 */
public class Repairer implements Operator {

    /**
     * Build a Repairer object. NEVER USED. Wrote only for doc
     */
    public Repairer() {}

    /**
     * Visit the given vehicle and repair it if it is broken.
     * @param vehicle - the vehicle to repair
     */
    @Override
    public void visit(Vehicle vehicle) {
        try {
            if (vehicle.getState() instanceof BrokenVehicle) {
                vehicle.repair(); // change state to AvailableVehicle
                System.out.println(vehicle + " repaired!");
            } else {
                System.out.println(vehicle + " does not need repair.");
            }
        } catch (Exception e) {
            System.err.println("Repair failed: " + e.getMessage());
        }
    }
}
