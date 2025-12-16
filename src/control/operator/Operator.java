package control.operator;

import vehicle.Vehicle;

/**
 * Visitor interface for vehicle operations.
 * All operators must implement this interface.
 */
public interface Operator {

    /**
     * Made his action on his ControlCenter
     */
    void act();
}
