package org.example.shoppingsystem.backend.service;

import org.example.shoppingsystem.backend.model.Buyer;
import org.example.shoppingsystem.backend.model.Seller;
import org.example.shoppingsystem.backend.model.Product;
import org.example.shoppingsystem.util.FileHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MarketplaceManager {
    private Map<String, Product> marketplace = new HashMap<>();
    private List<Seller> sellers = new ArrayList<>();
    private List<Buyer> buyers = new ArrayList<>();

    public MarketplaceManager() {
        initUsers();
        FileHandler.loadInventory(marketplace);
    }

    private void initUsers() {
        sellers = new ArrayList<>();
        buyers = new ArrayList<>();
    }

    public List<Buyer> getBuyers() { return buyers; }
    public List<Seller> getSellers() { return sellers; }
    public Collection<Product> getProducts() { return marketplace.values(); }
    public Map<String, Product> getMarketplace() { return marketplace; }

    public void addProduct(String name, double price, int stock, String sellerName) {
        marketplace.put(name, new Product(name, price, stock, sellerName));
        FileHandler.saveInventory(marketplace);
    }

    public boolean removeProduct(String name) {
        if (marketplace.remove(name) != null) {
            FileHandler.saveInventory(marketplace);
            return true;
        }
        return false;
    }

    public Product searchProduct(String name) {
        return marketplace.get(name);
    }

    public List<Product> getSortedProducts() {
        List<Product> list = new ArrayList<>(marketplace.values());
        list.sort(Comparator.comparing(Product::getItem));
        return list;
    }

    public String buy(Buyer buyer, String productName, int quantity) {
        Product product = marketplace.get(productName);
        if (product == null) return "ERROR: Product not found!";

        String sellerName = product.getSellerName();
        Seller seller = sellers.stream()
                .filter(s -> s.getName().equalsIgnoreCase(sellerName))
                .findFirst()
                .orElse(new Seller(sellerName, 0, 0));

        String result = Order.placeOrder(buyer, seller, product, quantity);
        if (result.startsWith("SUCCESS")) {
            FileHandler.logTransaction(buyer.getName() + " bought "
                    + quantity + " " + productName + " from " + sellerName);
            FileHandler.saveInventory(marketplace);
        }
        return result;
    }

    public List<String> getLogs() {
        return FileHandler.readLog();
    }
}