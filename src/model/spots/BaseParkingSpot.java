package model.spots;

import state.AvailableSpotState;
import state.SpotState;

/** Implements the state-handling behavior shared by all concrete parking spots. */
public abstract class BaseParkingSpot implements ParkingSpot {
    private SpotState state = AvailableSpotState.getInstance();

    /** Checks whether the current state is available; called by the available-spot finder. */
    @Override
    public boolean isAvailable() {
        return state == AvailableSpotState.getInstance();
    }

    /** Delegates vehicle assignment to the current state; called by the parking service. */
    @Override
    public void assignVehicle() {
        state.assign(this);
    }

    /** Delegates vehicle release to the current state; called by the parking service. */
    @Override
    public void releaseVehicle() {
        state.release(this);
    }

    /** Updates the state; called by {@link state.SpotState} implementations. */
    @Override
    public void setState(SpotState state) {
        this.state = state;
    }
}
