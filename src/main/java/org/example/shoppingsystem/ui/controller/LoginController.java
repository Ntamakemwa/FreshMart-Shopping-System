package org.example.shoppingsystem.ui.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import org.example.shoppingsystem.backend.model.Account;
import org.example.shoppingsystem.backend.service.AccountManager;
import org.example.shoppingsystem.ui.CartCanvas;

public class LoginController {

    @FXML private TextField emailField;
    @FXML private StackPane cartPane;
    @FXML private PasswordField passwordField;
    @FXML private TextField nameField;
    @FXML private ComboBox<String> roleComboBox;
    @FXML private Label messageLabel;
    @FXML private Label titleLabel;

    private final AccountManager accountManager = new AccountManager();
    private boolean isLoginMode = true;

    @FXML
    public void initialize() {
        roleComboBox.getItems().addAll("Buyer", "Seller");
        roleComboBox.setValue("Buyer");
        nameField.setVisible(false);
        roleComboBox.setVisible(false);
        CartCanvas cart = new CartCanvas();
        cartPane.getChildren().add(cart);
    }

    @FXML
    private void handleLogin() {
        String email = emailField.getText().trim();
        String password = passwordField.getText().trim();

        if (email.isEmpty() || password.isEmpty()) {
            setMessage("Please fill all fields!", true);
            passwordField.clear();
            return;
        }

        if (!email.contains("@") || !email.contains(".")) {
            setMessage("Invalid email! Must contain @ and .", true);
            passwordField.clear();
            return;
        }

        Account account = accountManager.login(email, password);
        if (account != null) {
            setMessage("Welcome back, " + account.getName() + "!", false);
            openDashboard(account);
        } else {
            setMessage("Wrong email or password!", true);
            passwordField.clear();
        }
    }



    @FXML
    private void handleRegister() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String password = passwordField.getText().trim();
        String role = roleComboBox.getValue();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            setMessage("Please fill all fields!", true);
            return;
        }

        String result = accountManager.register(name, email, password, role);
        if (result.equals("SUCCESS")) {
            setMessage("Account created! Please login.", false);
            switchToLogin();
        } else {
            setMessage(result.replace("ERROR: ", ""), true);
        }
    }

    @FXML
    private void switchToRegister() {
        isLoginMode = false;
        titleLabel.setText("Create Account");
        nameField.setVisible(true);
        roleComboBox.setVisible(true);
        messageLabel.setText("");
    }

    @FXML
    private void switchToLogin() {
        isLoginMode = true;
        titleLabel.setText("Login");
        nameField.setVisible(false);
        roleComboBox.setVisible(false);
        messageLabel.setText("");
    }

    private void openDashboard(Account account) {
        try {
            String fxml = account.getRole().equals("Seller")
                    ? "/org/example/shoppingsystem/seller-view.fxml"
                    : "/org/example/shoppingsystem/buyer-view.fxml";

            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
            Scene scene = new Scene(loader.load(), 900, 650);

            if (account.getRole().equals("Seller")) {
                SellerController controller = loader.getController();
                controller.setAccount(account);
            } else {
                BuyerController controller = loader.getController();
                controller.setAccount(account);
            }

            Stage stage = (Stage) emailField.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Welcome " + account.getName());
        } catch (Exception e) {
            setMessage("Error loading dashboard!", true);
            e.printStackTrace();
        }
    }

    private void setMessage(String msg, boolean isError) {
        messageLabel.setText(msg);
        messageLabel.setStyle(isError
                ? "-fx-text-fill: #e53e3e; -fx-font-weight: bold;"
                : "-fx-text-fill: #38a169; -fx-font-weight: bold;");
    }
}
