package state;

import model.spots.ParkingSpot;

/** Represents whether a parking spot is available or occupied. */
public interface SpotState {
    /** Assigns a vehicle to the spot; called by {@link ParkingSpot#assignVehicle()}. */
    void assign(ParkingSpot parkingSpot);

    /** Releases the spot; called by {@link ParkingSpot#releaseVehicle()}. */
    void release(ParkingSpot parkingSpot);
}
