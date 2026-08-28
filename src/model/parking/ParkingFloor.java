package model.parking;

import model.spots.ParkingSpot;

import java.util.ArrayList;
import java.util.List;

/** Groups the parking spots that exist on one floor. */
public final class ParkingFloor implements ParkingArea {
    private final List<ParkingSpot> parkingSpots = new ArrayList<>();

    /** Adds a parking spot to this floor; called while configuring the lot in {@link app.Main}. */
    public void addSpot(ParkingSpot parkingSpot) {
        parkingSpots.add(parkingSpot);
    }

    /** Returns all spots on this floor; called by {@link service.AvailableSpotFinder}. */
    public List<ParkingSpot> getParkingSpots() {
        return parkingSpots;
    }

    /** Counts the free spots on this floor; called by {@link ParkingLot#getAvailableSpotCount()}. */
    @Override
    public int getAvailableSpotCount() {
        int availableSpotCount = 0;
        for (ParkingSpot parkingSpot : parkingSpots) {
            if (parkingSpot.isAvailable()) {
                availableSpotCount++;
            }
        }
        return availableSpotCount;
    }
}
