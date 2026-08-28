package model.vehicle;

import model.spots.ParkingSpotType;

/** Two-wheeler vehicle that requires a compact spot. */
public final class TwoWheeler implements Vehicle {
    /** Returns COMPACT; called during entry and pricing selection. */
    @Override
    public ParkingSpotType getRequiredSpotType() {
        return ParkingSpotType.COMPACT;
    }
}
