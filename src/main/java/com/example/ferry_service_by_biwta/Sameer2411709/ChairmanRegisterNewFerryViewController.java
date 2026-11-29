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
import java.time.LocalDate;
import java.util.ArrayList;

public class ChairmanRegisterNewFerryViewController {

    @FXML private TextField ferryIdTextField;
    @FXML private ComboBox<String> vesselClassComboBox;
    @FXML private TextField maxPassengerCapTextField;
    @FXML private TextField maxVehicleCapTextField;
    @FXML private TextField maxWeightTonsTextField;
    @FXML private ComboBox<String> statusComboBox;
    @FXML private DatePicker certificateExpiryPicker;
    @FXML private DatePicker lastMaintenanceDatePicker;

    @FXML private TableView<Ferry> ferryTableView;
    @FXML private TableColumn<Ferry, String> ferryIdCol;
    @FXML private TableColumn<Ferry, String> vesselClassCol;
    @FXML private TableColumn<Ferry, Integer> maxPassCol;
    @FXML private TableColumn<Ferry, Integer> maxVehCol;
    @FXML private TableColumn<Ferry, Double> maxWeightCol;
    @FXML private TableColumn<Ferry, String> statusCol;
    @FXML private TableColumn<Ferry, LocalDate> certExpiryCol;
    @FXML private TableColumn<Ferry, LocalDate> lastMaintCol;

    private ArrayList<Ferry> ferryList;

    public void initialize() {
        ferryList = new ArrayList<Ferry>();
        vesselClassComboBox.getItems().addAll("Ro-Ro Ferry", "Passenger Launch", "Utility Ferry");
        statusComboBox.getItems().addAll("Active", "Under Maintenance", "Suspended");

        ferryIdCol.setCellValueFactory(new PropertyValueFactory<Ferry, String>("ferryId"));
        vesselClassCol.setCellValueFactory(new PropertyValueFactory<Ferry, String>("vesselClass"));
        maxPassCol.setCellValueFactory(new PropertyValueFactory<Ferry, Integer>("maxPassengerCapacity"));
        maxVehCol.setCellValueFactory(new PropertyValueFactory<Ferry, Integer>("maxVehicleCapacity"));
        maxWeightCol.setCellValueFactory(new PropertyValueFactory<Ferry, Double>("maxWeightTons"));
        statusCol.setCellValueFactory(new PropertyValueFactory<Ferry, String>("status"));
        certExpiryCol.setCellValueFactory(new PropertyValueFactory<Ferry, LocalDate>("certificateExpiry"));
        lastMaintCol.setCellValueFactory(new PropertyValueFactory<Ferry, LocalDate>("lastMaintenanceDate"));

        loadFerriesFromFile();
    }

    @FXML
    public void registerFerryButtonOnAction(ActionEvent event) {
        if (ferryIdTextField.getText().isEmpty() || vesselClassComboBox.getValue() == null
                || maxPassengerCapTextField.getText().isEmpty() || maxVehicleCapTextField.getText().isEmpty()
                || maxWeightTonsTextField.getText().isEmpty() || statusComboBox.getValue() == null
                || certificateExpiryPicker.getValue() == null || lastMaintenanceDatePicker.getValue() == null) {
            showAlert(Alert.AlertType.ERROR, "Please fill in all fields.");
            return;
        }

        int maxPax = Integer.parseInt(maxPassengerCapTextField.getText());
        int maxVeh = Integer.parseInt(maxVehicleCapTextField.getText());
        double maxTons = Double.parseDouble(maxWeightTonsTextField.getText());

        Ferry newFerry = new Ferry(
                ferryIdTextField.getText(),
                maxPax,
                maxVeh,
                maxTons,
                vesselClassComboBox.getValue(),
                statusComboBox.getValue(),
                certificateExpiryPicker.getValue(),
                lastMaintenanceDatePicker.getValue()
        );

        ferryList.add(newFerry);
        ferryTableView.getItems().add(newFerry);
        saveFerryToFile(newFerry);
        showAlert(Alert.AlertType.INFORMATION, "Ferry registered successfully!");
    }

    private void saveFerryToFile(Ferry ferry) {
        File f = new File("ferries.bin");
        try {
            FileOutputStream fos = new FileOutputStream(f, true);
            ObjectOutputStream oos;
            if (f.length() == 0) {
                oos = new ObjectOutputStream(fos);
            } else {
                oos = new AppendableObjectOutputStream(fos);
            }
            oos.writeObject(ferry);
            oos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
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
