package com.learning.company.lld.vendingmachine;

import com.learning.company.lld.vendingmachine.entity.Inventory;
import com.learning.company.lld.vendingmachine.entity.Item;
import com.learning.company.lld.vendingmachine.enums.Coin;
import com.learning.company.lld.vendingmachine.state.IdleState;
import com.learning.company.lld.vendingmachine.state.VendingMachineState;

public class VendingMachine {
    private final static VendingMachine INSTANCE = new VendingMachine();
    private final Inventory inventory = new Inventory();
    private VendingMachineState currentState;
    private int balance = 0;
    private String selectedItemCode;

    public VendingMachine(){
        currentState = new IdleState(this);
    }

    public static VendingMachine getInstance(){
        return INSTANCE;
    }

    public Item getSelectedItem(){
        return inventory.getItem(selectedItemCode);
    }

    public void selectItem(String code){
        currentState.selectItem(code);
    }

    public void insertCoin(Coin coin) {
        currentState.insertCoin(coin);
    }

    public Item addItem(String code, String name, int price, int quantity){
        Item item = new Item(code, name, price);
        inventory.addItem(code, item, quantity);
        return item;
    }

    public void dispense(){
        currentState.dispense();
    }

    public void dispenseItem(){
        Item item = inventory.getItem(selectedItemCode);
        if(balance >= item.getPrice()){
            inventory.reduceStock(selectedItemCode);
            balance = balance-item.getPrice();
            if(balance > 0){
                // return change
            }
        }
        reset();
        setState(new IdleState(this));
    }

    public void reset(){
        selectedItemCode = null;
        balance=0;
    }

    public void refundBalance() {
        System.out.println("Refunding: " + balance);
        balance = 0;
    }

    public void setState(VendingMachineState state){
        this.currentState = state;
    }

    public void addBalance(int balance){
        this.balance +=balance;
    }

    public void setSelectedItemCode(String selectedItemCode) {
        this.selectedItemCode = selectedItemCode;
    }

    // Getters for states and inventory
    public Inventory getInventory() { return inventory; }
    public int getBalance() { return balance; }
}
