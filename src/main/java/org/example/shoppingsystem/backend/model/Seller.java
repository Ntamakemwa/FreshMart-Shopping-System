package org.example.shoppingsystem.backend.model;

import org.example.shoppingsystem.backend.exception.InsufficientFundsException;
import java.util.HashSet;
import java.util.Set;

public class Seller extends User {
    private Set<String> catalog = new HashSet<>();
    private double balance;
    private double rating;

    public Seller(String name, double initialBalance, double rating) {
        super(name);
        this.balance = initialBalance;
        this.rating = rating;
    }

    public void addToCatalog(String itemName) { catalog.add(itemName); }
    public double getBalance() { return balance; }
    public void addToBalance(double amount) { this.balance += amount; }
    public double getRating() { return rating; }
    public Set<String> getCatalog() { return catalog; }

    public void deductFromBalance(double amount) throws InsufficientFundsException {
        if (amount > this.balance)
            throw new InsufficientFundsException("Insufficient funds for seller " + getName());
        this.balance -= amount;
    }

    @Override
    public void identifyRole() {
        System.out.println("Role: Seller | Name: " + getName() + " | Rating: " + rating);
    }
}