module org.example.shoppingsystem {
    requires javafx.controls;
    requires javafx.fxml;
    opens org.example.shoppingsystem.ui to javafx.fxml;
    opens org.example.shoppingsystem.ui.controller to javafx.fxml;
    exports org.example.shoppingsystem.ui;
}