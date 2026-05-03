package org.example.shoppingsystem.backend.service;

import org.example.shoppingsystem.backend.model.Account;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AccountManager {
    private static final String ACCOUNTS_FILE = "accounts.txt";
    private List<Account> accounts = new ArrayList<>();

    public AccountManager() {
        loadAccounts();
    }

    public String register(String name, String email, String password, String role) {
        if (!email.contains("@") || !email.contains(".")) {
            return "ERROR: Invalid email! Must contain @ and .";
        }
        if (password.length() < 4) {
            return "ERROR: Password must be at least 4 characters!";
        }
        if (name.trim().isEmpty()) {
            return "ERROR: Name cannot be empty!";
        }
        for (Account a : accounts) {
            if (a.getEmail().equalsIgnoreCase(email)) {
                return "ERROR: Email already registered!";
            }
        }
        Account newAccount = new Account(name, email, password, role);
        accounts.add(newAccount);
        saveAccounts();
        return "SUCCESS";
    }

    public Account login(String email, String password) {
        if (!email.contains("@") || !email.contains(".")) {
            return null;
        }
        for (Account a : accounts) {
            if (a.getEmail().equalsIgnoreCase(email) &&
                    a.getPassword().equals(password)) {
                return a;
            }
        }
        return null;
    }

    private void saveAccounts() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ACCOUNTS_FILE))) {
            for (Account a : accounts) {
                writer.println(a.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Error saving accounts: " + e.getMessage());
        }
    }

    private void loadAccounts() {
        File file = new File(ACCOUNTS_FILE);
        if (!file.exists()) return;
        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                String line = reader.nextLine().trim();
                if (!line.isEmpty()) {
                    Account a = Account.fromFileString(line);
                    if (a != null) accounts.add(a);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading accounts: " + e.getMessage());
        }
    }

    public List<Account> getAccounts() { return accounts; }
}
