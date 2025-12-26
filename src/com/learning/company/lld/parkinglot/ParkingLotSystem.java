package com.learning.company.lld.parkinglot;

import com.learning.company.lld.parkinglot.entity.ParkingFloor;
import com.learning.company.lld.parkinglot.entity.ParkingSpot;
import com.learning.company.lld.parkinglot.entity.ParkingTicket;
import com.learning.company.lld.parkinglot.entity.Vehicle;
import com.learning.company.lld.parkinglot.strategy.fee.FeeStrategy;
import com.learning.company.lld.parkinglot.strategy.fee.FlatRateFeeStrategy;
import com.learning.company.lld.parkinglot.strategy.parking.NearestFirstStrategy;
import com.learning.company.lld.parkinglot.strategy.parking.ParkingStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

// it should be singloton
public class ParkingLotSystem {


    private static ParkingLotSystem INSTANCE;
    private List<ParkingFloor> parkingFloors = new ArrayList<>();;
    private final Map<String, ParkingTicket> activeTickets;

    private FeeStrategy feeStrategy;
    private ParkingStrategy parkingStrategy;

    private ParkingLotSystem(){
        this.feeStrategy = new FlatRateFeeStrategy();
        this.parkingStrategy = new NearestFirstStrategy();
        this.activeTickets = new ConcurrentHashMap<>();
    }

    public static synchronized ParkingLotSystem getInstance(){
        if (INSTANCE == null){
         INSTANCE = new ParkingLotSystem();
        }
        return INSTANCE;
    }

    public void setFeeStrategy(FeeStrategy feeStrategy) {
        this.feeStrategy = feeStrategy;
    }

    public void setParkingStrategy(ParkingStrategy parkingStrategy) {
        this.parkingStrategy = parkingStrategy;
    }

    public void addFloor(ParkingFloor parkingFloor){
        parkingFloors.add(parkingFloor);
    }


    public Optional<ParkingTicket> parkVehicle(Vehicle vehicle){
        Optional<ParkingSpot> parkingSpotOptional = parkingStrategy.findParkingSpot(parkingFloors, vehicle);
        if(parkingSpotOptional.isPresent()){
            ParkingSpot spot = parkingSpotOptional.get();
            spot.parkVehicle(vehicle);

            ParkingTicket parkingTicket = new ParkingTicket(spot, vehicle);
            activeTickets.put(vehicle.getVehicleNumber(), parkingTicket);
            return Optional.of(parkingTicket);
        }
        // need to check availabilty for this vechile
        // open a parking ticket

        return Optional.empty();
    }

    public Optional<Double> unParkedVehicle(String vehicleNumber){
        // active ticket remove vehicle
        // calculate fee

        ParkingTicket parkingTicket = activeTickets.get(vehicleNumber);
        if (parkingTicket == null){
            return Optional.empty();
        }
        parkingTicket.setExitTimeStamp();
        parkingTicket.getSpot().unParkVehicle();
        Double parkingFee = feeStrategy.calculateFee(parkingTicket);

        return Optional.of(parkingFee);
    }

}
