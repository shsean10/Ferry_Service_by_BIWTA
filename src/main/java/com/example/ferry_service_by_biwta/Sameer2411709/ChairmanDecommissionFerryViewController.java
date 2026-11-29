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

public class ChairmanDecommissionFerryViewController {

    @FXML private TableView<Ferry> ferryTableView;
    @FXML private TableColumn<Ferry, String> ferryIdCol;
    @FXML private TableColumn<Ferry, String> vesselClassCol;
    @FXML private TableColumn<Ferry, Integer> maxPassCol;
    @FXML private TableColumn<Ferry, Double> maxWeightCol;
    @FXML private TableColumn<Ferry, String> statusCol;

    private ArrayList<Ferry> ferryList;

    public void initialize() {
        ferryList = new ArrayList<Ferry>();

        ferryIdCol.setCellValueFactory(new PropertyValueFactory<Ferry, String>("ferryId"));
        vesselClassCol.setCellValueFactory(new PropertyValueFactory<Ferry, String>("vesselClass"));
        maxPassCol.setCellValueFactory(new PropertyValueFactory<Ferry, Integer>("maxPassengerCapacity"));
        maxWeightCol.setCellValueFactory(new PropertyValueFactory<Ferry, Double>("maxWeightTons"));
        statusCol.setCellValueFactory(new PropertyValueFactory<Ferry, String>("status"));
    }

    @FXML
    public void decommissionButtonOnAction(ActionEvent event) {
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