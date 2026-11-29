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

public class SARHeadDispatchRescueBoatViewController {

    @FXML private TextField boatIdTextField;
    @FXML private TextField boatNameTextField;
    @FXML private TextField missionIdTextField;
    @FXML private TextField crewCountTextField;
    @FXML private DatePicker dispatchDatePicker;
    @FXML private ComboBox<String> statusComboBox;

    @FXML private TableView<RescueBoat> boatTableView;
    @FXML private TableColumn<RescueBoat, String> boatIdCol;
    @FXML private TableColumn<RescueBoat, String> boatNameCol;
    @FXML private TableColumn<RescueBoat, String> missionIdCol;
    @FXML private TableColumn<RescueBoat, Integer> crewCol;
    @FXML private TableColumn<RescueBoat, LocalDate> dateCol;
    @FXML private TableColumn<RescueBoat, String> statusCol;

    private ArrayList<RescueBoat> boatList;

    public void initialize() {
        boatList = new ArrayList<RescueBoat>();
        statusComboBox.getItems().addAll("Dispatched", "On Site", "Returned");

        boatIdCol.setCellValueFactory(new PropertyValueFactory<RescueBoat, String>("boatId"));
        boatNameCol.setCellValueFactory(new PropertyValueFactory<RescueBoat, String>("boatName"));
        missionIdCol.setCellValueFactory(new PropertyValueFactory<RescueBoat, String>("assignedMissionId"));
        crewCol.setCellValueFactory(new PropertyValueFactory<RescueBoat, Integer>("crewCount"));
        dateCol.setCellValueFactory(new PropertyValueFactory<RescueBoat, LocalDate>("dispatchDate"));
        statusCol.setCellValueFactory(new PropertyValueFactory<RescueBoat, String>("status"));
    }

    @FXML
    public void dispatchBoatButtonOnAction(ActionEvent event) {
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