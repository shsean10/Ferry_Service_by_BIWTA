package SEAN_2412489.HeadOfMaintenance;

import SEAN_2412489.nonUser.DataStore;
import SEAN_2412489.nonUser.MaintenanceHistoryRecord;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MaintenanceHistoryController {

    @FXML private TextField searchKeywordField;
    @FXML private ComboBox<String> maintenanceTypeComboBox;
    @FXML private ComboBox<String> statusFilterComboBox;
    @FXML private DatePicker dateFromPicker;
    @FXML private DatePicker dateToPicker;
    @FXML private Button applyFilterButton;
    @FXML private Button clearFilterButton;
    @FXML private Button viewRecordDetailsButton;
    @FXML private Label filterErrorLabel;
    @FXML private TableView<MaintenanceHistoryRecord> maintenanceHistoryTable;
    @FXML private TableColumn<MaintenanceHistoryRecord, String> histRecordIdCol;
    @FXML private TableColumn<MaintenanceHistoryRecord, String> histFerryIdCol;
    @FXML private TableColumn<MaintenanceHistoryRecord, String> histComponentCol;
    @FXML private TableColumn<MaintenanceHistoryRecord, String> histTypeCol;
    @FXML private TableColumn<MaintenanceHistoryRecord, LocalDate> histDateCol;
    @FXML private TableColumn<MaintenanceHistoryRecord, Double> histCostCol;
    @FXML private TableColumn<MaintenanceHistoryRecord, String> histStatusCol;
    @FXML private Label recordsCountLabel;
    @FXML private Label totalCostLabel;
    @FXML private TextArea fullRecordDetailsArea;

    private List<MaintenanceHistoryRecord> allRecords = new ArrayList<>();
    private final ObservableList<MaintenanceHistoryRecord> displayedRecords = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        histRecordIdCol.setCellValueFactory(new PropertyValueFactory<>("recordId"));
        histFerryIdCol.setCellValueFactory(new PropertyValueFactory<>("ferryId"));
        histComponentCol.setCellValueFactory(new PropertyValueFactory<>("component"));
        histTypeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
        histDateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        histCostCol.setCellValueFactory(new PropertyValueFactory<>("cost"));
        histStatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        maintenanceTypeComboBox.setItems(FXCollections.observableArrayList("All", "Scheduled", "Repair", "Inspection"));
        statusFilterComboBox.setItems(FXCollections.observableArrayList("All", "Completed", "In Progress", "Scheduled"));
        maintenanceTypeComboBox.setValue("All");
        statusFilterComboBox.setValue("All");

        allRecords = DataStore.loadList(DataStore.HISTORY_FILE);
        showRecords(allRecords);
    }

    private void showRecords(List<MaintenanceHistoryRecord> list) {
        List<MaintenanceHistoryRecord> sorted = new ArrayList<>(list);
        sorted.sort(Comparator.comparing(MaintenanceHistoryRecord::getDate).reversed());
        displayedRecords.setAll(sorted);
        maintenanceHistoryTable.setItems(displayedRecords);

        double total = 0;
        for (MaintenanceHistoryRecord r : sorted) {
            total += r.getCost();
        }
        recordsCountLabel.setText("Records Found: " + sorted.size());
        totalCostLabel.setText(String.format("Total Cost: BDT %.2f", total));
    }

    @FXML
    public void handleApplyFilter(ActionEvent event) {
        filterErrorLabel.setText("");
        String keyword = searchKeywordField.getText() == null ? "" : searchKeywordField.getText().trim();
        if (!keyword.isEmpty() && !keyword.matches("[a-zA-Z0-9\\s\\-]+")) {
            filterErrorLabel.setText("Keyword contains invalid characters.");
            return;
        }
        LocalDate from = dateFromPicker.getValue();
        LocalDate to = dateToPicker.getValue();
        if (from != null && to != null && from.isAfter(to)) {
            filterErrorLabel.setText("Date From must be before or equal to Date To.");
            dateFromPicker.setValue(null);
            dateToPicker.setValue(null);
            return;
        }

        String type = maintenanceTypeComboBox.getValue();
        String status = statusFilterComboBox.getValue();

        List<MaintenanceHistoryRecord> filtered = new ArrayList<>();
        for (MaintenanceHistoryRecord r : allRecords) {
            boolean matchKey = keyword.isEmpty()
                    || r.getFerryId().toLowerCase().contains(keyword.toLowerCase())
                    || r.getComponent().toLowerCase().contains(keyword.toLowerCase());
            boolean matchType = (type == null || "All".equals(type) || r.getType().equalsIgnoreCase(type));
            boolean matchStatus = (status == null || "All".equals(status) || r.getStatus().equalsIgnoreCase(status));
            boolean matchFrom = (from == null || !r.getDate().isBefore(from));
            boolean matchTo = (to == null || !r.getDate().isAfter(to));
            if (matchKey && matchType && matchStatus && matchFrom && matchTo) {
                filtered.add(r);
            }
        }

        if (filtered.isEmpty()) {
            filterErrorLabel.setText("No Maintenance Records Found.");
        }
        showRecords(filtered);
    }

    @FXML
    public void handleClearFilter(ActionEvent event) {
        searchKeywordField.clear();
        maintenanceTypeComboBox.setValue("All");
        statusFilterComboBox.setValue("All");
        dateFromPicker.setValue(null);
        dateToPicker.setValue(null);
        filterErrorLabel.setText("");
        fullRecordDetailsArea.clear();
        showRecords(allRecords);
    }

    @FXML
    public void handleViewRecordDetails(ActionEvent event) {
        MaintenanceHistoryRecord selected = maintenanceHistoryTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            new Alert(Alert.AlertType.WARNING, "Please select a maintenance record first.").showAndWait();
            return;
        }
        fullRecordDetailsArea.setText(
                "Record ID: " + selected.getRecordId() + "\n" +
                "Ferry ID: " + selected.getFerryId() + " | Component: " + selected.getComponent() + "\n" +
                "Type: " + selected.getType() + " | Status: " + selected.getStatus() + " | Date: " + selected.getDate() + "\n" +
                "Repair Time: " + selected.getRepairTimeHours() + " hrs | Cost: BDT " + selected.getCost() + "\n" +
                "Spare Parts Used: " + selected.getSparePartsUsed() + "\n" +
                "Work Description: " + selected.getWorkDescription() + "\n" +
                "Remarks: " + selected.getRemarks()
        );
    }
}
