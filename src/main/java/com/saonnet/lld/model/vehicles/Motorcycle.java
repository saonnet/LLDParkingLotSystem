package com.saonnet.lld.model.vehicles;

import com.saonnet.lld.model.Size;

/**
 * We are not creating an obj for different brands of motorcycles which come in.
 * I.e. we won't be creating an object for Bajaj Pulsar, Hero Splendor etc.
 *
 * This class will be used for all small sized motorcycles.
 * Size of motorcycle is assumed to be small.
 */
public class Motorcycle implements Vehicle {

    private String vehicleNumber;

    public Motorcycle(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    @Override
    public String getVehicleNumber() {
        return vehicleNumber;
    }

    @Override
    public Size getVehicleSize() {
        return Size.SMALL;
    }

    @Override
    public String toString() {
        return "Motorcycle{" +
                "size='" + getVehicleSize() + '\'' +
                ",vehicleNumber='" + vehicleNumber + '\'' +
                '}';
    }


}
