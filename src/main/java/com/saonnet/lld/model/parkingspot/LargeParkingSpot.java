package com.saonnet.lld.model.parkingspot;

import com.saonnet.lld.model.Size;
import com.saonnet.lld.model.vehicles.Vehicle;

public class LargeParkingSpot implements ParkingSpot {

    private Vehicle vehicle;
    private int number;

    public LargeParkingSpot(int number) {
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
        }
    }

    @Override
    public void unparkVehicle() {
        this.vehicle = null;
    }

    @Override
    public Size getSize() {
        return Size.LARGE;
    }

    @Override
    public String toString() {
        return "LargeParkingSpot{" +
                "number=" + number +
                '}';
    }
}
