package Shaykh_2412506.controller;

import Shaykh_2412506.User.trip;
import javafx.scene.control.*;
import javafx.event.ActionEvent;

public class approveDepartureController
{
    @javafx.fxml.FXML
    private TableView <trip, String>departureClearanceTableView;
    @javafx.fxml.FXML
    private Button backToHomeButton;
    @javafx.fxml.FXML
    private TextArea manifestSummaryLabel;
    @javafx.fxml.FXML
    private TableColumn <trip, String>ferryIdCol;
    @javafx.fxml.FXML
    private TableColumn <trip, String>tripIdCol;
    @javafx.fxml.FXML
    private Label safetyChecklistStatusLabel;
    @javafx.fxml.FXML
    private Button approveButton;
    @javafx.fxml.FXML
    private Button rejectButton;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleRejectButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleBackToHomeButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleApproveButton(ActionEvent actionEvent) {
    }
}