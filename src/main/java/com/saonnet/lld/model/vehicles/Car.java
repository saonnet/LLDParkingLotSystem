package com.saonnet.lld.model.vehicles;

import com.saonnet.lld.model.Size;

/**
 * We are not creating an obj for different brands of cars which come in.
 * I.e. we won't be creating an object for Nixon, Alto etc.
 *
 * This class will be used for all medium sized cars.
 * Size of cars is assumed to be medium.
 */
public class Car implements Vehicle {

    private String vehicleNumber;

    public Car(String vehicleNumber) {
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
        return Size.MEDIUM;
    }

    @Override
    public String toString() {
        return "Car{" +
                "size='" + getVehicleSize() + '\'' +
                ",vehicleNumber='" + vehicleNumber + '\'' +
                '}';
    }
}
