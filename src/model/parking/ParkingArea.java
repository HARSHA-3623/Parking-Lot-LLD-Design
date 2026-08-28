package model.parking;

/** Represents an area that can report how many parking spots are free. */
public interface ParkingArea {
    /** Returns the available-spot count; implemented by floors and the parking lot. */
    int getAvailableSpotCount();
}
