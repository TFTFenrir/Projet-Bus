package control.operator;

import vehicle.Vehicle;
import vehicle.state.*;

/**
 * Concrete Visitor class for stealing a vehicle.
 * This operator can steal vehicles that are currently rented (LocatedVehicle).
 */
public class Voleur implements Operator {

    /**
     * Build a Voleur object.
     */
    public Voleur() {}

    /**
     * Visit the given vehicle and steal it if it is rented.
     * @param vehicle - the vehicle to steal
     */
    @Override
    public void visit(Vehicle vehicle) {
        try {
            if (vehicle.getState() instanceof AvailableVehicle) {
                vehicle.steal(); // change state to StolenVehicle
                System.out.println(vehicle + " has been stolen!");
            } else {
                System.out.println(vehicle + " cannot be stolen.");
            }
        } catch (Exception e) {
            System.err.println("Theft failed: " + e.getMessage());
        }
    }
}
