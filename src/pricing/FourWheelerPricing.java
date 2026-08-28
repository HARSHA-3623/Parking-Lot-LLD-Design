package pricing;

import model.ticket.ParkingTicket;

/** Charges four-wheelers Rs. 20 for each started hour. */
public final class FourWheelerPricing implements PricingStrategy {
    private static final double PRICE_PER_HOUR = 20.0;

    /** Calculates the four-wheeler parking fee; called at vehicle exit. */
    @Override
    public double calculateFee(ParkingTicket parkingTicket) {
        return calculateStartedHourlyFee(parkingTicket);
    }

    /** Applies the four-wheeler hourly rate; called by {@link #calculateFee(ParkingTicket)}. */
    private double calculateStartedHourlyFee(ParkingTicket parkingTicket) {
        long parkingTime = parkingTicket.getExitTime() - parkingTicket.getEntryTime();
        long hourInMillis = 60L * 60L * 1000L;
        long parkedHours = Math.max(1L, (long) Math.ceil((double) parkingTime / hourInMillis));
        return parkedHours * PRICE_PER_HOUR;
    }
}
