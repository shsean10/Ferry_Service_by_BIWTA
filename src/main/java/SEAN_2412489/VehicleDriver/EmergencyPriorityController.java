package SEAN_2412489.VehicleDriver;

import SEAN_2412489.nonUser.DataStore;
import SEAN_2412489.nonUser.DriverBookingRecord;
import SEAN_2412489.nonUser.FerryTripSlot;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.List;

public class EmergencyPriorityController {

    @FXML private TableView<DriverBookingRecord> priorityBookingsTable;
    @FXML private TableColumn<DriverBookingRecord, String> prioBookingIdCol;
    @FXML private TableColumn<DriverBookingRecord, String> prioRouteCol;
    @FXML private TableColumn<DriverBookingRecord, LocalDate> prioTravelDateCol;
    @FXML private TableColumn<DriverBookingRecord, String> prioStatusCol;
    @FXML private CheckBox emergencyPriorityCheckBox;
    @FXML private ComboBox<String> emergencyTypeComboBox;
    @FXML private TextField referenceNumberField;
    @FXML private TextField priorityRemarksField;
    @FXML private Button submitPriorityButton;
    @FXML private Label priorityFeedbackLabel;

    private final ObservableList<DriverBookingRecord> confirmedBookings = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        prioBookingIdCol.setCellValueFactory(new PropertyValueFactory<>("bookingId"));
        prioRouteCol.setCellValueFactory(new PropertyValueFactory<>("route"));
        prioTravelDateCol.setCellValueFactory(new PropertyValueFactory<>("travelDate"));
        prioStatusCol.setCellValueFactory(new PropertyValueFactory<>("priorityStatus"));

        emergencyTypeComboBox.setItems(FXCollections.observableArrayList(
                "Medical", "Rescue", "Perishable Goods", "Government Relief"));
        loadConfirmedBookings();
    }

    private void loadConfirmedBookings() {
        confirmedBookings.clear();
        List<DriverBookingRecord> all = DataStore.loadList(DataStore.BOOKINGS_FILE);
        for (DriverBookingRecord b : all) {
            if (b.getDriverId().equals(DataStore.currentUserId)
                    && "Confirmed".equalsIgnoreCase(b.getStatus())) {
                confirmedBookings.add(b);
            }
        }
        priorityBookingsTable.setItems(confirmedBookings);
    }

    @FXML
    public void handleTogglePrioritySwitch(ActionEvent event) {
        DriverBookingRecord selected = priorityBookingsTable.getSelectionModel().getSelectedItem();
        if (selected != null && !emergencyPriorityCheckBox.isSelected()
                && !"Normal".equalsIgnoreCase(selected.getPriorityStatus())) {
            selected.setPriorityStatus("Normal");
            selected.setEmergencyType(null);
            selected.setReferenceNumber(null);
            selected.setRemarks(null);
            saveBookingUpdate(selected);
            priorityBookingsTable.refresh();
            priorityFeedbackLabel.setStyle("-fx-text-fill: #27ae60;");
            priorityFeedbackLabel.setText("Emergency Priority Removed. Restored to Normal queue.");
        }
    }

    @FXML
    public void handleSubmitPriorityRequest(ActionEvent event) {
        DriverBookingRecord selected = priorityBookingsTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Please select a confirmed booking first.");
            return;
        }
        if (!emergencyPriorityCheckBox.isSelected()) {
            showError("Turn ON the Emergency Priority checkbox to submit a request.");
            return;
        }

        String type = emergencyTypeComboBox.getValue();
        String ref = referenceNumberField.getText() == null ? "" : referenceNumberField.getText().trim();
        String remarks = priorityRemarksField.getText() == null ? "" : priorityRemarksField.getText().trim();

        if (type == null || ref.isEmpty() || remarks.isEmpty()) {
            showError("Emergency Type, Reference Number, and Remarks are required.");
            return;
        }

        List<FerryTripSlot> trips = DataStore.loadList(DataStore.TRIPS_FILE);
        for (FerryTripSlot t : trips) {
            if (t.getFerryId().equals(selected.getFerryId()) && t.getTravelDate().equals(selected.getTravelDate())
                    && t.isLoadingClosed()) {
                new Alert(Alert.AlertType.ERROR, "Emergency Priority Cannot Be Set: Ferry loading is closed.").showAndWait();
                return;
            }
        }

        selected.setPriorityStatus("Emergency - Pending Approval");
        selected.setEmergencyType(type);
        selected.setReferenceNumber(ref);
        selected.setRemarks(remarks);
        saveBookingUpdate(selected);

        priorityBookingsTable.refresh();
        priorityFeedbackLabel.setStyle("-fx-text-fill: #27ae60;");
        priorityFeedbackLabel.setText("Emergency Priority Requested (" + type + "). Sent to Terminal Manager.");
    }

    private void saveBookingUpdate(DriverBookingRecord updated) {
        List<DriverBookingRecord> all = DataStore.loadList(DataStore.BOOKINGS_FILE);
        for (int i = 0; i < all.size(); i++) {
            if (all.get(i).getBookingId().equals(updated.getBookingId())) {
                all.set(i, updated);
                break;
            }
        }
        DataStore.saveList(DataStore.BOOKINGS_FILE, all);
    }

    private void showError(String msg) {
        priorityFeedbackLabel.setStyle("-fx-text-fill: #c0392b;");
        priorityFeedbackLabel.setText(msg);
    }
}
