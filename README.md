# Parking Lot LLD

A beginner-friendly Java implementation of a parking-lot low-level design (LLD). The project supports vehicle entry, spot allocation, ticket generation, hourly billing, and vehicle exit.

## Features

- Supports two-wheelers, four-wheelers, and heavy vehicles.
- Allocates a matching available parking spot.
- Creates a parking ticket when a vehicle enters.
- Calculates a fee when the vehicle exits.
- Releases the spot after exit so it can be used again.
- Shows the number of available spots before and after vehicle exit.

## Pricing

- Two-wheeler: compact spot, Rs. 10 per started hour.
- Four-wheeler: large spot, Rs. 20 per started hour.
- Heavy vehicle: heavy spot, Rs. 30 per started hour.

Partial hours are rounded up, and the minimum charge is one hour.

## Project structure

```text
src/
├── app/        # Client entry point (Main)
├── facade/     # Simple API for parking and unparking vehicles
├── factory/    # Creates fresh parking spots
├── model/
│   ├── parking/ # Parking lot and floor models
│   ├── spots/   # Parking spot types and common spot behavior
│   ├── ticket/  # Parking ticket and ticket storage
│   └── vehicle/ # Vehicle types
├── pricing/    # Pricing strategies and strategy registry
├── service/    # Finds an available matching spot
└── state/      # Available and occupied spot states
```

## Application flow

1. `Main` creates a `ParkingFloor` and adds compact, large, and heavy spots using `ParkingSpotFactory`.
2. `ParkingLotFacade.parkVehicle()` receives a vehicle.
3. `AvailableSpotFinder` finds the first matching free spot.
4. The spot changes from available to occupied and a `ParkingTicket` is created.
5. `ParkingLotFacade.unparkVehicle()` selects the correct `PricingStrategy`, calculates the fee, and releases the spot.

## Design patterns used

### Facade

`ParkingLotFacade` provides a simple entry/exit API to the client. It hides coordination between spot finding, ticket creation, pricing, and state changes.

### Strategy

`PricingStrategy` has separate implementations for two-wheelers, four-wheelers, and heavy vehicles. `PricingStrategyRegistry` selects the correct strategy from the vehicle's required spot type.

### State

`SpotState`, `AvailableSpotState`, and `OccupiedSpotState` manage whether a parking spot can be assigned or released.

### Factory

`ParkingSpotFactory` creates a new `ParkingSpot` for a requested `ParkingSpotType`.

### Singleton

`ParkingLot`, `AvailableSpotState`, and `OccupiedSpotState` each provide one shared instance for the application.

### Composite-like structure

`ParkingLot` and `ParkingFloor` both implement `ParkingArea`, allowing both levels to report available-spot counts.

## Run the project

From the project root in PowerShell:

```powershell
javac -d out (Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName })
java -cp out app.Main
```

Example output:

```text
Available spots after parking: 0
Two-wheeler parking fee: Rs. 10.0
Four-wheeler parking fee: Rs. 20.0
Heavy vehicle parking fee: Rs. 30.0
Available spots after exit: 3
```
