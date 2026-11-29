package SEAN_2412489.VehicleDriver;

import SEAN_2412489.nonUser.DataStore;
import SEAN_2412489.nonUser.FerryTripSlot;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class FerryQueueController {

    @FXML private ComboBox<String> queueDepGhatComboBox;
    @FXML private ComboBox<String> queueDestGhatComboBox;
    @FXML private ComboBox<String> queueCategoryComboBox;
    @FXML private Button viewQueueButton;
    @FXML private Label queueStatusLabel;
    @FXML private TableView<FerryTripSlot> queuedFerriesTable;
    @FXML private TableColumn<FerryTripSlot, String> queueFerryNameCol;
    @FXML private TableColumn<FerryTripSlot, String> queueDepTimeCol;
    @FXML private TableColumn<FerryTripSlot, Number> queueDeckSpaceCol;
    @FXML private TableColumn<FerryTripSlot, Integer> vehiclesWaitingCol;
    @FXML private TableColumn<FerryTripSlot, String> estWaitingTimeCol;
    @FXML private Button preBookFromQueueButton;

    private final ObservableList<FerryTripSlot> queuedList = FXCollections.observableArrayList();
    private String selectedCategory = "Car";

    @FXML
    public void initialize() {
        ObservableList<String> ghats = FXCollections.observableArrayList("Paturia", "Daulatdia", "Aricha", "Kazirhat", "Mawa", "Majhikandi");
        queueDepGhatComboBox.setItems(ghats);
        queueDestGhatComboBox.setItems(ghats);
        queueCategoryComboBox.setItems(FXCollections.observableArrayList("Car", "Bus", "Truck"));
        queueCategoryComboBox.setValue("Car");

        queueFerryNameCol.setCellValueFactory(new PropertyValueFactory<>("ferryName"));
        queueDepTimeCol.setCellValueFactory(new PropertyValueFactory<>("departureTime"));
        queueDeckSpaceCol.setCellValueFactory(cell ->
                new SimpleIntegerProperty(cell.getValue().getRemainingSlotsForCategory(selectedCategory)));
        vehiclesWaitingCol.setCellValueFactory(new PropertyValueFactory<>("vehiclesWaiting"));
        estWaitingTimeCol.setCellValueFactory(new PropertyValueFactory<>("estWaitingDisplay"));

        queuedFerriesTable.setRowFactory(tv -> new TableRow<>() {
            @Override
            protected void updateItem(FerryTripSlot item, boolean empty) {
                super.updateItem(item, empty);
                if (item == null || empty) {
                    setStyle("");
                } else if (item.getRemainingSlotsForCategory(selectedCategory) <= 0) {
                    setStyle("-fx-background-color: #d5d8dc; -fx-opacity: 0.65;");
                } else {
                    setStyle("");
                }
            }
        });

        queuedFerriesTable.setItems(queuedList);
    }

    @FXML
    public void handleViewQueue(ActionEvent event) {
        queueStatusLabel.setText("");
        String dep = queueDepGhatComboBox.getValue();
        String dest = queueDestGhatComboBox.getValue();
        String cat = queueCategoryComboBox.getValue();

        if (dep == null || dest == null || cat == null) {
            queueStatusLabel.setText("Please select Departure Ghat, Destination Ghat, and Category.");
            return;
        }
        if (dep.equals(dest)) {
            queueStatusLabel.setText("Departure and Destination Ghat must be different.");
            return;
        }

        selectedCategory = cat;
        queuedList.clear();
        List<FerryTripSlot> allTrips = DataStore.loadList(DataStore.TRIPS_FILE);
        for (FerryTripSlot t : allTrips) {
            if (t.getDepartureGhat().equals(dep) && t.getDestinationGhat().equals(dest) && !t.isLoadingClosed()) {
                queuedList.add(t);
            }
        }
        if (queuedList.isEmpty()) {
            queueStatusLabel.setText("No Ferries Available in Queue for the Selected Route.");
        }
        queuedFerriesTable.refresh();
    }

    @FXML
    public void handlePreBookFromQueue(ActionEvent event) {
        FerryTripSlot selected = queuedFerriesTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            new Alert(Alert.AlertType.WARNING, "Please select a ferry from the queue first.").showAndWait();
            return;
        }
        if (selected.getRemainingSlotsForCategory(selectedCategory) <= 0) {
            new Alert(Alert.AlertType.ERROR, "Selected ferry has no remaining deck space for " + selectedCategory).showAndWait();
            return;
        }

        DataStore.prefillDepGhat = selected.getDepartureGhat();
        DataStore.prefillDestGhat = selected.getDestinationGhat();
        DataStore.prefillCategory = selectedCategory;
        DataStore.prefillFerryId = selected.getFerryId();
        if (DataStore.openBookSlotCallback != null) {
            DataStore.openBookSlotCallback.run();
        }
    }
}
