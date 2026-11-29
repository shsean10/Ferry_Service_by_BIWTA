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

public class SARHeadAlertTerminalHospitalViewController {

    @FXML private TextField alertIdTextField;
    @FXML private TextField hospitalNameTextField;
    @FXML private ComboBox<String> terminalComboBox;
    @FXML private TextField injuredCountTextField;
    @FXML private DatePicker alertDatePicker;
    @FXML private ComboBox<String> statusComboBox;

    @FXML private TableView<HospitalAlert> hospitalAlertTableView;
    @FXML private TableColumn<HospitalAlert, String> alertIdCol;
    @FXML private TableColumn<HospitalAlert, String> hospitalCol;
    @FXML private TableColumn<HospitalAlert, String> terminalCol;
    @FXML private TableColumn<HospitalAlert, Integer> injuredCol;
    @FXML private TableColumn<HospitalAlert, LocalDate> dateCol;
    @FXML private TableColumn<HospitalAlert, String> statusCol;

    private ArrayList<HospitalAlert> alertList;

    public void initialize() {
        alertList = new ArrayList<HospitalAlert>();
        terminalComboBox.getItems().addAll("Paturia Terminal", "Daulatdia Terminal", "Aricha Terminal", "Chandpur Terminal");
        statusComboBox.getItems().addAll("Alert Sent", "Ambulances Dispatched", "Patients Admitted");

        alertIdCol.setCellValueFactory(new PropertyValueFactory<HospitalAlert, String>("alertId"));
        hospitalCol.setCellValueFactory(new PropertyValueFactory<HospitalAlert, String>("hospitalName"));
        terminalCol.setCellValueFactory(new PropertyValueFactory<HospitalAlert, String>("terminalName"));
        injuredCol.setCellValueFactory(new PropertyValueFactory<HospitalAlert, Integer>("injuredCount"));
        dateCol.setCellValueFactory(new PropertyValueFactory<HospitalAlert, LocalDate>("alertDate"));
        statusCol.setCellValueFactory(new PropertyValueFactory<HospitalAlert, String>("status"));
    }

    @FXML
    public void sendHospitalAlertButtonOnAction(ActionEvent event) {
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