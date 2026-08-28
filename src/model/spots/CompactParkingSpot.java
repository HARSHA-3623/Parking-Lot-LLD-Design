package model.spots;

/** Compact parking spot intended for two-wheelers. */
public final class CompactParkingSpot extends BaseParkingSpot {
    /** Returns COMPACT; called while matching a vehicle to a spot. */
    @Override
    public ParkingSpotType getSpotType() {
        return ParkingSpotType.COMPACT;
    }
}
