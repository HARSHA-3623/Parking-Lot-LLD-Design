package model.spots;

import state.SpotState;

/** Defines operations common to every parking spot. */
public interface ParkingSpot {
    /** Returns this spot's size; called by the available-spot finder. */
    ParkingSpotType getSpotType();

    /** Returns whether this spot is free; called during vehicle entry. */
    boolean isAvailable();

    /** Marks this spot occupied; called by the parking service. */
    void assignVehicle();

    /** Marks this spot available; called by the parking service. */
    void releaseVehicle();

    /** Changes the internal state; called by state objects. */
    void setState(SpotState state);
}
