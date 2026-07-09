package com.saonnet.lld.model.vehicles;

import com.saonnet.lld.model.Size;

/**
 * We are not creating an obj for different brands of truck which come in.
 * I.e. we won't be creating an object for Bharat Benz, Sumo etc.
 *
 * This class will be used for all large sized trucks.
 * Size of trucks is assumed to be large.
 */
public class Truck implements Vehicle {

    private String vehicleNumber;

    public Truck(String vehicleNumber) {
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
        return Size.LARGE;
    }

    @Override
    public String toString() {
        return "Truck{" +
                "size='" + getVehicleSize() + '\'' +
                ",vehicleNumber='" + vehicleNumber + '\'' +
                '}';
    }


}
