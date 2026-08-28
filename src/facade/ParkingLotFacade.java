package facade;

import model.spots.ParkingSpot;
import model.ticket.ParkingTicket;
import model.ticket.TicketManager;
import model.vehicle.Vehicle;
import pricing.PricingStrategy;
import pricing.PricingStrategyRegistry;
import service.AvailableSpotFinder;

/** Provides a simple vehicle-entry and vehicle-exit API for the client. */
public final class ParkingLotFacade {
    private final AvailableSpotFinder availableSpotFinder = new AvailableSpotFinder();
    private final PricingStrategyRegistry pricingStrategyRegistry = new PricingStrategyRegistry();
    private final TicketManager ticketManager = new TicketManager();

    /** Parks a vehicle, creates its ticket, and returns it to the client; called by {@link app.Main}. */
    public ParkingTicket parkVehicle(Vehicle vehicle) {
        ParkingSpot parkingSpot = availableSpotFinder.findAvailableSpot(vehicle);
        parkingSpot.assignVehicle();

        ParkingTicket parkingTicket = new ParkingTicket(vehicle, parkingSpot, System.currentTimeMillis());
        ticketManager.save(parkingTicket);
        return parkingTicket;
    }

    /** Calculates the exit fee and releases the parking spot; called by {@link app.Main}. */
    public double unparkVehicle(ParkingTicket parkingTicket) {
        parkingTicket.setExitTime(System.currentTimeMillis());
        PricingStrategy pricingStrategy = pricingStrategyRegistry.getStrategyFor(parkingTicket.getVehicle());
        double parkingFee = pricingStrategy.calculateFee(parkingTicket);
        parkingTicket.getParkingSpot().releaseVehicle();
        return parkingFee;
    }
}
