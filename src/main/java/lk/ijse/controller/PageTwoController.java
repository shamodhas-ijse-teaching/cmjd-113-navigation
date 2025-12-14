package lk.ijse.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.AnchorPane;

public class PageTwoController {

    @FXML
    private AnchorPane ancPageTwo;

    @FXML
    void goToHomeOnAction(ActionEvent event) {
        try {
            ancPageTwo.getChildren().clear();
            AnchorPane pageTwo = FXMLLoader.load(getClass().getResource("/lk/ijse/PageOne.fxml"));
            ancPageTwo.getChildren().add(pageTwo);

        } catch (Exception e) {
            new Alert(AlertType.ERROR, "Fail to load UI!").show();
            e.printStackTrace();
        }
    }

}
