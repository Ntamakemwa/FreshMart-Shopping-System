package org.example.shoppingsystem.backend.service;

import org.example.shoppingsystem.backend.exception.InsufficientFundsException;
import org.example.shoppingsystem.backend.exception.StockException;
import org.example.shoppingsystem.backend.model.Buyer;
import org.example.shoppingsystem.backend.model.Product;
import org.example.shoppingsystem.backend.model.Seller;

public class Order {
    public static String placeOrder(Buyer buyer, Seller seller, Product product, int quantity) {
        if (quantity <= 0)
            return "ERROR: Quantity must be positive!";

        double totalCost = product.getPrice() * quantity;

        try {
            buyer.deductFromBalance(totalCost);
            seller.addToBalance(totalCost);
            product.checkAndReduceStock(quantity);
            buyer.recordPurchase(product.getItem() + " x" + quantity + " from " + seller.getName());
            seller.addToCatalog(product.getItem());
            return "SUCCESS: " + buyer.getName() + " bought " + quantity + "x " + product.getItem()
                    + " for $" + totalCost + " from " + seller.getName();
        } catch (InsufficientFundsException e) {
            return "FINANCIAL ERROR: " + e.getMessage();
        } catch (StockException e) {
            return "STOCK ERROR: " + e.getMessage();
        } catch (Exception e) {
            return "SYSTEM ERROR: " + e.getMessage();
        }
    }
}
