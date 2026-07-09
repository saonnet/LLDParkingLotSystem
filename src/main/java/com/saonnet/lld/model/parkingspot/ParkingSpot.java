package com.saonnet.lld.model.parkingspot;

import com.saonnet.lld.model.Size;
import com.saonnet.lld.model.vehicles.Vehicle;

public interface ParkingSpot {

    boolean isAvailable();
    int getNumber();
    void parkVehicle(Vehicle vehicle);
    void unparkVehicle();
    Size getSize();
}
