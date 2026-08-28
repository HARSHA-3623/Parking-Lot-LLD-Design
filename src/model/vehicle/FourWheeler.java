package model.vehicle;

import model.spots.ParkingSpotType;

/** Four-wheeler vehicle that requires a large spot. */
public final class FourWheeler implements Vehicle {
    /** Returns LARGE; called during entry and pricing selection. */
    @Override
    public ParkingSpotType getRequiredSpotType() {
        return ParkingSpotType.LARGE;
    }
}
