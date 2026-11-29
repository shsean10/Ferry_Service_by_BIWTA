package com.example.ferry_service_by_biwta.Sameer2411709;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SARHeadDashboardController {

    private void switchScene(ActionEvent event, String fxmlFileName) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(fxmlFileName));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void sarHeadLogEmergencyIncidentViewOnAction(ActionEvent event) {
        switchScene(event, "SARHeadLogEmergencyIncidentView.fxml");
    }

    @FXML
    public void sarHeadDispatchRescueBoatViewOnAction(ActionEvent event) {
        switchScene(event, "SARHeadDispatchRescueBoatView.fxml");
    }

    @FXML
    public void sarHeadBroadcastWarningAlarmViewOnAction(ActionEvent event) {
        switchScene(event, "SARHeadBroadcastWarningAlarmView.fxml");
    }

    @FXML
    public void sarHeadUpdateCasualtyCountsViewOnAction(ActionEvent event) {
        switchScene(event, "SARHeadUpdateCasualtyCountsView.fxml");
    }

    @FXML
    public void sarHeadAlertTerminalHospitalViewOnAction(ActionEvent event) {
        switchScene(event, "SARHeadAlertTerminalHospitalView.fxml");
    }

    @FXML
    public void sarHeadLogSupplyDropViewOnAction(ActionEvent event) {
        switchScene(event, "SARHeadLogSupplyDropView.fxml");
    }

    @FXML
    public void sarHeadDamageAssessmentViewOnAction(ActionEvent event) {
        switchScene(event, "SARHeadDamageAssessmentView.fxml");
    }

    @FXML
    public void sarHeadCloseMissionViewOnAction(ActionEvent event) {
        switchScene(event, "SARHeadCloseMissionView.fxml");
    }

    @FXML
    public void signOutButtonOnAction(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}