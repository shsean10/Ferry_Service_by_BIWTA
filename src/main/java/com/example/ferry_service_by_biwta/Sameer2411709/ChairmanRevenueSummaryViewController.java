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

public class ChairmanRevenueSummaryViewController {

    @FXML private ComboBox<String> routeFilterComboBox;
    @FXML private TableView<RevenueRecord> revenueTableView;
    @FXML private TableColumn<RevenueRecord, String> recordIdCol;
    @FXML private TableColumn<RevenueRecord, String> routeCol;
    @FXML private TableColumn<RevenueRecord, Integer> ticketsCol;
    @FXML private TableColumn<RevenueRecord, Double> revenueCol;
    @FXML private TableColumn<RevenueRecord, LocalDate> dateCol;
    @FXML private Label totalRevenueLabel;

    private ArrayList<RevenueRecord> revenueList;

    public void initialize() {
        revenueList = new ArrayList<RevenueRecord>();
        routeFilterComboBox.getItems().addAll("All Routes", "Paturia - Daulatdia", "Aricha - Kazirhat", "Chandpur - Shariatpur");
        routeFilterComboBox.setValue("All Routes");

        recordIdCol.setCellValueFactory(new PropertyValueFactory<RevenueRecord, String>("recordId"));
        routeCol.setCellValueFactory(new PropertyValueFactory<RevenueRecord, String>("routeName"));
        ticketsCol.setCellValueFactory(new PropertyValueFactory<RevenueRecord, Integer>("ticketsSold"));
        revenueCol.setCellValueFactory(new PropertyValueFactory<RevenueRecord, Double>("totalRevenue"));
        dateCol.setCellValueFactory(new PropertyValueFactory<RevenueRecord, LocalDate>("recordDate"));
    }

    @FXML
    public void filterButtonOnAction(ActionEvent event) {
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