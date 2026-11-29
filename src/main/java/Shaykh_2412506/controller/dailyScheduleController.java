package Shaykh_2412506.controller;

import Shaykh_2412506.User.trip;
import Shaykh_2412506.nonUser.berth;
import javafx.scene.control.*;
import javafx.event.ActionEvent;

public class dailyScheduleController
{
    @javafx.fxml.FXML
    private TextField destinationTF;
    @javafx.fxml.FXML
    private TableColumn<trip, String> tripIdCol;
    @javafx.fxml.FXML
    private TableColumn<trip, String> departureDateCol;
    @javafx.fxml.FXML
    private TextField berthTF;
    @javafx.fxml.FXML
    private TextField ferryIdTF;
    @javafx.fxml.FXML
    private Button backToHomeButton;
    @javafx.fxml.FXML
    private TableColumn<trip,String> statusCol;
    @javafx.fxml.FXML
    private TableColumn<trip,String> ferryIdCol;
    @javafx.fxml.FXML
    private TableColumn<trip, String> destinationCol;
    @javafx.fxml.FXML
    private TextField tripIdTF;
    @javafx.fxml.FXML
    private TableView<trip> tripTableView;
    @javafx.fxml.FXML
    private TextField statusTF;
    @javafx.fxml.FXML
    private TableColumn<berth, String> berthCol;
    @javafx.fxml.FXML
    private DatePicker departureDateDP;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleBackToHomeButton(ActionEvent actionEvent) {
    }
}