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

public class ChairmanAllocateDredgingBudgetViewController {

    @FXML private TextField budgetIdTextField;
    @FXML private ComboBox<String> riverChannelComboBox;
    @FXML private TextField amountTextField;
    @FXML private DatePicker allocationDatePicker;
    @FXML private ComboBox<String> statusComboBox;

    @FXML private TableView<DredgingBudget> budgetTableView;
    @FXML private TableColumn<DredgingBudget, String> budgetIdCol;
    @FXML private TableColumn<DredgingBudget, String> channelCol;
    @FXML private TableColumn<DredgingBudget, Double> amountCol;
    @FXML private TableColumn<DredgingBudget, LocalDate> dateCol;
    @FXML private TableColumn<DredgingBudget, String> statusCol;

    private ArrayList<DredgingBudget> budgetList;

    public void initialize() {
        budgetList = new ArrayList<DredgingBudget>();
        riverChannelComboBox.getItems().addAll("Padma Channel", "Jamuna Channel", "Meghna Channel", "Buriganga Channel");
        statusComboBox.getItems().addAll("Approved", "Disbursed", "In Progress");

        budgetIdCol.setCellValueFactory(new PropertyValueFactory<DredgingBudget, String>("budgetId"));
        channelCol.setCellValueFactory(new PropertyValueFactory<DredgingBudget, String>("riverChannel"));
        amountCol.setCellValueFactory(new PropertyValueFactory<DredgingBudget, Double>("allocatedAmount"));
        dateCol.setCellValueFactory(new PropertyValueFactory<DredgingBudget, LocalDate>("allocationDate"));
        statusCol.setCellValueFactory(new PropertyValueFactory<DredgingBudget, String>("status"));
    }

    @FXML
    public void allocateBudgetButtonOnAction(ActionEvent event) {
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