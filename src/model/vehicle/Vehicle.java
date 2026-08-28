package model.vehicle;

import model.spots.ParkingSpotType;

/** Represents a vehicle that requires a specific parking-spot size. */
public interface Vehicle {
    /** Returns the spot size required by the vehicle; called by spot finding and pricing selection. */
    ParkingSpotType getRequiredSpotType();
}
