package com.learning.company.lld.parkinglot.strategy.fee;

import com.learning.company.lld.parkinglot.entity.ParkingTicket;

public interface FeeStrategy {

    double calculateFee(ParkingTicket parkingTicket);
}
