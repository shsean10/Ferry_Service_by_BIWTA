package SEAN_2412489.HeadOfMaintenance;

import SEAN_2412489.nonUser.DataStore;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Optional;

public class HeadOfMaintenanceDashboardController {

    @FXML private Label welcomeUserLabel;
    @FXML private Button signOutButton;
    @FXML private Button fleetStatusNavBtn;
    @FXML private Button fuelOilNavBtn;
    @FXML private Button componentLifecycleNavBtn;
    @FXML private Button ferryRecordsNavBtn;
    @FXML private Button maintenanceHistoryNavBtn;
    @FXML private Button sparePartsNavBtn;
    @FXML private Button repairEstimatorNavBtn;
    @FXML private Button scheduleMaintenanceNavBtn;
    @FXML private AnchorPane contentPane;

    @FXML
    public void initialize() {
        DataStore.ensureSeeded();
        welcomeUserLabel.setText("Welcome, " + DataStore.currentDriverName + " (Head of Maintenance)");
        loadView("MaintenanceFleetStatus.fxml");
    }

    private void loadView(String fxmlName) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/SEAN_2412489/HeadOfMaintenance/" + fxmlName));
            Parent view = loader.load();
            AnchorPane.setTopAnchor(view, 0.0);
            AnchorPane.setBottomAnchor(view, 0.0);
            AnchorPane.setLeftAnchor(view, 0.0);
            AnchorPane.setRightAnchor(view, 0.0);
            contentPane.getChildren().setAll(view);
        } catch (IOException e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR, "Could not load " + fxmlName + ": " + e.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    public void openFleetStatus(ActionEvent event) { loadView("MaintenanceFleetStatus.fxml"); }

    @FXML
    public void openFuelOilLog(ActionEvent event) { loadView("FuelOilLog.fxml"); }

    @FXML
    public void openComponentLifecycle(ActionEvent event) { loadView("ComponentLifecycle.fxml"); }

    @FXML
    public void openFerryRecords(ActionEvent event) { loadView("FerryRecords.fxml"); }

    @FXML
    public void openMaintenanceHistory(ActionEvent event) { loadView("MaintenanceHistory.fxml"); }

    @FXML
    public void openSpareParts(ActionEvent event) { loadView("SparePartsInventory.fxml"); }

    @FXML
    public void openRepairEstimator(ActionEvent event) { loadView("RepairEstimator.fxml"); }

    @FXML
    public void openScheduleMaintenance(ActionEvent event) { loadView("ScheduleMaintenance.fxml"); }

    @FXML
    public void handleSignOut(ActionEvent event) {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Are you sure you want to sign out?", ButtonType.OK, ButtonType.CANCEL);
        confirm.setTitle("Sign Out");
        Optional<ButtonType> res = confirm.showAndWait();
        if (res.isEmpty() || res.get() != ButtonType.OK) {
            return;
        }
        if (!DataStore.sessionActive || DataStore.sessionToken == null) {
            new Alert(Alert.AlertType.WARNING, "Session Expired").showAndWait();
        } else {
            DataStore.appendTextLine(DataStore.SIGNOUT_LOG_TXT,
                    DataStore.currentUserId + " | Head of Maintenance | " + LocalDateTime.now());
        }
        DataStore.clearSession();
        contentPane.getChildren().clear();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/SEAN_2412489/Login.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) signOutButton.getScene().getWindow();
            stage.setTitle("BIWTA Ferry Service - Login");
            stage.setScene(new Scene(root));
            stage.centerOnScreen();
            new Alert(Alert.AlertType.INFORMATION, "Successfully Logged Out").showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
