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

public class ChairmanUpdateTicketFareViewController {

    @FXML private ComboBox<String> routeComboBox;
    @FXML private ComboBox<String> passengerClassComboBox;
    @FXML private TextField ticketFareTextField;
    @FXML private DatePicker effectiveDatePicker;

    @FXML private TableView<TariffMatrix> tariffTableView;
    @FXML private TableColumn<TariffMatrix, String> routeCol;
    @FXML private TableColumn<TariffMatrix, String> classCol;
    @FXML private TableColumn<TariffMatrix, Double> fareCol;
    @FXML private TableColumn<TariffMatrix, LocalDate> dateCol;

    private ArrayList<TariffMatrix> tariffList;

    public void initialize() {
        tariffList = new ArrayList<TariffMatrix>();
        routeComboBox.getItems().addAll("Aricha - Kazirhat", "Paturia - Daulatdia", "Chandpur - Shariatpur");
        passengerClassComboBox.getItems().addAll("Economy", "First Class", "VIP Cabin");

        routeCol.setCellValueFactory(new PropertyValueFactory<TariffMatrix, String>("routeName"));
        classCol.setCellValueFactory(new PropertyValueFactory<TariffMatrix, String>("passengerClass"));
        fareCol.setCellValueFactory(new PropertyValueFactory<TariffMatrix, Double>("ticketFare"));
        dateCol.setCellValueFactory(new PropertyValueFactory<TariffMatrix, LocalDate>("effectiveDate"));
    }

    @FXML
    public void saveTicketFareButtonOnAction(ActionEvent event) {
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