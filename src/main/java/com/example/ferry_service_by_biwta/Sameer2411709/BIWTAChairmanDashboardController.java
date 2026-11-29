package com.example.ferry_service_by_biwta.Sameer2411709;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class BIWTAChairmanDashboardController {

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
    public void chairmanRegisterNewFerryViewOnAction(ActionEvent event) {
        switchScene(event, "ChairmanRegisterNewFerryView.fxml");
    }

    @FXML
    public void chairmanUpdatePassengerLimitViewOnAction(ActionEvent event) {
        switchScene(event, "ChairmanUpdatePassengerLimitView.fxml");
    }

    @FXML
    public void chairmanUpdateTicketFareViewOnAction(ActionEvent event) {
        switchScene(event, "ChairmanUpdateTicketFareView.fxml");
    }

    @FXML
    public void chairmanApproveRiverRouteViewOnAction(ActionEvent event) {
        switchScene(event, "ChairmanApproveRiverRouteView.fxml");
    }

    @FXML
    public void chairmanAllocateDredgingBudgetViewOnAction(ActionEvent event) {
        switchScene(event, "ChairmanAllocateDredgingBudgetView.fxml");
    }

    @FXML
    public void chairmanDecommissionFerryViewOnAction(ActionEvent event) {
        switchScene(event, "ChairmanDecommissionFerryView.fxml");
    }

    @FXML
    public void chairmanPublishPolicyNoticeViewOnAction(ActionEvent event) {
        switchScene(event, "ChairmanPublishPolicyNoticeView.fxml");
    }

    @FXML
    public void chairmanRevenueSummaryViewOnAction(ActionEvent event) {
        switchScene(event, "ChairmanRevenueSummaryView.fxml");
    }

    @FXML
    public void signOutButtonOnAction(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}