package model.ticket;

import model.spots.ParkingSpot;
import model.vehicle.Vehicle;

/** Stores the details of one vehicle's parking session. */
public final class ParkingTicket {
    private final Vehicle vehicle;
    private final ParkingSpot parkingSpot;
    private final long entryTime;
    private long exitTime;

    /** Creates an entry ticket; called by {@link facade.ParkingLotFacade#parkVehicle(Vehicle)}. */
    public ParkingTicket(Vehicle vehicle, ParkingSpot parkingSpot, long entryTime) {
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.entryTime = entryTime;
    }

    /** Returns the vehicle on this ticket; called to select pricing. */
    public Vehicle getVehicle() {
        return vehicle;
    }

    /** Returns the assigned spot; called to release it at exit. */
    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    /** Returns the entry time in milliseconds; called by pricing strategies. */
    public long getEntryTime() {
        return entryTime;
    }

    /** Returns the exit time in milliseconds; called by pricing strategies. */
    public long getExitTime() {
        return exitTime;
    }

    /** Sets the exit time; called by the parking service during exit. */
    public void setExitTime(long exitTime) {
        this.exitTime = exitTime;
    }
}
