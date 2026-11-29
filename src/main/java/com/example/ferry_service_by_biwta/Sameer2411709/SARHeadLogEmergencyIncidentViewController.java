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
import java.time.LocalDate;
import java.util.ArrayList;

public class SARHeadLogEmergencyIncidentViewController {

    @FXML private TextField missionIdTextField;
    @FXML private TextField ferryIdTextField;
    @FXML private TextField locationTextField;
    @FXML private ComboBox<String> incidentTypeComboBox;
    @FXML private DatePicker incidentDatePicker;
    @FXML private ComboBox<String> statusComboBox;

    @FXML private TableView<IncidentMission> incidentTableView;
    @FXML private TableColumn<IncidentMission, String> missionIdCol;
    @FXML private TableColumn<IncidentMission, String> ferryIdCol;
    @FXML private TableColumn<IncidentMission, String> locationCol;
    @FXML private TableColumn<IncidentMission, String> typeCol;
    @FXML private TableColumn<IncidentMission, LocalDate> dateCol;
    @FXML private TableColumn<IncidentMission, String> statusCol;

    private ArrayList<IncidentMission> missionList;

    public void initialize() {
        missionList = new ArrayList<IncidentMission>();
        incidentTypeComboBox.getItems().addAll("Collision", "Grounding", "Engine Failure", "Storm Distress");
        statusComboBox.getItems().addAll("Active", "Rescue In Progress", "Closed");

        missionIdCol.setCellValueFactory(new PropertyValueFactory<IncidentMission, String>("missionId"));
        ferryIdCol.setCellValueFactory(new PropertyValueFactory<IncidentMission, String>("ferryId"));
        locationCol.setCellValueFactory(new PropertyValueFactory<IncidentMission, String>("location"));
        typeCol.setCellValueFactory(new PropertyValueFactory<IncidentMission, String>("incidentType"));
        dateCol.setCellValueFactory(new PropertyValueFactory<IncidentMission, LocalDate>("incidentDate"));
        statusCol.setCellValueFactory(new PropertyValueFactory<IncidentMission, String>("status"));
    }

    @FXML
    public void logIncidentButtonOnAction(ActionEvent event) {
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