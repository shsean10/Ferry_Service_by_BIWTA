package SEAN_2412489.HeadOfMaintenance;

import SEAN_2412489.nonUser.DataStore;
import SEAN_2412489.nonUser.FerryRecord;
import SEAN_2412489.nonUser.FuelOilLogEntry;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FuelOilLogController {

    @FXML private ComboBox<String> ferryIdComboBox;
    @FXML private ComboBox<String> entryTypeComboBox;
    @FXML private DatePicker refillDatePicker;
    @FXML private TextField quantityLitresField;
    @FXML private TextField tankPercentField;
    @FXML private Button saveLogButton;
    @FXML private Label updatedLevelLabel;
    @FXML private Label feedbackMessageLabel;
    @FXML private TableView<FuelOilLogEntry> fuelOilLogTable;
    @FXML private TableColumn<FuelOilLogEntry, String> logIdCol;
    @FXML private TableColumn<FuelOilLogEntry, String> logFerryIdCol;
    @FXML private TableColumn<FuelOilLogEntry, String> logEntryTypeCol;
    @FXML private TableColumn<FuelOilLogEntry, String> logRefillDateCol;
    @FXML private TableColumn<FuelOilLogEntry, Double> logQtyCol;
    @FXML private TableColumn<FuelOilLogEntry, Double> logTankPctCol;

    private final ObservableList<FuelOilLogEntry> logEntries = FXCollections.observableArrayList();
    private List<FerryRecord> ferries = new ArrayList<>();

    @FXML
    public void initialize() {
        logIdCol.setCellValueFactory(new PropertyValueFactory<>("logId"));
        logFerryIdCol.setCellValueFactory(new PropertyValueFactory<>("ferryId"));
        logEntryTypeCol.setCellValueFactory(new PropertyValueFactory<>("entryType"));
        logRefillDateCol.setCellValueFactory(new PropertyValueFactory<>("refillDate"));
        logQtyCol.setCellValueFactory(new PropertyValueFactory<>("quantityLitres"));
        logTankPctCol.setCellValueFactory(new PropertyValueFactory<>("tankPercent"));

        entryTypeComboBox.setItems(FXCollections.observableArrayList("Fuel", "Lubricant Oil"));
        ferries = DataStore.loadList(DataStore.FERRIES_FILE);
        ObservableList<String> ids = FXCollections.observableArrayList();
        for (FerryRecord f : ferries) {
            ids.add(f.getFerryId());
        }
        ferryIdComboBox.setItems(ids);
        refillDatePicker.setValue(LocalDate.now());

        loadLogsFromFile();
    }

    private void loadLogsFromFile() {
        logEntries.clear();
        for (String line : DataStore.readTextLines(DataStore.FUEL_LOG_TXT)) {
            String[] parts = line.split("\\|");
            if (parts.length >= 6) {
                try {
                    logEntries.add(new FuelOilLogEntry(
                            parts[0].trim(), parts[1].trim(), parts[2].trim(), parts[3].trim(),
                            Double.parseDouble(parts[4].trim()), Double.parseDouble(parts[5].trim())
                    ));
                } catch (NumberFormatException ignored) { }
            }
        }
        fuelOilLogTable.setItems(logEntries);
    }

    @FXML
    public void handleSaveFuelOilLog(ActionEvent event) {
        String ferryId = ferryIdComboBox.getValue();
        String entryType = entryTypeComboBox.getValue();
        LocalDate refillDate = refillDatePicker.getValue();
        String qtyText = quantityLitresField.getText() == null ? "" : quantityLitresField.getText().trim();
        String pctText = tankPercentField.getText() == null ? "" : tankPercentField.getText().trim();

        if (ferryId == null || entryType == null || refillDate == null || qtyText.isEmpty() || pctText.isEmpty()) {
            showError("All fields are required.");
            return;
        }
        if (refillDate.isAfter(LocalDate.now())) {
            showError("Refill date cannot be in the future.");
            return;
        }

        double qty, pct;
        try {
            qty = Double.parseDouble(qtyText);
            pct = Double.parseDouble(pctText);
        } catch (NumberFormatException e) {
            showError("Quantity and Tank Level must be numeric.");
            return;
        }

        if (qty <= 0) {
            showError("Quantity must be a positive number.");
            return;
        }
        if (pct < 0 || pct > 100) {
            showError("Tank Level must be between 0 and 100.");
            return;
        }

        FerryRecord targetFerry = null;
        for (FerryRecord f : ferries) {
            if (f.getFerryId().equals(ferryId)) {
                targetFerry = f;
                break;
            }
        }
        if (targetFerry == null) {
            new Alert(Alert.AlertType.ERROR, "Invalid Ferry Record").showAndWait();
            return;
        }
        if (qty > targetFerry.getTankCapacity()) {
            new Alert(Alert.AlertType.ERROR, "Quantity Exceeds Tank Capacity (" + targetFerry.getTankCapacity() + " L)").showAndWait();
            return;
        }

        String logId = "LOG-" + (1001 + logEntries.size());
        String line = logId + " | " + ferryId + " | " + entryType + " | " + refillDate + " | " + qty + " | " + pct;
        DataStore.appendTextLine(DataStore.FUEL_LOG_TXT, line);

        if ("Fuel".equals(entryType)) {
            targetFerry.setFuelLevelPercent(pct);
        } else {
            targetFerry.setOilLevelPercent(pct);
        }
        DataStore.saveList(DataStore.FERRIES_FILE, ferries);

        logEntries.add(new FuelOilLogEntry(logId, ferryId, entryType, refillDate.toString(), qty, pct));
        updatedLevelLabel.setText(String.format("Fuel: %.1f%% | Oil: %.1f%%",
                targetFerry.getFuelLevelPercent(), targetFerry.getOilLevelPercent()));

        if (pct < 20.0) {
            feedbackMessageLabel.setStyle("-fx-text-fill: #c0392b; -fx-font-weight: bold;");
            feedbackMessageLabel.setText("Low Fuel / Oil Warning! (" + pct + "%)");
        } else {
            feedbackMessageLabel.setStyle("-fx-text-fill: #27ae60;");
            feedbackMessageLabel.setText("Log Saved Successfully.");
        }

        quantityLitresField.clear();
        tankPercentField.clear();
    }

    private void showError(String msg) {
        feedbackMessageLabel.setStyle("-fx-text-fill: #c0392b;");
        feedbackMessageLabel.setText(msg);
    }
}
