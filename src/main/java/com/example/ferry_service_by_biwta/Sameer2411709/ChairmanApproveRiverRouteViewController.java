package com.example.ferry_service_by_biwta.Sameer2411709;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class ChairmanApproveRiverRouteViewController {

    @FXML private TextField routeIdTextField;
    @FXML private TextField originTextField;
    @FXML private TextField destinationTextField;
    @FXML private TextField distanceTextField;

    @FXML private TableView<RiverRoute> routeTableView;
    @FXML private TableColumn<RiverRoute, String> routeIdCol;
    @FXML private TableColumn<RiverRoute, String> originCol;
    @FXML private TableColumn<RiverRoute, String> destCol;
    @FXML private TableColumn<RiverRoute, Double> distCol;
    @FXML private TableColumn<RiverRoute, String> statusCol;

    private ArrayList<RiverRoute> routeList;

    public void initialize() {
        routeList = new ArrayList<RiverRoute>();

        routeIdCol.setCellValueFactory(new PropertyValueFactory<RiverRoute, String>("routeId"));
        originCol.setCellValueFactory(new PropertyValueFactory<RiverRoute, String>("originTerminal"));
        destCol.setCellValueFactory(new PropertyValueFactory<RiverRoute, String>("destinationTerminal"));
        distCol.setCellValueFactory(new PropertyValueFactory<RiverRoute, Double>("distanceKm"));
        statusCol.setCellValueFactory(new PropertyValueFactory<RiverRoute, String>("approvalStatus"));
    }

    @FXML
    public void proposeRouteButtonOnAction(ActionEvent event) {
    }

    @FXML
    public void approveSelectedRouteButtonOnAction(ActionEvent event) {
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("BIWTAChairmanDashboard.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}