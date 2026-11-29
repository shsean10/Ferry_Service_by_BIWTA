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

public class SARHeadDamageAssessmentViewController {

    @FXML private TextField assessmentIdTextField;
    @FXML private TextField ferryIdTextField;
    @FXML private ComboBox<String> severityComboBox;
    @FXML private TextField estimatedLossTextField;
    @FXML private DatePicker assessmentDatePicker;
    @FXML private TextField remarksTextField;

    @FXML private TableView<DamageAssessment> damageTableView;
    @FXML private TableColumn<DamageAssessment, String> assessmentIdCol;
    @FXML private TableColumn<DamageAssessment, String> ferryIdCol;
    @FXML private TableColumn<DamageAssessment, String> severityCol;
    @FXML private TableColumn<DamageAssessment, Double> lossCol;
    @FXML private TableColumn<DamageAssessment, LocalDate> dateCol;
    @FXML private TableColumn<DamageAssessment, String> remarksCol;

    private ArrayList<DamageAssessment> assessmentList;

    public void initialize() {
        assessmentList = new ArrayList<DamageAssessment>();
        severityComboBox.getItems().addAll("Minor", "Moderate", "Severe", "Total Loss");

        assessmentIdCol.setCellValueFactory(new PropertyValueFactory<DamageAssessment, String>("assessmentId"));
        ferryIdCol.setCellValueFactory(new PropertyValueFactory<DamageAssessment, String>("ferryId"));
        severityCol.setCellValueFactory(new PropertyValueFactory<DamageAssessment, String>("damageSeverity"));
        lossCol.setCellValueFactory(new PropertyValueFactory<DamageAssessment, Double>("estimatedLoss"));
        dateCol.setCellValueFactory(new PropertyValueFactory<DamageAssessment, LocalDate>("assessmentDate"));
        remarksCol.setCellValueFactory(new PropertyValueFactory<DamageAssessment, String>("remarks"));
    }

    @FXML
    public void saveAssessmentButtonOnAction(ActionEvent event) {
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