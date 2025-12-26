package com.learning.company.lld.vendingmachine.state;

import com.learning.company.lld.vendingmachine.VendingMachine;
import com.learning.company.lld.vendingmachine.enums.Coin;

public class IdleState extends VendingMachineState{
    public IdleState(VendingMachine vendingMachine) {
        super(vendingMachine);
    }

    @Override
    public void insertCoin(Coin coin) {
        System.out.println("please select item before insert coin");
    }

    @Override
    public void selectItem(String code) {
        if (!vendingMachine.getInventory().isAvailable(code)){
            System.out.println("Item not available");
            return;
        }
        vendingMachine.setSelectedItemCode(code);
        vendingMachine.setState(new ItemSelectedState(vendingMachine));
        // item selected done
    }

    @Override
    public void dispense() {
        System.out.println("No item selected.");
    }

    @Override
    public void refund() {
        System.out.println("No money to refund.");
    }
}
