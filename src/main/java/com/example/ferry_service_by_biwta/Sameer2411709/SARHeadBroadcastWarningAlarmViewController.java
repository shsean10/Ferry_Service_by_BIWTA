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

public class SARHeadBroadcastWarningAlarmViewController {

    @FXML private TextField alarmIdTextField;
    @FXML private ComboBox<String> riverZoneComboBox;
    @FXML private ComboBox<String> signalLevelComboBox;
    @FXML private DatePicker broadcastDatePicker;
    @FXML private TextArea messageTextArea;

    @FXML private TableView<WarningAlarm> alarmTableView;
    @FXML private TableColumn<WarningAlarm, String> alarmIdCol;
    @FXML private TableColumn<WarningAlarm, String> zoneCol;
    @FXML private TableColumn<WarningAlarm, String> signalCol;
    @FXML private TableColumn<WarningAlarm, LocalDate> dateCol;
    @FXML private TableColumn<WarningAlarm, String> messageCol;

    private ArrayList<WarningAlarm> alarmList;

    public void initialize() {
        alarmList = new ArrayList<WarningAlarm>();
        riverZoneComboBox.getItems().addAll("Padma Estuary", "Jamuna Channel", "Meghna River", "Chandpur Terminal");
        signalLevelComboBox.getItems().addAll("Signal 1 - Caution", "Signal 2 - Danger", "Signal 3 - Suspend All Ferries");

        alarmIdCol.setCellValueFactory(new PropertyValueFactory<WarningAlarm, String>("alarmId"));
        zoneCol.setCellValueFactory(new PropertyValueFactory<WarningAlarm, String>("riverZone"));
        signalCol.setCellValueFactory(new PropertyValueFactory<WarningAlarm, String>("signalLevel"));
        dateCol.setCellValueFactory(new PropertyValueFactory<WarningAlarm, LocalDate>("broadcastDate"));
        messageCol.setCellValueFactory(new PropertyValueFactory<WarningAlarm, String>("message"));
    }

    @FXML
    public void broadcastAlarmButtonOnAction(ActionEvent event) {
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