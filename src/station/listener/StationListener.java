package station.listener;
import station.event.*;
import java.util.EventListener;

/**
 * Interface for StationListener objects
 */
public interface StationListener extends EventListener {
    /**
     * Wait for the appening of a VehicleDepositedEvent
     * @param event - a VehicleDepositedEvent
     */
    public void vehicleDeposited(VehicleDepositedEvent event);

    /**
     * Wait for the appening of a VehicleRentedEvent
     * @param event - a VehicleRentedEvent
     */
    public void vehicleRented(VehicleRentedEvent event);

    /**
     * Wait for the appening of a StationFullEvent
     * @param event - a StatinFullEvent
     */
    public void stationFull(StationFullEvent event);

    /**
     * Wait for the appening of a StationEmptyEvent
     * @param event - a StationEmptyEvent
     */
    public void stationEmpty(StationEmptyEvent event);

    /**
     * Called when a station contains exactly one vehicle
     * @param event the station alone event
     */
    void stationAlone(StationAloneEvent event);

}