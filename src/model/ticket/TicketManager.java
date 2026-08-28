package model.ticket;

import java.util.ArrayList;
import java.util.List;

/** Stores tickets issued during this application run. */
public final class TicketManager {
    private final List<ParkingTicket> issuedTickets = new ArrayList<>();

    /** Saves a ticket when a vehicle enters; called by {@link facade.ParkingLotFacade}. */
    public void save(ParkingTicket parkingTicket) {
        issuedTickets.add(parkingTicket);
    }
}
