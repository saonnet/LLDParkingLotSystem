package com.saonnet.lld.service;

import com.saonnet.lld.model.Size;
import com.saonnet.lld.model.parkingspot.ParkingSpot;
import com.saonnet.lld.model.vehicles.Vehicle;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingManager {

    Map<Size, List<ParkingSpot>> availableSpots;
    Map<Vehicle, ParkingSpot> vehicleToSpotMap;
    Map<ParkingSpot, Vehicle> spotToVehicleMap;

    public ParkingManager(Map<Size, List<ParkingSpot>> availableSpots) {
        this.availableSpots = availableSpots;
        this.vehicleToSpotMap = new HashMap<>();
        this.spotToVehicleMap = new HashMap<>();
    }

    private ParkingSpot findAvailableSpot(Vehicle vehicle) {
        // The elements in the array returned by Size.values() always follow
        // the order in which the enum constants were declared in the enum Size
        // So SMALL will come before MEDIUM, MEDIUM will come before LARGE.
        // Therefore, for a vehicle of small size, we will never return an available
        // MEDIUM sized spot, if a SMALL sized small is available.
        for(Size size : Size.values()) {
            if(size.ordinal() >= vehicle.getVehicleSize().ordinal()) {
                for(ParkingSpot spot : availableSpots.get(size)) {
                    if(spot.isAvailable()) {
                        return spot;
                    }
                }
            }
        }

        return null;
    }

    public ParkingSpot parkVehicle(Vehicle vehicle) {
        ParkingSpot spot = findAvailableSpot(vehicle);
        if(spot == null) {
            return null;
        }

        // marking the spot as occupied
        spot.parkVehicle(vehicle);

        // adding new parked status in the maps
        vehicleToSpotMap.put(vehicle, spot);
        spotToVehicleMap.put(spot, vehicle);

        // making the spot unavailable in the available spots list
        // note: it's import that get(..) call use spot's size
        // and not vehicle's size as a vehicle of smaller size
        // can be parked into larger spot and when we use vehicle size
        // for e.g. SMALL to locate and remove MEDIUM spot, it'll fail
        // i.e. not actually remove the spot as it's checking in the list
        // of small spots
        availableSpots.get(spot.getSize()).remove(spot);

        return spot;
    }

    public void unparkVehicle(Vehicle vehicle) {
        ParkingSpot spot = vehicleToSpotMap.get(vehicle);
        if(spot == null) {
            System.out.println("Unknown parking spot.");
            return;
        }

        // unparking from spot
        spot.unparkVehicle();

        // removing the spot from status maps
        vehicleToSpotMap.remove(vehicle);
        spotToVehicleMap.remove(spot);

        // making the spot available in the available spots list
        availableSpots.get(spot.getSize()).add(spot);
    }
}
