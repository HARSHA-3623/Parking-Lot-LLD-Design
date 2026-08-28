package factory;

import model.spots.CompactParkingSpot;
import model.spots.HeavyParkingSpot;
import model.spots.LargeParkingSpot;
import model.spots.ParkingSpot;
import model.spots.ParkingSpotType;

/** Creates a new parking spot for a requested spot type. */
public final class ParkingSpotFactory {
    /** Prevents construction because this factory only exposes static methods. */
    private ParkingSpotFactory() {
    }

    /** Creates a fresh spot; called by {@link app.Main} while setting up a parking floor. */
    public static ParkingSpot createSpot(ParkingSpotType spotType) {
        switch (spotType) {
            case COMPACT:
                return new CompactParkingSpot();
            case LARGE:
                return new LargeParkingSpot();
            case HEAVY:
                return new HeavyParkingSpot();
            default:
                throw new IllegalArgumentException("Unsupported parking spot type: " + spotType);
        }
    }
}
