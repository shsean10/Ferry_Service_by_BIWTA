package SEAN_2412489.VehicleDriver;

import SEAN_2412489.nonUser.DataStore;
import SEAN_2412489.nonUser.DriverBookingRecord;
import SEAN_2412489.nonUser.FerryTripSlot;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class BookVehicleSlotController {

    @FXML private ComboBox<String> departureGhatComboBox;
    @FXML private ComboBox<String> destinationGhatComboBox;
    @FXML private DatePicker travelDatePicker;
    @FXML private ComboBox<String> vehicleCategoryComboBox;
    @FXML private TextField licensePlateField;
    @FXML private Button searchTripsButton;
    @FXML private Label bookingErrorLabel;
    @FXML private TableView<FerryTripSlot> availableTripsTable;
    @FXML private TableColumn<FerryTripSlot, String> tripIdCol;
    @FXML private TableColumn<FerryTripSlot, String> tripFerryCol;
    @FXML private TableColumn<FerryTripSlot, String> departureTimeCol;
    @FXML private TableColumn<FerryTripSlot, Number> remainingDeckSpaceCol;
    @FXML private TableColumn<FerryTripSlot, Number> tripFareCol;
    @FXML private Button proceedReservationButton;
    @FXML private Label bookingSummaryLabel;

    private final ObservableList<FerryTripSlot> matchingTrips = FXCollections.observableArrayList();
    private String selectedCategory = "Car";

    @FXML
    public void initialize() {
        ObservableList<String> ghats = FXCollections.observableArrayList("Paturia", "Daulatdia", "Aricha", "Kazirhat", "Mawa", "Majhikandi");
        departureGhatComboBox.setItems(ghats);
        destinationGhatComboBox.setItems(ghats);
        vehicleCategoryComboBox.setItems(FXCollections.observableArrayList("Car", "Bus", "Truck"));
        travelDatePicker.setValue(LocalDate.now());

        tripIdCol.setCellValueFactory(new PropertyValueFactory<>("tripId"));
        tripFerryCol.setCellValueFactory(new PropertyValueFactory<>("ferryName"));
        departureTimeCol.setCellValueFactory(new PropertyValueFactory<>("departureTime"));
        remainingDeckSpaceCol.setCellValueFactory(cell ->
                new SimpleIntegerProperty(cell.getValue().getRemainingSlotsForCategory(selectedCategory)));
        tripFareCol.setCellValueFactory(cell ->
                new SimpleDoubleProperty(cell.getValue().getFareForCategory(selectedCategory)));

        if (DataStore.prefillDepGhat != null) {
            departureGhatComboBox.setValue(DataStore.prefillDepGhat);
            DataStore.prefillDepGhat = null;
        }
        if (DataStore.prefillDestGhat != null) {
            destinationGhatComboBox.setValue(DataStore.prefillDestGhat);
            DataStore.prefillDestGhat = null;
        }
        if (DataStore.prefillCategory != null) {
            vehicleCategoryComboBox.setValue(DataStore.prefillCategory);
            selectedCategory = DataStore.prefillCategory;
            DataStore.prefillCategory = null;
        }
        DataStore.prefillFerryId = null;

        availableTripsTable.setItems(matchingTrips);
    }

    @FXML
    public void handleSearchTrips(ActionEvent event) {
        bookingErrorLabel.setText("");
        String dep = departureGhatComboBox.getValue();
        String dest = destinationGhatComboBox.getValue();
        LocalDate date = travelDatePicker.getValue();
        String cat = vehicleCategoryComboBox.getValue();
        String plate = licensePlateField.getText() == null ? "" : licensePlateField.getText().trim();

        if (dep == null || dest == null || date == null || cat == null || plate.isEmpty()) {
            bookingErrorLabel.setText("All fields are required.");
            return;
        }
        if (dep.equals(dest)) {
            bookingErrorLabel.setText("Departure and Destination Ghat must be different.");
            return;
        }
        if (date.isBefore(LocalDate.now())) {
            bookingErrorLabel.setText("Travel date cannot be in the past.");
            return;
        }
        if (!plate.matches("[A-Za-z0-9\\- ]{4,25}")) {
            bookingErrorLabel.setText("Invalid License Plate Format.");
            return;
        }

        selectedCategory = cat;
        matchingTrips.clear();
        List<FerryTripSlot> allTrips = DataStore.loadList(DataStore.TRIPS_FILE);
        for (FerryTripSlot t : allTrips) {
            if (t.getDepartureGhat().equals(dep) && t.getDestinationGhat().equals(dest) && t.getTravelDate().equals(date)) {
                matchingTrips.add(t);
            }
        }

        if (matchingTrips.isEmpty()) {
            bookingErrorLabel.setText("No trips found for selected route and date.");
        }
        availableTripsTable.refresh();
    }

    @FXML
    public void handleProceedToReservation(ActionEvent event) {
        FerryTripSlot selected = availableTripsTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            new Alert(Alert.AlertType.WARNING, "Please select a ferry departure slot first.").showAndWait();
            return;
        }
        String cat = vehicleCategoryComboBox.getValue();
        String plate = licensePlateField.getText() == null ? "" : licensePlateField.getText().trim();
        if (cat == null || plate.isEmpty()) {
            bookingErrorLabel.setText("Please select category and enter license plate.");
            return;
        }

        if (selected.getRemainingSlotsForCategory(cat) <= 0) {
            new Alert(Alert.AlertType.ERROR, "Deck Capacity Exceeded for Selected Class").showAndWait();
            return;
        }

        double baseFare = selected.getFareForCategory(cat);
        double totalWithTax = baseFare * 1.15;

        Alert payPrompt = new Alert(Alert.AlertType.CONFIRMATION,
                "Confirm & Pay Toll (BDT " + String.format("%.2f", totalWithTax) + ") now?\n"
                        + "Click OK to Confirm & Pay, or Cancel to save as Pending.",
                ButtonType.OK, ButtonType.CANCEL);
        Optional<ButtonType> res = payPrompt.showAndWait();
        boolean paid = res.isPresent() && res.get() == ButtonType.OK;

        List<FerryTripSlot> allTrips = DataStore.loadList(DataStore.TRIPS_FILE);
        for (FerryTripSlot t : allTrips) {
            if (t.getTripId().equals(selected.getTripId())) {
                t.decrementSlot(cat);
                break;
            }
        }
        DataStore.saveList(DataStore.TRIPS_FILE, allTrips);

        List<DriverBookingRecord> bookings = DataStore.loadList(DataStore.BOOKINGS_FILE);
        String bookingId = "BKG-" + (701 + bookings.size());
        DriverBookingRecord record = new DriverBookingRecord(
                bookingId, DataStore.currentUserId,
                selected.getDepartureGhat(), selected.getDestinationGhat(),
                selected.getTravelDate(), selected.getFerryId(), selected.getFerryName(),
                selected.getDepartureTime(), cat, plate, totalWithTax, paid,
                paid ? "Confirmed" : "Pending", "Normal"
        );
        bookings.add(record);
        DataStore.saveList(DataStore.BOOKINGS_FILE, bookings);

        bookingSummaryLabel.setText("Booking " + bookingId + " (" + record.getStatus() + ") | Ferry: "
                + selected.getFerryName() + " | Total Fare: BDT " + String.format("%.2f", totalWithTax));
        handleSearchTrips(null);
    }
}
