package Shaykh_2412506.controller;

import Shaykh_2412506.User.trip;
import Shaykh_2412506.nonUser.berth;
import Shaykh_2412506.nonUser.ferry;
import javafx.scene.control.*;
import javafx.event.ActionEvent;

public class berthAllocationController
{
    @javafx.fxml.FXML
    private Button backToHomeButton;
    @javafx.fxml.FXML
    private Label ferryDetailsLabel;
    @javafx.fxml.FXML
    private TableView<ferry> ferriesTableView;
    @javafx.fxml.FXML
    private TextField berthNoTF;
    @javafx.fxml.FXML
    private TableColumn <trip, String>availableBerthCol;
    @javafx.fxml.FXML
    private TableColumn<trip,String> incomingFerriesCol;
    @javafx.fxml.FXML
    private TableView<berth> berthsTableView;
    @javafx.fxml.FXML
    private Button assignBerthButton;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleBackToHomeButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleAssignBerthButton(ActionEvent actionEvent) {
    }
}