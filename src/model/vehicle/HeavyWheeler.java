package model.vehicle;

import model.spots.ParkingSpotType;

/** Heavy vehicle that requires a heavy spot. */
public final class HeavyWheeler implements Vehicle {
    /** Returns HEAVY; called during entry and pricing selection. */
    @Override
    public ParkingSpotType getRequiredSpotType() {
        return ParkingSpotType.HEAVY;
    }
}
