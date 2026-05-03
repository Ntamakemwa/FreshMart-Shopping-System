package org.example.shoppingsystem.util;

import org.example.shoppingsystem.backend.model.Product;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class FileHandler {
    private static final String INVENTORY_FILE = "inventory.txt";
    private static final String LOG_FILE = "transactions.txt";

    public static void saveInventory(Map<String, Product> marketplace) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(INVENTORY_FILE))) {
            for (Product p : marketplace.values()) {
                writer.println(p.getItem() + "," + p.getPrice() + "," + p.getStock() + "," + p.getSellerName());
            }
        } catch (IOException e) {
            System.out.println("Error saving inventory: " + e.getMessage());
        }
    }

    public static void loadInventory(Map<String, Product> marketplace) {
        File file = new File(INVENTORY_FILE);
        if (!file.exists()) return;
        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                String line = reader.nextLine().trim();
                if (line.isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length >= 4) {
                    String name = data[0];
                    double price = Double.parseDouble(data[1]);
                    int stock = Integer.parseInt(data[2]);
                    String sellerName = data[3];
                    marketplace.put(name, new Product(name, price, stock, sellerName));
                } else if (data.length == 3) {
                    String name = data[0];
                    double price = Double.parseDouble(data[1]);
                    int stock = Integer.parseInt(data[2]);
                    marketplace.put(name, new Product(name, price, stock, "Unknown"));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading inventory: " + e.getMessage());
        }
    }

    public static void logTransaction(String entry) {
        try (PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter(LOG_FILE, true)))) {
            out.println("[" + new Date() + "] " + entry);
        } catch (IOException e) {
            System.out.println("Error logging transaction: " + e.getMessage());
        }
    }

    public static List<String> readLog() {
        List<String> logs = new ArrayList<>();
        File file = new File(LOG_FILE);
        if (!file.exists()) return logs;
        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) logs.add(reader.nextLine());
        } catch (IOException e) {
            System.out.println("Error reading log: " + e.getMessage());
        }
        return logs;
    }
}
