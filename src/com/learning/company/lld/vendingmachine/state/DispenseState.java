package com.learning.company.lld.vendingmachine.state;

import com.learning.company.lld.vendingmachine.VendingMachine;
import com.learning.company.lld.vendingmachine.enums.Coin;

public class DispenseState extends VendingMachineState{
    DispenseState(VendingMachine vendingMachine) {
        super(vendingMachine);
    }

    @Override
    public void insertCoin(Coin coin) {

    }

    @Override
    public void selectItem(String code) {

    }

    @Override
    public void dispense() {

    }

    @Override
    public void refund() {

    }
}
