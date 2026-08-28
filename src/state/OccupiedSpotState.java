package state;

import model.spots.ParkingSpot;

/** State of a parking spot that is currently occupied. */
public final class OccupiedSpotState implements SpotState {
    private static final OccupiedSpotState INSTANCE = new OccupiedSpotState();

    /** Creates the single shared occupied state. */
    private OccupiedSpotState() {
    }

    /** Returns the shared occupied state; called when a vehicle is assigned to a spot. */
    public static OccupiedSpotState getInstance() {
        return INSTANCE;
    }

    /** Does nothing because the spot already has a vehicle. */
    @Override
    public void assign(ParkingSpot parkingSpot) {
    }

    /** Changes an occupied spot to available; called when a vehicle exits. */
    @Override
    public void release(ParkingSpot parkingSpot) {
        parkingSpot.setState(AvailableSpotState.getInstance());
    }
}
