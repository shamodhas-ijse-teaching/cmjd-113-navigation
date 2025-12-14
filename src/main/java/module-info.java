module lk.ijse {
    requires javafx.controls;
    requires javafx.fxml;

    opens lk.ijse.controller to javafx.fxml;
    exports lk.ijse;
}
