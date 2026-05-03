package org.example.shoppingsystem.ui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/org/example/shoppingsystem/login-view.fxml"));
        Scene scene = new Scene(loader.load());
        stage.setTitle("FreshMart - Online Grocery");
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.setMinWidth(800);
        stage.setMinHeight(550);
        stage.show();
    }
}
