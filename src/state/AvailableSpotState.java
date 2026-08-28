package state;

import model.spots.ParkingSpot;

/** State of a parking spot that is free to accept a vehicle. */
public final class AvailableSpotState implements SpotState {
    private static final AvailableSpotState INSTANCE = new AvailableSpotState();

    /** Creates the single shared available state. */
    private AvailableSpotState() {
    }

    /** Returns the shared available state; called when creating or releasing a spot. */
    public static AvailableSpotState getInstance() {
        return INSTANCE;
    }

    /** Changes a free spot to occupied; called when a vehicle enters. */
    @Override
    public void assign(ParkingSpot parkingSpot) {
        parkingSpot.setState(OccupiedSpotState.getInstance());
    }

    /** Does nothing because the spot is already free. */
    @Override
    public void release(ParkingSpot parkingSpot) {
    }
}
