package model.parking;

import java.util.ArrayList;
import java.util.List;

/** Stores every floor in the shared parking lot. */
public final class ParkingLot implements ParkingArea {
    private static final ParkingLot INSTANCE = new ParkingLot();
    private final List<ParkingFloor> parkingFloors = new ArrayList<>();

    /** Creates the single parking lot instance. */
    private ParkingLot() {
    }

    /** Returns the shared parking lot; called by setup code and the available-spot finder. */
    public static ParkingLot getInstance() {
        return INSTANCE;
    }

    /** Adds a floor to the lot; called by {@link app.Main} during setup. */
    public void addFloor(ParkingFloor parkingFloor) {
        parkingFloors.add(parkingFloor);
    }

    /** Returns all parking floors; called when searching for an available spot. */
    public List<ParkingFloor> getParkingFloors() {
        return parkingFloors;
    }

    /** Counts all free spots across the lot; called by the client for display. */
    @Override
    public int getAvailableSpotCount() {
        int availableSpotCount = 0;
        for (ParkingFloor parkingFloor : parkingFloors) {
            availableSpotCount += parkingFloor.getAvailableSpotCount();
        }
        return availableSpotCount;
    }
}
