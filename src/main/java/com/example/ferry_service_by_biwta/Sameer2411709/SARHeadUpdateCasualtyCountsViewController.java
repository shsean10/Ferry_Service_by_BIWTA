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

public class SARHeadUpdateCasualtyCountsViewController {

    @FXML private TableView<IncidentMission> incidentTableView;
    @FXML private TableColumn<IncidentMission, String> missionIdCol;
    @FXML private TableColumn<IncidentMission, String> ferryIdCol;
    @FXML private TableColumn<IncidentMission, String> locationCol;
    @FXML private TableColumn<IncidentMission, Integer> casualtyCol;
    @FXML private TableColumn<IncidentMission, Integer> rescuedCol;
    @FXML private TableColumn<IncidentMission, String> statusCol;

    @FXML private TextField casualtyTextField;
    @FXML private TextField rescuedTextField;

    private ArrayList<IncidentMission> missionList;

    public void initialize() {
        missionList = new ArrayList<IncidentMission>();

        missionIdCol.setCellValueFactory(new PropertyValueFactory<IncidentMission, String>("missionId"));
        ferryIdCol.setCellValueFactory(new PropertyValueFactory<IncidentMission, String>("ferryId"));
        locationCol.setCellValueFactory(new PropertyValueFactory<IncidentMission, String>("location"));
        casualtyCol.setCellValueFactory(new PropertyValueFactory<IncidentMission, Integer>("casualtyCount"));
        rescuedCol.setCellValueFactory(new PropertyValueFactory<IncidentMission, Integer>("rescuedCount"));
        statusCol.setCellValueFactory(new PropertyValueFactory<IncidentMission, String>("status"));
    }

    @FXML
    public void updateCasualtyButtonOnAction(ActionEvent event) {
    }

    @FXML
    public void backToDashboardButtonOnAction(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("SARHeadDashboard.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}