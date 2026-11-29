package SEAN_2412489.VehicleDriver;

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

public class VehicleDriverDashboardController {

    @FXML private Label welcomeDriverLabel;
    @FXML private Button signOutButton;
    @FXML private Button bookSlotNavBtn;
    @FXML private Button ferryQueueNavBtn;
    @FXML private Button myBookingsNavBtn;
    @FXML private Button onboardParkingNavBtn;
    @FXML private Button emergencyPriorityNavBtn;
    @FXML private Button tollCalculatorNavBtn;
    @FXML private Button travelHistoryNavBtn;
    @FXML private AnchorPane driverContentPane;

    @FXML
    public void initialize() {
        DataStore.ensureSeeded();
        welcomeDriverLabel.setText("Welcome, " + DataStore.currentDriverName + " (Vehicle Driver)");
        DataStore.openBookSlotCallback = () -> loadView("BookVehicleSlot.fxml");
        loadView("BookVehicleSlot.fxml");
    }

    private void loadView(String fxmlName) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/SEAN_2412489/VehicleDriver/" + fxmlName));
            Parent view = loader.load();
            AnchorPane.setTopAnchor(view, 0.0);
            AnchorPane.setBottomAnchor(view, 0.0);
            AnchorPane.setLeftAnchor(view, 0.0);
            AnchorPane.setRightAnchor(view, 0.0);
            driverContentPane.getChildren().setAll(view);
        } catch (IOException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Could not load " + fxmlName + ": " + e.getMessage()).showAndWait();
        }
    }

    @FXML
    public void openBookVehicleSlot(ActionEvent event) { loadView("BookVehicleSlot.fxml"); }

    @FXML
    public void openFerryQueue(ActionEvent event) { loadView("FerryQueue.fxml"); }

    @FXML
    public void openMyBookings(ActionEvent event) { loadView("DriverMyBookings.fxml"); }

    @FXML
    public void openOnboardParking(ActionEvent event) { loadView("OnboardParking.fxml"); }

    @FXML
    public void openEmergencyPriority(ActionEvent event) { loadView("EmergencyPriority.fxml"); }

    @FXML
    public void openTollCalculator(ActionEvent event) { loadView("TollCalculator.fxml"); }

    @FXML
    public void openTravelHistory(ActionEvent event) { loadView("DriverTravelHistory.fxml"); }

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
                    DataStore.currentUserId + " | Vehicle Driver | " + LocalDateTime.now());
        }
        DataStore.clearSession();
        driverContentPane.getChildren().clear();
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
