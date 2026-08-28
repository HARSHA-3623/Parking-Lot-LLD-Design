package pricing;

import model.ticket.ParkingTicket;

/** Defines the fee calculation for one type of vehicle. */
public interface PricingStrategy {
    /** Calculates the fee for a completed ticket; called by {@link facade.ParkingLotFacade}. */
    double calculateFee(ParkingTicket parkingTicket);
}
