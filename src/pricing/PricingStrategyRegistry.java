package pricing;

import model.spots.ParkingSpotType;
import model.vehicle.Vehicle;

import java.util.EnumMap;
import java.util.Map;

/** Maps each vehicle spot type to the pricing strategy used during exit. */
public final class PricingStrategyRegistry {
    private final Map<ParkingSpotType, PricingStrategy> pricingStrategies = new EnumMap<>(ParkingSpotType.class);

    /** Registers the default pricing strategies. Called by {@link facade.ParkingLotFacade}. */
    public PricingStrategyRegistry() {
        pricingStrategies.put(ParkingSpotType.COMPACT, new TwoWheelerPricing());
        pricingStrategies.put(ParkingSpotType.LARGE, new FourWheelerPricing());
        pricingStrategies.put(ParkingSpotType.HEAVY, new HeavyWheelerPricing());
    }

    /** Returns the strategy for a vehicle; called by the facade during exit. */
    public PricingStrategy getStrategyFor(Vehicle vehicle) {
        return pricingStrategies.get(vehicle.getRequiredSpotType());
    }
}
