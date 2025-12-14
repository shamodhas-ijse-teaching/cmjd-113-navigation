package lk.ijse.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class PageOneController {

    @FXML
    private AnchorPane ancPageOne;

    @FXML
    void goToPageTwoOnAction(ActionEvent event) {
        try {
            // 1
            // Inside one stage (window) we can load multiple scenes (navigations)
            // ancPageOne.getChildren().clear();
            // AnchorPane pageTwo = FXMLLoader.load(getClass().getResource("/lk/ijse/PageTwo.fxml"));
            // ancPageOne.getChildren().add(pageTwo);

            // 2
            // stage (Window) to stage navigation
            AnchorPane pageTwo = FXMLLoader.load(getClass().getResource("/lk/ijse/PageTwo.fxml"));

            Stage stage = new Stage();
            Scene scene = new Scene(pageTwo);
            stage.setScene(scene);
            stage.show();

           Stage prevStage = (Stage) ancPageOne.getScene().getWindow();
           prevStage.close();


        } catch (Exception e) {
            new Alert(AlertType.ERROR, "Fail to load UI!").show();
            e.printStackTrace();
        }
    }

}
