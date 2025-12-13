package control.operator;

import vehicle.Vehicle;

/**
 * Visitor interface for vehicle operations.
 * All operators must implement this interface.
 */
public interface Operator {

    /**
     * Visit the given vehicle and perform an operation on it.
     * @param vehicle - the vehicle to visit
     */
    void visit(Vehicle vehicle);
}
