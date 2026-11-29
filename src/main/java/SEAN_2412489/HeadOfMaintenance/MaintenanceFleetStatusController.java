package SEAN_2412489.HeadOfMaintenance;

import SEAN_2412489.nonUser.DataStore;
import SEAN_2412489.nonUser.FerryRecord;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class MaintenanceFleetStatusController {

    @FXML private TableView<FerryRecord> fleetStatusTable;
    @FXML private TableColumn<FerryRecord, String> ferryIdCol;
    @FXML private TableColumn<FerryRecord, String> ferryNameCol;
    @FXML private TableColumn<FerryRecord, String> vesselClassCol;
    @FXML private TableColumn<FerryRecord, String> currentStatusCol;
    @FXML private TableColumn<FerryRecord, String> activeDefectsCol;
    @FXML private ComboBox<String> newStatusComboBox;
    @FXML private Label selectedFerryLabel;
    @FXML private TextArea reasonTextArea;
    @FXML private Button updateStatusButton;
    @FXML private Label statusMessageLabel;

    private final ObservableList<FerryRecord> ferryList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        ferryIdCol.setCellValueFactory(new PropertyValueFactory<>("ferryId"));
        ferryNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        vesselClassCol.setCellValueFactory(new PropertyValueFactory<>("vesselClass"));
        currentStatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        activeDefectsCol.setCellValueFactory(new PropertyValueFactory<>("activeDefects"));

        newStatusComboBox.setItems(FXCollections.observableArrayList("Active", "Under Maintenance", "Out of Service"));
        fleetStatusTable.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                selectedFerryLabel.setText("Selected: " + newVal.getFerryId() + " (" + newVal.getName() + ")");
            } else {
                selectedFerryLabel.setText("None");
            }
        });

        loadFerries();
    }

    private void loadFerries() {
        ferryList.setAll(DataStore.loadList(DataStore.FERRIES_FILE));
        fleetStatusTable.setItems(ferryList);
    }

    @FXML
    public void handleUpdateStatus(ActionEvent event) {
        FerryRecord selected = fleetStatusTable.getSelectionModel().getSelectedItem();
        String newStatus = newStatusComboBox.getValue();
        String reason = reasonTextArea.getText() == null ? "" : reasonTextArea.getText().trim();

        if (selected == null || newStatus == null || reason.isEmpty()) {
            statusMessageLabel.setStyle("-fx-text-fill: #c0392b;");
            statusMessageLabel.setText("Please select a ferry, a new status and enter a reason.");
            return;
        }

        if (newStatus.equalsIgnoreCase(selected.getStatus())) {
            new Alert(Alert.AlertType.WARNING, "Ferry Is Already in This Status").showAndWait();
            return;
        }

        if ("Active".equals(newStatus)) {
            boolean hasCritical = selected.getActiveDefects() != null
                    && selected.getActiveDefects().toLowerCase().contains("critical");
            boolean expiredCert = selected.getCertificateExpiry() != null
                    && selected.getCertificateExpiry().isBefore(LocalDate.now());
            if (hasCritical || expiredCert) {
                new Alert(Alert.AlertType.ERROR,
                        "Cannot Set Active: Critical Defect Pending / Certificate Expired").showAndWait();
                return;
            }
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Change status of Ferry " + selected.getFerryId() + " from "
                        + selected.getStatus() + " to " + newStatus + "?",
                ButtonType.OK, ButtonType.CANCEL);
        Optional<ButtonType> res = confirm.showAndWait();
        if (res.isEmpty() || res.get() != ButtonType.OK) {
            return;
        }

        String oldStatus = selected.getStatus();
        selected.setStatus(newStatus);
        selected.appendStatusHistory(LocalDate.now() + ": " + oldStatus + " -> " + newStatus + " (" + reason + ")");
        DataStore.saveList(DataStore.FERRIES_FILE, ferryList);

        String logEntry = selected.getFerryId() + " | " + oldStatus + " -> " + newStatus
                + " | " + reason + " | " + LocalDateTime.now() + " | " + DataStore.currentUserId;
        DataStore.appendTextLine(DataStore.STATUS_LOG_TXT, logEntry);

        String extraNote = "";
        if ("Under Maintenance".equals(newStatus) || "Out of Service".equals(newStatus)) {
            extraNote = " Terminal Manager notified; upcoming trips blocked.";
        }

        fleetStatusTable.refresh();
        reasonTextArea.clear();
        statusMessageLabel.setStyle("-fx-text-fill: #27ae60;");
        statusMessageLabel.setText("Vessel Status Updated." + extraNote);
    }
}
