package org.example.shoppingsystem.ui.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.shoppingsystem.backend.model.Account;
import org.example.shoppingsystem.backend.model.Buyer;
import org.example.shoppingsystem.backend.model.Product;
import org.example.shoppingsystem.backend.service.MarketplaceManager;
import java.util.List;
import java.util.stream.Collectors;
public class BuyerController {

    @FXML private Label welcomeLabel;
    @FXML private ListView<String> productListView;
    @FXML private TextField buyProductField;
    @FXML private TextField buyQuantityField;
    @FXML private ListView<String> historyListView;
    @FXML private Label statusLabel;
    @FXML private TextField searchField;

    private final MarketplaceManager manager = new MarketplaceManager();
    private Account account;
    private Buyer buyer;

    public void setAccount(Account account) {
        this.account = account;
        this.buyer = new Buyer(account.getName(), 99999.0);
        welcomeLabel.setText("Welcome, " + account.getName() + "!");
        refreshProducts();
    }

    @FXML
    public void initialize() {
        refreshProducts();
    }

    @FXML
    private void handleBuy() {
        String productName = buyProductField.getText().trim();
        String qtyText = buyQuantityField.getText().trim();

        if (productName.isEmpty() || qtyText.isEmpty()) {
            setStatus("Please fill all fields!", true);
            return;
        }
        try {
            int qty = Integer.parseInt(qtyText);
            String result = manager.buy(buyer, productName, qty);
            boolean success = result.startsWith("SUCCESS");
            setStatus(result, !success);
            if (success) {
                refreshProducts();
                refreshHistory();
            }
        } catch (NumberFormatException e) {
            setStatus("Invalid quantity!", true);
        }
    }

    @FXML
    private void handleSearch() {
        String name = searchField.getText().trim();
        if (name.isEmpty()) { refreshProducts(); return; }
        Product p = manager.searchProduct(name);
        if (p != null) {
            productListView.setItems(FXCollections.observableArrayList(p.toString()));
            setStatus("Found: " + p.getItem(), false);
        } else {
            setStatus("Product not found!", true);
        }
    }

    @FXML
    private void handleSort() {
        List<String> sorted = manager.getSortedProducts()
                .stream().map(Product::toString)
                .collect(Collectors.toList());
        productListView.setItems(FXCollections.observableArrayList(sorted));
        setStatus("Sorted A-Z", false);
    }

    @FXML
    private void handleLogout() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/org/example/shoppingsystem/login-view.fxml"));
            Scene scene = new Scene(loader.load(), 900, 650);
            Stage stage = (Stage) welcomeLabel.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Marketplace Login");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void refreshProducts() {
        List<String> items = manager.getProducts()
                .stream().map(Product::toString)
                .collect(Collectors.toList());
        productListView.setItems(FXCollections.observableArrayList(items));
    }

    private void refreshHistory() {
        historyListView.setItems(FXCollections.observableArrayList(buyer.getHistory()));
    }

    private void setStatus(String msg, boolean isError) {
        statusLabel.setText(msg);
        statusLabel.setStyle(isError
                ? "-fx-text-fill: #e53e3e; -fx-font-weight: bold;"
                : "-fx-text-fill: #38a169; -fx-font-weight: bold;");
    }
}
