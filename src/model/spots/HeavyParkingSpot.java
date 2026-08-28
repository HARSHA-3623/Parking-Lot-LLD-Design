package model.spots;

/** Heavy parking spot intended for heavy vehicles. */
public final class HeavyParkingSpot extends BaseParkingSpot {
    /** Returns HEAVY; called while matching a vehicle to a spot. */
    @Override
    public ParkingSpotType getSpotType() {
        return ParkingSpotType.HEAVY;
    }
}
