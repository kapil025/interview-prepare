package com.learning.company.lld.vendingmachine.state;

import com.learning.company.lld.vendingmachine.VendingMachine;
import com.learning.company.lld.vendingmachine.enums.Coin;

public abstract class VendingMachineState {

    VendingMachine vendingMachine;

    VendingMachineState(VendingMachine vendingMachine){
        this.vendingMachine = vendingMachine;
    }

    public abstract void insertCoin(Coin coin);
    public abstract void selectItem(String code);
    public abstract void dispense();
    public abstract void refund();
}
