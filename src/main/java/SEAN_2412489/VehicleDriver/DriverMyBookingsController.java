package SEAN_2412489.VehicleDriver;

import SEAN_2412489.nonUser.DataStore;
import SEAN_2412489.nonUser.DriverBookingRecord;
import SEAN_2412489.nonUser.FerryRecord;
import SEAN_2412489.nonUser.FerryTripSlot;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

public class DriverMyBookingsController {

    @FXML private TableView<DriverBookingRecord> myBookingsTable;
    @FXML private TableColumn<DriverBookingRecord, String> myBookingIdCol;
    @FXML private TableColumn<DriverBookingRecord, String> myRouteCol;
    @FXML private TableColumn<DriverBookingRecord, LocalDate> myTravelDateCol;
    @FXML private TableColumn<DriverBookingRecord, String> myFerryCol;
    @FXML private TableColumn<DriverBookingRecord, String> myLicensePlateCol;
    @FXML private TableColumn<DriverBookingRecord, Double> myTollPaidCol;
    @FXML private TableColumn<DriverBookingRecord, String> myStatusCol;
    @FXML private Button getTerminalPassButton;
    @FXML private Button downloadPassButton;
    @FXML private Button cancelBookingButton;
    @FXML private Label myBookingsStatusLabel;
    @FXML private TextArea terminalPassDisplayArea;

    private final ObservableList<DriverBookingRecord> myBookings = FXCollections.observableArrayList();
    private String lastGeneratedPassText = "";
    private String lastPassBookingId = "";

    @FXML
    public void initialize() {
        myBookingIdCol.setCellValueFactory(new PropertyValueFactory<>("bookingId"));
        myRouteCol.setCellValueFactory(new PropertyValueFactory<>("route"));
        myTravelDateCol.setCellValueFactory(new PropertyValueFactory<>("travelDate"));
        myFerryCol.setCellValueFactory(new PropertyValueFactory<>("ferryName"));
        myLicensePlateCol.setCellValueFactory(new PropertyValueFactory<>("licensePlate"));
        myTollPaidCol.setCellValueFactory(new PropertyValueFactory<>("tollPaid"));
        myStatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        loadBookings();
    }

    private void loadBookings() {
        myBookings.clear();
        List<DriverBookingRecord> all = DataStore.loadList(DataStore.BOOKINGS_FILE);
        for (DriverBookingRecord b : all) {
            if (b.getDriverId().equals(DataStore.currentUserId)
                    && ("Pending".equalsIgnoreCase(b.getStatus()) || "Confirmed".equalsIgnoreCase(b.getStatus()))) {
                myBookings.add(b);
            }
        }
        myBookingsTable.setItems(myBookings);
    }

    @FXML
    public void handleGetTerminalPass(ActionEvent event) {
        DriverBookingRecord selected = myBookingsTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            new Alert(Alert.AlertType.WARNING, "Please select a booking first").showAndWait();
            return;
        }
        if (!"Confirmed".equalsIgnoreCase(selected.getStatus())) {
            new Alert(Alert.AlertType.ERROR, "Booking is not Confirmed (" + selected.getStatus() + ").").showAndWait();
            return;
        }
        if (!selected.isPaymentCompleted()) {
            new Alert(Alert.AlertType.ERROR, "Toll Payment Pending").showAndWait();
            return;
        }
        if (!selected.getTravelDate().equals(LocalDate.now())) {
            new Alert(Alert.AlertType.ERROR, "Pass Available Only on Travel Date (" + selected.getTravelDate() + ")").showAndWait();
            return;
        }

        List<FerryRecord> ferries = DataStore.loadList(DataStore.FERRIES_FILE);
        boolean ferryActive = false;
        for (FerryRecord f : ferries) {
            if (f.getFerryId().equals(selected.getFerryId()) && "Active".equalsIgnoreCase(f.getStatus())) {
                ferryActive = true;
                break;
            }
        }
        if (!ferryActive) {
            new Alert(Alert.AlertType.ERROR, "Assigned Ferry is currently not Active.").showAndWait();
            return;
        }

