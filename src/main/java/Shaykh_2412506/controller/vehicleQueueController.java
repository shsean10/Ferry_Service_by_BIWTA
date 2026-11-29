package Shaykh_2412506.controller;


import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import javafx.stage.Stage;

import java.io.IOException;

public class vehicleQueueController
{
    @javafx.fxml.FXML
    private ComboBox<String> priorityRankCB;
    @javafx.fxml.FXML
    private Button applyButton;
    @javafx.fxml.FXML
    private Button backToHomeButton;
    @javafx.fxml.FXML
    private CheckBox isEmergencyCB;
    @javafx.fxml.FXML
    private TextField plateNoTF;
    @javafx.fxml.FXML
    private TextField vehicleTypeTF;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleApplyButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleBackToHomeButton(ActionEvent actionEvent) {
    }
}