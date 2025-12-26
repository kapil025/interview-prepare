package com.learning.company.lld.vendingmachine.state;

import com.learning.company.lld.vendingmachine.VendingMachine;
import com.learning.company.lld.vendingmachine.enums.Coin;

public class ItemSelectedState extends VendingMachineState{
    ItemSelectedState(VendingMachine vendingMachine) {
        super(vendingMachine);
    }

    @Override
    public void insertCoin(Coin coin) {
        vendingMachine.addBalance(coin.getValue());
        System.out.println("coin inserted");
        int price = vendingMachine.getSelectedItem().getPrice();
        if (vendingMachine.getBalance() >= price){
            vendingMachine.setState(new HasMoneyState(vendingMachine));
        }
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