        String passId = selected.getPassId() != null ? selected.getPassId() : "PASS-" + selected.getBookingId();
        selected.setPassId(passId);
        saveBookingUpdate(selected);

        lastPassBookingId = selected.getBookingId();
        lastGeneratedPassText =
                "================ BIWTA TERMINAL PASS ================\n" +
                "Pass ID       : " + passId + "\n" +
                "Booking ID    : " + selected.getBookingId() + "\n" +
                "Driver        : " + DataStore.currentDriverName + " (" + selected.getDriverId() + ")\n" +
                "License Plate : " + selected.getLicensePlate() + " [" + selected.getVehicleCategory() + "]\n" +
                "Route         : " + selected.getRoute() + "\n" +
                "Ferry         : " + selected.getFerryName() + " | Departure: " + selected.getDepartureTime() + "\n" +
                "QR Code       : [QR::" + passId + "::" + selected.getLicensePlate() + "]\n" +
                "=====================================================";
        terminalPassDisplayArea.setText(lastGeneratedPassText);
        myBookingsStatusLabel.setStyle("-fx-text-fill: #27ae60;");
        myBookingsStatusLabel.setText("Terminal Pass issued: " + passId);
    }

    @FXML
    public void handleDownloadPass(ActionEvent event) {
        if (lastGeneratedPassText.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Generate a Terminal Pass first using 'Get Terminal Pass'.").showAndWait();
            return;
        }
        String fileName = DataStore.DATA_DIR + "/Pass_" + lastPassBookingId + ".txt";
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            bw.write(lastGeneratedPassText);
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to export pass: " + e.getMessage()).showAndWait();
            return;
        }
        new Alert(Alert.AlertType.INFORMATION, "Pass Downloaded to " + fileName).showAndWait();
    }

    @FXML
    public void handleCancelBooking(ActionEvent event) {
        DriverBookingRecord selected = myBookingsTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            new Alert(Alert.AlertType.WARNING, "Please select a booking first").showAndWait();
            return;
        }
        if (!selected.getDriverId().equals(DataStore.currentUserId)) {
            new Alert(Alert.AlertType.ERROR, "Cancellation Not Allowed: Unauthorized booking.").showAndWait();
            return;
        }

        LocalDateTime depDT = LocalDateTime.of(selected.getTravelDate(), LocalTime.parse(selected.getDepartureTime()));
        long hoursAway = ChronoUnit.HOURS.between(LocalDateTime.now(), depDT);
        if (hoursAway < 2) {
            new Alert(Alert.AlertType.ERROR,
                    "Cancellation Not Allowed: Ferry departure is less than 2 hours away.").showAndWait();
            return;
        }

        double refund = Math.max(0, selected.getTollPaid() - 100.0);
        ButtonType keepBtn = new ButtonType("Keep Booking", ButtonBar.ButtonData.CANCEL_CLOSE);
        ButtonType confirmBtn = new ButtonType("Confirm Cancellation", ButtonBar.ButtonData.OK_DONE);
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Cancel Booking " + selected.getBookingId() + "? Refund Amount: BDT " + String.format("%.2f", refund),
                keepBtn, confirmBtn);
        Optional<ButtonType> res = confirm.showAndWait();
        if (res.isEmpty() || res.get() != confirmBtn) {
            return;
        }

        selected.setStatus("Cancelled");
        selected.setParkingConfirmed(false);
        selected.setPassId(null);
        saveBookingUpdate(selected);

        List<FerryTripSlot> trips = DataStore.loadList(DataStore.TRIPS_FILE);
        for (FerryTripSlot t : trips) {
            if (t.getFerryId().equals(selected.getFerryId())
                    && t.getTravelDate().equals(selected.getTravelDate())
                    && t.getDepartureTime().equals(selected.getDepartureTime())) {
                t.incrementSlot(selected.getVehicleCategory());
                break;
            }
        }
        DataStore.saveList(DataStore.TRIPS_FILE, trips);

        myBookingsStatusLabel.setStyle("-fx-text-fill: #27ae60;");
        myBookingsStatusLabel.setText("Booking Cancelled Successfully. Refund: BDT " + String.format("%.2f", refund));
        terminalPassDisplayArea.clear();
        loadBookings();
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
}
