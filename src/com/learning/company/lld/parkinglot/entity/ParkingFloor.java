package com.learning.company.lld.parkinglot.entity;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class ParkingFloor {

    private int floorNumber;
    private Map<String, ParkingSpot> spots;
    //spotId <-> parking spot

    public ParkingFloor(int floorNumber) {
        this.floorNumber = floorNumber;
        this.spots = new ConcurrentHashMap<>();
    }

    public void addSpot(ParkingSpot spot){
        spots.put(spot.getSpotId(), spot);
    }

    public synchronized Optional<ParkingSpot> findAvailableSpot(Vehicle vehicle){
        System.out.println("-------- floor Available: "+floorNumber+"  ----");
        return spots.values().stream()
                .filter( spot -> !spot.getOccupied() && spot.isSpotFitForVehicle(vehicle))
                .sorted(Comparator.comparing(ParkingSpot::getSpotType))
                .findFirst();
    }

    public void displayAvailability() {
        Map<VehicleSize, Long> availableCount = spots.values().stream()
                .collect(Collectors.groupingBy(ParkingSpot::getSpotType, Collectors.counting()));

        availableCount.forEach((vehicleType, count) ->
                System.out.printf("Available Parking for Floor : %d Vehicle Type : %s Count : %d%n", floorNumber, vehicleType.name(), count));
    }
}
