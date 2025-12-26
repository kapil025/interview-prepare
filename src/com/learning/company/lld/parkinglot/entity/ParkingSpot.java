package com.learning.company.lld.parkinglot.entity;

public class ParkingSpot {

    private String spotId;
    private Boolean isOccupied;
    private Vehicle parkedVehicle;
    private VehicleSize spotType;

    public ParkingSpot(VehicleSize spotType, String spotId) {
        this.spotType = spotType;
        this.spotId = spotId;
        this.isOccupied = false;
        this.parkedVehicle = null;
    }

    public VehicleSize getSpotType() {
        return spotType;
    }


    public String getSpotId() {
        return spotId;
    }


    public Boolean getOccupied() {
        return isOccupied;
    }


    public synchronized void parkVehicle(Vehicle vehicle){
        this.parkedVehicle = vehicle;
        this.isOccupied = true;
    }

    public synchronized void unParkVehicle(){
        this.parkedVehicle = null;
        this.isOccupied = false;
    }

    public boolean isSpotFitForVehicle(Vehicle vehicle){
        VehicleSize vehicleType = vehicle.getVehicleSize();
        return this.spotType == vehicleType;
    }
}
