package com.learning.company.lld.parkinglot.strategy.parking;

import com.learning.company.lld.parkinglot.entity.ParkingFloor;
import com.learning.company.lld.parkinglot.entity.ParkingSpot;
import com.learning.company.lld.parkinglot.entity.Vehicle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class FastestFirstStrategy implements ParkingStrategy{

    @Override
    public Optional<ParkingSpot> findParkingSpot(List<ParkingFloor> floors, Vehicle vehicle) {
        List<ParkingFloor> parkingFloorList = new ArrayList<>(floors);
        Collections.reverse(parkingFloorList);
        for (ParkingFloor parkingFloor : parkingFloorList){
            Optional<ParkingSpot> parkingSpotOptional = parkingFloor.findAvailableSpot(vehicle);
            if (parkingSpotOptional.isPresent()){
                return parkingSpotOptional;
            }
        }
        return Optional.empty();
    }
}
