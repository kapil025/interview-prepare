package com.learning.company.lld.parkinglot.entity;

import java.util.Date;
import java.util.UUID;

public class ParkingTicket {

    private ParkingSpot spot;
    private String ticketId;
    private Vehicle vehicle;
    private long entryTime;
    private long exitTime;

    public ParkingTicket(ParkingSpot spot, Vehicle vehicle) {
        this.spot = spot;
        this.ticketId = UUID.randomUUID().toString();
        this.vehicle = vehicle;
        this.entryTime = new Date().getTime();
    }

    public ParkingSpot getSpot() {
        return spot;
    }

    public String getTicketId() {
        return ticketId;
    }


    public Vehicle getVehicle() {
        return vehicle;
    }


    public long getEntryTime() {
        return entryTime;
    }


    public long getExitTime() {
        return exitTime;
    }

    public void setExitTimeStamp(){
        this.exitTime = new Date().getTime();
    }
}
