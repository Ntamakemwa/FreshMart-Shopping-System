package org.example.shoppingsystem.ui.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.shoppingsystem.backend.model.Account;
import org.example.shoppingsystem.backend.model.Product;
import org.example.shoppingsystem.backend.service.MarketplaceManager;
import java.util.List;
import java.util.stream.Collectors;

public class SellerController {

    @FXML private Label welcomeLabel;
    @FXML private TextField productNameField;
    @FXML private TextField productPriceField;
    @FXML private TextField productStockField;
    @FXML private ListView<String> inventoryListView;
    @FXML private Label statusLabel;
    @FXML private Label totalProductsLabel;

    private final MarketplaceManager manager = new MarketplaceManager();
    private Account account;

    public void setAccount(Account account) {
        this.account = account;
        welcomeLabel.setText("Welcome, " + account.getName() + "!");
        refreshInventory();
    }

    @FXML
    public void initialize() {
        refreshInventory();
    }

    @FXML
    private void handleAddProduct() {
        String name = productNameField.getText().trim();
        String priceText = productPriceField.getText().trim();
        String stockText = productStockField.getText().trim();

        if (name.isEmpty() || priceText.isEmpty() || stockText.isEmpty()) {
            setStatus("Please fill all fields!", true);
            return;
        }
        try {
            double price = Double.parseDouble(priceText);
            int stock = Integer.parseInt(stockText);
            if (price <= 0 || stock < 0) throw new NumberFormatException();

            // Pass seller name from logged in account
            manager.addProduct(name, price, stock, account.getName());

            setStatus("Product added: " + name, false);
            clearFields();
            refreshInventory();
        } catch (NumberFormatException e) {
            setStatus("Invalid price or stock!", true);
        }
    }

    @FXML
    private void handleRemoveProduct() {
        String name = productNameField.getText().trim();
        if (name.isEmpty()) {
            setStatus("Enter product name!", true);
            return;
        }
        if (manager.removeProduct(name)) {
            setStatus("Removed: " + name, false);
            refreshInventory();
        } else {
            setStatus("Product not found!", true);
        }
    }

    @FXML
    private void handleLogout() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/org/example/shoppingsystem/login-view.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) welcomeLabel.getScene().getWindow();
            stage.setScene(scene);
            stage.setMaximized(true);
            stage.setTitle("FreshMart - Online Grocery");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void refreshInventory() {
        List<String> items = manager.getProducts()
                .stream().map(Product::toString)
                .collect(Collectors.toList());
        inventoryListView.setItems(FXCollections.observableArrayList(items));
        if (totalProductsLabel != null) {
            totalProductsLabel.setText(items.size() + " Products");
        }
    }

    private void clearFields() {
        productNameField.clear();
        productPriceField.clear();
        productStockField.clear();
    }

    private void setStatus(String msg, boolean isError) {
        statusLabel.setText(msg);
        statusLabel.setStyle(isError
                ? "-fx-text-fill: #e53e3e; -fx-font-weight: bold;"
                : "-fx-text-fill: #38a169; -fx-font-weight: bold;");
    }
}