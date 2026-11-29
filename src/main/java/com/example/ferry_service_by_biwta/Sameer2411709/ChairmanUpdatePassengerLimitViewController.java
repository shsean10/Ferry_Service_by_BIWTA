package com.example.ferry_service_by_biwta.Sameer2411709;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;

public class ChairmanUpdatePassengerLimitViewController {

    @FXML private TableView<Ferry> ferryTableView;
    @FXML private TableColumn<Ferry, String> ferryIdCol;
    @FXML private TableColumn<Ferry, String> vesselClassCol;
    @FXML private TableColumn<Ferry, Integer> maxPassCol;
    @FXML private TableColumn<Ferry, Integer> maxVehCol;
    @FXML private TableColumn<Ferry, String> statusCol;
    @FXML private TextField newLimitTextField;
    @FXML private ComboBox<String> ferryIdComboBox;

    private ArrayList<Ferry> ferryList;


    public void initialize() {
        ferryList = new ArrayList<Ferry>();

        ferryIdCol.setCellValueFactory(new PropertyValueFactory<Ferry, String>("ferryId"));
        vesselClassCol.setCellValueFactory(new PropertyValueFactory<Ferry, String>("vesselClass"));
        maxPassCol.setCellValueFactory(new PropertyValueFactory<Ferry, Integer>("maxPassengerCapacity"));
        maxVehCol.setCellValueFactory(new PropertyValueFactory<Ferry, Integer>("maxVehicleCapacity"));
        statusCol.setCellValueFactory(new PropertyValueFactory<Ferry, String>("status"));

        loadFerriesFromFile();
        for (Ferry f : ferryList) {
            ferryIdComboBox.getItems().add(f.getFerryId());
        }
    }

    @FXML
    public void updateLimitButtonOnAction(ActionEvent event) {
        String selectedId = ferryIdComboBox.getValue();
        if (selectedId == null || newLimitTextField.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Select a Ferry ID and enter a new passenger limit.");
            return;
        }

        int newLimit = Integer.parseInt(newLimitTextField.getText());
        for (Ferry f : ferryList) {
            if (f.getFerryId().equals(selectedId)) {
                f.setMaxPassengerCapacity(newLimit);
                break;
            }
        }

        saveAllFerriesToFile();
        ferryTableView.getItems().setAll(ferryList);
        showAlert(Alert.AlertType.INFORMATION, "Passenger limit updated!");
    }
    private void loadFerriesFromFile() {
        File f = new File("ferries.bin");
        if (!f.exists()) return;
        try {
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            while (true) {
                try {
                    ferryList.add((Ferry) ois.readObject());
                } catch (EOFException e) {
                    break;
                }
            }
            ois.close();
            ferryTableView.getItems().setAll(ferryList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void saveAllFerriesToFile() {
        try {
            FileOutputStream fos = new FileOutputStream("ferries.bin");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            for (Ferry ferry : ferryList) {
                oos.writeObject(ferry);
            }
            oos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void showAlert(Alert.AlertType type, String msg) {
        Alert alert = new Alert(type);
        alert.setContentText(msg);
        alert.showAndWait();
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