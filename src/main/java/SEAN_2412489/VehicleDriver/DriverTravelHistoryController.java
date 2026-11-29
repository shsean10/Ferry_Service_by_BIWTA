package SEAN_2412489.VehicleDriver;

import SEAN_2412489.nonUser.DataStore;
import SEAN_2412489.nonUser.DriverBookingRecord;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.List;

public class DriverTravelHistoryController {

    @FXML private DatePicker historyStartDatePicker;
    @FXML private DatePicker historyEndDatePicker;
    @FXML private Button searchHistoryButton;
    @FXML private Button viewReceiptButton;
    @FXML private Label historyStatusLabel;
    @FXML private TableView<DriverBookingRecord> travelHistoryTable;
    @FXML private TableColumn<DriverBookingRecord, String> histTripIdCol;
    @FXML private TableColumn<DriverBookingRecord, LocalDate> histDateCol;
    @FXML private TableColumn<DriverBookingRecord, String> histRouteCol;
    @FXML private TableColumn<DriverBookingRecord, String> histVehicleClassCol;
    @FXML private TableColumn<DriverBookingRecord, Double> histTollPaidCol;
    @FXML private TableColumn<DriverBookingRecord, String> histBookingStatusCol;
    @FXML private TextArea receiptDetailsArea;

    private final ObservableList<DriverBookingRecord> historyList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        histTripIdCol.setCellValueFactory(new PropertyValueFactory<>("bookingId"));
        histDateCol.setCellValueFactory(new PropertyValueFactory<>("travelDate"));
        histRouteCol.setCellValueFactory(new PropertyValueFactory<>("route"));
        histVehicleClassCol.setCellValueFactory(new PropertyValueFactory<>("vehicleCategory"));
        histTollPaidCol.setCellValueFactory(new PropertyValueFactory<>("tollPaid"));
        histBookingStatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        historyStartDatePicker.setValue(LocalDate.now().minusMonths(1));
        historyEndDatePicker.setValue(LocalDate.now());
        travelHistoryTable.setItems(historyList);
        handleSearchHistory(null);
    }

    @FXML
    public void handleSearchHistory(ActionEvent event) {
        historyStatusLabel.setText("");
        LocalDate start = historyStartDatePicker.getValue();
        LocalDate end = historyEndDatePicker.getValue();
        if (start != null && end != null && start.isAfter(end)) {
            historyStatusLabel.setText("Start Date must be before or equal to End Date.");
            historyStartDatePicker.setValue(null);
            historyEndDatePicker.setValue(null);
            return;
        }

        historyList.clear();
        List<DriverBookingRecord> all = DataStore.loadList(DataStore.BOOKINGS_FILE);
        for (DriverBookingRecord b : all) {
            if (!b.getDriverId().equals(DataStore.currentUserId)) continue;
            if (!"Completed".equalsIgnoreCase(b.getStatus()) && !"Cancelled".equalsIgnoreCase(b.getStatus())) continue;
            boolean afterStart = (start == null || !b.getTravelDate().isBefore(start));
            boolean beforeEnd = (end == null || !b.getTravelDate().isAfter(end));
            if (afterStart && beforeEnd) {
                historyList.add(b);
            }
        }
        if (historyList.isEmpty()) {
            historyStatusLabel.setText("No Travel History Found.");
        }
    }

    @FXML
    public void handleViewReceipt(ActionEvent event) {
        DriverBookingRecord selected = travelHistoryTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            new Alert(Alert.AlertType.WARNING, "Please select a travel record first.").showAndWait();
            return;
        }
        double total = selected.getTollPaid();
        double base = total / 1.15;
        double tax = total - base;
        receiptDetailsArea.setText(
                "========== BIWTA DIGITAL INVOICE / RECEIPT ==========\n" +
                "Booking / Trip ID : " + selected.getBookingId() + "\n" +
                "Driver ID         : " + selected.getDriverId() + "\n" +
                "Route             : " + selected.getRoute() + "\n" +
                "Travel Date       : " + selected.getTravelDate() + "\n" +
                "Ferry             : " + selected.getFerryName() + "\n" +
                "Vehicle Class     : " + selected.getVehicleCategory() + " (" + selected.getLicensePlate() + ")\n" +
                "Base Toll         : BDT " + String.format("%.2f", base) + "\n" +
                "Weighbridge Fee   : BDT 0.00\n" +
                "Tax / VAT (15%)   : BDT " + String.format("%.2f", tax) + "\n" +
                "Total Toll Paid   : BDT " + String.format("%.2f", total) + "\n" +
                "Status            : " + selected.getStatus()
        );
    }
}
