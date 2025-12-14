package lk.ijse.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.AnchorPane;

public class PageOneController {

    @FXML
    private AnchorPane ancPageOne;

    @FXML
    void goToPageTwoOnAction(ActionEvent event) {
        try {
            // Inside one stage we can load multiple scenes (navigations)
            ancPageOne.getChildren().clear();
            AnchorPane pageTwo = FXMLLoader.load(getClass().getResource("/lk/ijse/PageTwo.fxml"));
            ancPageOne.getChildren().add(pageTwo);

        } catch (Exception e) {
            new Alert(AlertType.ERROR, "Fail to load UI!").show();
            e.printStackTrace();
        }
    }

}
