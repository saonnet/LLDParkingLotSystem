package com.saonnet.lld.service;

import com.saonnet.lld.model.Ticket;
import com.saonnet.lld.model.parkingspot.ParkingSpot;
import com.saonnet.lld.model.vehicles.Vehicle;

import java.math.BigDecimal;
import java.time.LocalDateTime;

// the facade
// all user interactions will happen through this class
public class ParkingLot {

    private ParkingManager parkingManager;
    private FareCalculator fareCalculator;

    public ParkingLot(ParkingManager parkingManager, FareCalculator fareCalculator) {
        this.parkingManager = parkingManager;
        this.fareCalculator = fareCalculator;
    }

    public Ticket parkVehicle(Vehicle vehicle) {
        ParkingSpot spot = parkingManager.parkVehicle(vehicle);

        if(spot != null) {
            System.out.println("Parking spot for vehicle " + vehicle + " is " + spot);
            Ticket ticket = new Ticket(vehicle, spot, LocalDateTime.now());
            return ticket;
        } else {
            System.out.println("No parking spots available at the moment. Sorry :(");
            return null;
        }
    }

    public void unparkVehicle(Ticket ticket) {

        // vehicle hasn't exited yet as exit time is null
        if(ticket != null && ticket.getExitTime() == null) {

            ticket.setExitTime(LocalDateTime.now());
            parkingManager.unparkVehicle(ticket.getVehicle());
            BigDecimal fare = fareCalculator.calculateFare(ticket);
            System.out.println("Vehicle " + ticket.getVehicle() + " unparked, your fare is " + fare);
        } else {
            System.out.println("Invalid ticket or vehicle already exited");
        }
    }
}
