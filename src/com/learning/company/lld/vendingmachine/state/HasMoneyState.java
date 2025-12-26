package com.learning.company.lld.vendingmachine.state;

import com.learning.company.lld.vendingmachine.VendingMachine;
import com.learning.company.lld.vendingmachine.enums.Coin;

public class HasMoneyState extends VendingMachineState{
    HasMoneyState(VendingMachine vendingMachine) {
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
        vendingMachine.setState(new DispenseState(vendingMachine));
        vendingMachine.dispenseItem();
    }

    @Override
    public void refund() {

        vendingMachine.refundBalance();
        vendingMachine.reset();
        vendingMachine.setState(new IdleState(vendingMachine));
    }
}
