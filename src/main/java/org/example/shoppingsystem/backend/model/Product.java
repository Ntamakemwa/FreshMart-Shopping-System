package org.example.shoppingsystem.backend.model;

import org.example.shoppingsystem.backend.exception.StockException;

public class Product {
    private String item;
    private double price;
    private int stock;
    private String sellerName;

    public Product(String item, double price, int stock, String sellerName) {
        this.item = item;
        this.price = price;
        this.stock = stock;
        this.sellerName = sellerName;
    }

    public String getItem() { return item; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
    public String getSellerName() { return sellerName; }
    public void setStock(int stock) { this.stock = stock; }

    public void checkAndReduceStock(int amount) throws StockException {
        if (amount <= 0) throw new IllegalArgumentException("Quantity must be positive!");
        if (this.stock < amount) throw new StockException("Insufficient stock for " + item);
        this.stock -= amount;
    }

    @Override
    public String toString() {
        return item + " - $" + price + " (" + stock + " in stock) | Seller: " + sellerName;
    }
}
