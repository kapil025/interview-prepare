package com.learning.company.lld.parkinglot.strategy.parking;

import com.learning.company.lld.parkinglot.entity.ParkingFloor;
import com.learning.company.lld.parkinglot.entity.ParkingSpot;
import com.learning.company.lld.parkinglot.entity.Vehicle;

import java.util.List;
import java.util.Optional;

public interface ParkingStrategy {

    Optional<ParkingSpot> findParkingSpot(List<ParkingFloor> floors, Vehicle vehicle);
}
