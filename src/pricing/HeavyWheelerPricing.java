package pricing;

import model.ticket.ParkingTicket;

/** Charges heavy vehicles Rs. 30 for each started hour. */
public final class HeavyWheelerPricing implements PricingStrategy {
    private static final double PRICE_PER_HOUR = 30.0;

    /** Calculates the heavy-vehicle parking fee; called at vehicle exit. */
    @Override
    public double calculateFee(ParkingTicket parkingTicket) {
        return calculateStartedHourlyFee(parkingTicket);
    }

    /** Applies the heavy-vehicle hourly rate; called by {@link #calculateFee(ParkingTicket)}. */
    private double calculateStartedHourlyFee(ParkingTicket parkingTicket) {
        long parkingTime = parkingTicket.getExitTime() - parkingTicket.getEntryTime();
        long hourInMillis = 60L * 60L * 1000L;
        long parkedHours = Math.max(1L, (long) Math.ceil((double) parkingTime / hourInMillis));
        return parkedHours * PRICE_PER_HOUR;
    }
}
