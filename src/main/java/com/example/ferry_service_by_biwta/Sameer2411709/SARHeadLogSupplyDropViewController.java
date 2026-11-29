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

public class SARHeadLogSupplyDropViewController {

    @FXML private TextField dropIdTextField;
    @FXML private TextField missionIdTextField;
    @FXML private ComboBox<String> supplyTypeComboBox;
    @FXML private TextField quantityTextField;
    @FXML private DatePicker dropDatePicker;

    @FXML private TableView<SupplyDrop> supplyTableView;
    @FXML private TableColumn<SupplyDrop, String> dropIdCol;
    @FXML private TableColumn<SupplyDrop, String> missionIdCol;
    @FXML private TableColumn<SupplyDrop, String> supplyTypeCol;
    @FXML private TableColumn<SupplyDrop, Integer> quantityCol;
    @FXML private TableColumn<SupplyDrop, LocalDate> dateCol;

    private ArrayList<SupplyDrop> supplyList;

    public void initialize() {
        supplyList = new ArrayList<SupplyDrop>();
        supplyTypeComboBox.getItems().addAll("Life Jackets", "First Aid Kits", "Drinking Water & Food", "Emergency Fuel");

        dropIdCol.setCellValueFactory(new PropertyValueFactory<SupplyDrop, String>("dropId"));
        missionIdCol.setCellValueFactory(new PropertyValueFactory<SupplyDrop, String>("missionId"));
        supplyTypeCol.setCellValueFactory(new PropertyValueFactory<SupplyDrop, String>("supplyType"));
        quantityCol.setCellValueFactory(new PropertyValueFactory<SupplyDrop, Integer>("quantity"));
        dateCol.setCellValueFactory(new PropertyValueFactory<SupplyDrop, LocalDate>("dropDate"));
    }

    @FXML
    public void logSupplyDropButtonOnAction(ActionEvent event) {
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