package com.saonnet.lld.model.parkingspot;

import com.saonnet.lld.model.Size;
import com.saonnet.lld.model.vehicles.Vehicle;

public class MediumParkingSpot implements ParkingSpot {

    private Vehicle vehicle;
    private int number;

    public MediumParkingSpot(int number) {
        this.number = number;
    }

    @Override
    public boolean isAvailable() {
        return vehicle == null;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    @Override
    public int getNumber() {
        return number;
    }

    @Override
    public void parkVehicle(Vehicle vehicle) {
        if(isAvailable()) {
            this.vehicle = vehicle;
            System.out.println("Parked vehicle " + vehicle + " at parking lot " + this);
        } else {
            System.out.println("Unable to park vehicle " + vehicle + " as parking lot is not available at the moment.");
        }

    }

    @Override
    public void unparkVehicle() {
        this.vehicle = null;
    }

    @Override
    public Size getSize() {
        return Size.MEDIUM;
    }

    @Override
    public String toString() {
        return "MediumParkingSpot{" +
                "number=" + number +
                '}';
    }
}
