package com.saonnet.lld;

import com.saonnet.lld.model.Size;
import com.saonnet.lld.model.Ticket;
import com.saonnet.lld.model.parkingspot.LargeParkingSpot;
import com.saonnet.lld.model.parkingspot.MediumParkingSpot;
import com.saonnet.lld.model.parkingspot.ParkingSpot;
import com.saonnet.lld.model.parkingspot.SmallParkingSpot;
import com.saonnet.lld.model.vehicles.Car;
import com.saonnet.lld.model.vehicles.Motorcycle;
import com.saonnet.lld.model.vehicles.Vehicle;
import com.saonnet.lld.service.FareCalculator;
import com.saonnet.lld.service.ParkingLot;
import com.saonnet.lld.service.ParkingManager;
import com.saonnet.lld.strategy.BaseFarePriceStrategy;
import com.saonnet.lld.strategy.FarePriceStrategy;
import com.saonnet.lld.strategy.PeakFarePriceStrategy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // configuring parking spots
        List<ParkingSpot> smallSpots = new ArrayList<>();
        smallSpots.add(new SmallParkingSpot(1));
        smallSpots.add(new SmallParkingSpot(2));

        List<ParkingSpot> mediumSpots = new ArrayList<>();
        mediumSpots.add(new MediumParkingSpot(3));
        mediumSpots.add(new MediumParkingSpot(4));

        List<ParkingSpot> largeSpots = new ArrayList<>();
        largeSpots.add(new LargeParkingSpot(5));

        Map<Size, List<ParkingSpot>> availableSpots = new HashMap<>();
        availableSpots.put(Size.SMALL, smallSpots);
        availableSpots.put(Size.MEDIUM, mediumSpots);
        availableSpots.put(Size.LARGE, largeSpots);

        // setting up parking manager
        ParkingManager parkingManager = new ParkingManager(availableSpots);

        // configuring fare strategies
        List<FarePriceStrategy> fareStrategies = new ArrayList<>();
        fareStrategies.add(new BaseFarePriceStrategy());
        fareStrategies.add(new PeakFarePriceStrategy());

        // setting up fare calculator
        FareCalculator fareCalculator = new FareCalculator(fareStrategies);

        // setting up parking lot facade
        ParkingLot parkingLot = new ParkingLot(parkingManager, fareCalculator);

        Vehicle motorcycle1 = new Motorcycle("1234");
        Vehicle motorcycle2 = new Motorcycle("5678");
        Vehicle motorcycle3 = new Motorcycle("4321");

        Vehicle car1 = new Car("8765");
        Vehicle car2 = new Car("9876");
        Vehicle car3 = new Car("0098");

        // should be parked in small spot
        Ticket t1 = parkingLot.parkVehicle(motorcycle1);

        // should be parked in small spot
        Ticket t2 = parkingLot.parkVehicle(motorcycle2);

        // should be parked in medium spot
        Ticket t3 = parkingLot.parkVehicle(motorcycle3);

        // should be parked in medium spot
        Ticket t4 = parkingLot.parkVehicle(car1);

        // should be parked in large spot
        Ticket t5 = parkingLot.parkVehicle(car2);

        // shouldn't be parked
        Ticket t6 = parkingLot.parkVehicle(car3);

        // unparking a car, 1 medium spot is now available
        parkingLot.unparkVehicle(t4);

        // car 3 should be parked now
        Ticket t7 = parkingLot.parkVehicle(car3);

        try {
            Thread.sleep(60 * 1000);
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        // price according to 1 minute parking price
        // note peak pricing will kick in only if
        // system's time match configured time
        // expected fare is 1.5
        parkingLot.unparkVehicle(t7);


    }
}