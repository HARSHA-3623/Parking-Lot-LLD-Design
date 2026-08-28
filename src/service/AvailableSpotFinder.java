package service;

import model.parking.ParkingFloor;
import model.parking.ParkingLot;
import model.spots.ParkingSpot;
import model.vehicle.Vehicle;

/** Finds the first available spot that can hold an entering vehicle. */
public final class AvailableSpotFinder {
    /** Searches every floor for a matching free spot; called by {@link facade.ParkingLotFacade#parkVehicle(Vehicle)}. */
    public ParkingSpot findAvailableSpot(Vehicle vehicle) {
        for (ParkingFloor parkingFloor : ParkingLot.getInstance().getParkingFloors()) {
            for (ParkingSpot parkingSpot : parkingFloor.getParkingSpots()) {
                if (parkingSpot.isAvailable() && parkingSpot.getSpotType() == vehicle.getRequiredSpotType()) {
                    return parkingSpot;
                }
            }
        }
        throw new IllegalStateException("No available spot for " + vehicle.getRequiredSpotType());
    }
}
