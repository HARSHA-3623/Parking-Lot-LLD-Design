package model.spots;

/** Large parking spot intended for four-wheelers. */
public final class LargeParkingSpot extends BaseParkingSpot {
    /** Returns LARGE; called while matching a vehicle to a spot. */
    @Override
    public ParkingSpotType getSpotType() {
        return ParkingSpotType.LARGE;
    }
}
