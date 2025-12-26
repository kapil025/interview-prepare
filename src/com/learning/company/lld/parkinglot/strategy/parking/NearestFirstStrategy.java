package com.learning.company.lld.parkinglot.strategy.parking;

import com.learning.company.lld.parkinglot.entity.ParkingFloor;
import com.learning.company.lld.parkinglot.entity.ParkingSpot;
import com.learning.company.lld.parkinglot.entity.Vehicle;

import java.util.List;
import java.util.Optional;

public class NearestFirstStrategy implements ParkingStrategy{

    @Override
    public Optional<ParkingSpot> findParkingSpot(List<ParkingFloor> floors, Vehicle vehicle) {
        for (ParkingFloor floor : floors){
            Optional<ParkingSpot> parkingSpotOptional = floor.findAvailableSpot(vehicle);
            if (parkingSpotOptional.isPresent() && parkingSpotOptional.get().isSpotFitForVehicle(vehicle)){
                return parkingSpotOptional;
            }
        }
        return Optional.empty();
    }
}
