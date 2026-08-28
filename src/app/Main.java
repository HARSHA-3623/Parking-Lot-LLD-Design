package app;

import facade.ParkingLotFacade;
import factory.ParkingSpotFactory;
import model.parking.ParkingFloor;
import model.parking.ParkingLot;
import model.spots.ParkingSpotType;
import model.ticket.ParkingTicket;
import model.vehicle.FourWheeler;
import model.vehicle.HeavyWheeler;
import model.vehicle.TwoWheeler;

/** Client program that configures the parking lot and demonstrates vehicle entry and exit. */
public class Main {
    /** Starts the parking-lot client flow. */
    public static void main(String[] args) {
        configureParkingLot();
        ParkingLotFacade parkingLotService = new ParkingLotFacade();

        ParkingTicket twoWheelerTicket = parkingLotService.parkVehicle(new TwoWheeler());
        ParkingTicket fourWheelerTicket = parkingLotService.parkVehicle(new FourWheeler());
        ParkingTicket heavyWheelerTicket = parkingLotService.parkVehicle(new HeavyWheeler());
        try{
            ParkingTicket heavyWheelerTicket2 = parkingLotService.parkVehicle(new HeavyWheeler());
        }catch(Exception e){
            System.out.println("Exception Caught "+ e.getMessage());
        }

        System.out.println("Available spots after parking: " + ParkingLot.getInstance().getAvailableSpotCount());

        printExitReceipt("Two-wheeler", parkingLotService.unparkVehicle(twoWheelerTicket));
        printExitReceipt("Four-wheeler", parkingLotService.unparkVehicle(fourWheelerTicket));
        printExitReceipt("Heavy vehicle", parkingLotService.unparkVehicle(heavyWheelerTicket));

        System.out.println("Available spots after exit: " + ParkingLot.getInstance().getAvailableSpotCount());
    }

    /** Creates one floor and adds a spot for each vehicle type. */
    private static void configureParkingLot() {
        ParkingFloor groundFloor = new ParkingFloor();
        groundFloor.addSpot(ParkingSpotFactory.createSpot(ParkingSpotType.COMPACT));
        groundFloor.addSpot(ParkingSpotFactory.createSpot(ParkingSpotType.LARGE));
        groundFloor.addSpot(ParkingSpotFactory.createSpot(ParkingSpotType.HEAVY));
        ParkingLot.getInstance().addFloor(groundFloor);
    }

    /** Prints the fee paid when a vehicle leaves. */
    private static void printExitReceipt(String vehicleName, double parkingFee) {
        System.out.println(vehicleName + " parking fee: Rs. " + parkingFee);
    }
}
