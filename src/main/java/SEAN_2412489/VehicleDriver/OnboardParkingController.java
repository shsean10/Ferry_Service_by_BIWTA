package SEAN_2412489.VehicleDriver;

import SEAN_2412489.nonUser.DataStore;
import SEAN_2412489.nonUser.DriverBookingRecord;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class OnboardParkingController {

    @FXML private TableView<DriverBookingRecord> parkingBookingsTable;
    @FXML private TableColumn<DriverBookingRecord, String> parkBookingIdCol;
    @FXML private TableColumn<DriverBookingRecord, String> parkFerryCol;
    @FXML private TableColumn<DriverBookingRecord, String> parkDepartureTimeCol;
    @FXML private TableColumn<DriverBookingRecord, String> parkLicensePlateCol;
    @FXML private Button viewParkingSlotButton;
    @FXML private Button confirmParkingButton;
    @FXML private Label parkingStatusLabel;
    @FXML private Label deckValueLabel;
    @FXML private Label laneValueLabel;
    @FXML private Label slotNumberValueLabel;
    @FXML private Label parkCategoryValueLabel;
    @FXML private Label parkFerryValueLabel;
    @FXML private Label parkDepTimeValueLabel;

    private final ObservableList<DriverBookingRecord> passBookings = FXCollections.observableArrayList();
    private DriverBookingRecord currentLoadedBooking = null;

    @FXML
    public void initialize() {
        parkBookingIdCol.setCellValueFactory(new PropertyValueFactory<>("bookingId"));
        parkFerryCol.setCellValueFactory(new PropertyValueFactory<>("ferryName"));
        parkDepartureTimeCol.setCellValueFactory(new PropertyValueFactory<>("departureTime"));
        parkLicensePlateCol.setCellValueFactory(new PropertyValueFactory<>("licensePlate"));

        List<DriverBookingRecord> all = DataStore.loadList(DataStore.BOOKINGS_FILE);
        for (DriverBookingRecord b : all) {
            if (b.getDriverId().equals(DataStore.currentUserId)
                    && "Confirmed".equalsIgnoreCase(b.getStatus())
                    && b.getPassId() != null && !b.getPassId().isEmpty()) {
                passBookings.add(b);
            }
        }
        parkingBookingsTable.setItems(passBookings);
    }

    @FXML
    public void handleViewParkingSlot(ActionEvent event) {
        DriverBookingRecord selected = parkingBookingsTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            new Alert(Alert.AlertType.WARNING, "Please select a booking first").showAndWait();
            return;
        }
        currentLoadedBooking = selected;

        if (selected.getDeck() == null || selected.getSlotNumber() == null) {
            String lane = "Car".equalsIgnoreCase(selected.getVehicleCategory()) ? "Lane A"
                    : ("Bus".equalsIgnoreCase(selected.getVehicleCategory()) ? "Lane B" : "Lane C");
            selected.setDeck("Main Vehicle Deck");
            selected.setLane(lane);
            selected.setSlotNumber(lane.substring(5) + "-0" + (passBookings.indexOf(selected) + 1));
            parkingStatusLabel.setStyle("-fx-text-fill: #e67e22;");
            parkingStatusLabel.setText("Parking Slot Reassigned to " + selected.getSlotNumber());
        } else {
            parkingStatusLabel.setStyle("-fx-text-fill: #1b365d;");
            parkingStatusLabel.setText(selected.isParkingConfirmed() ? "Status: Already Confirmed" : "Slot Available - Ready to Confirm");
        }

        deckValueLabel.setText(selected.getDeck());
        laneValueLabel.setText(selected.getLane());
        slotNumberValueLabel.setText(selected.getSlotNumber());
        parkCategoryValueLabel.setText(selected.getVehicleCategory());
        parkFerryValueLabel.setText(selected.getFerryName());
        parkDepTimeValueLabel.setText(selected.getDepartureTime());
    }

    @FXML
    public void handleConfirmParking(ActionEvent event) {
        if (currentLoadedBooking == null) {
            new Alert(Alert.AlertType.WARNING, "Please select a booking and click 'View Parking Slot' first.").showAndWait();
            return;
        }
        currentLoadedBooking.setParkingConfirmed(true);
        List<DriverBookingRecord> all = DataStore.loadList(DataStore.BOOKINGS_FILE);
        for (int i = 0; i < all.size(); i++) {
            if (all.get(i).getBookingId().equals(currentLoadedBooking.getBookingId())) {
                all.set(i, currentLoadedBooking);
                break;
            }
        }
        DataStore.saveList(DataStore.BOOKINGS_FILE, all);
        parkingStatusLabel.setStyle("-fx-text-fill: #27ae60;");
        parkingStatusLabel.setText("Onboard Parking Confirmed (" + currentLoadedBooking.getSlotNumber() + ").");
        new Alert(Alert.AlertType.INFORMATION, "Onboard Parking Confirmed").showAndWait();
    }
}
