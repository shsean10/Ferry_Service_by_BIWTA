package SEAN_2412489.HeadOfMaintenance;

import SEAN_2412489.nonUser.ComponentRecord;
import SEAN_2412489.nonUser.DataStore;
import SEAN_2412489.nonUser.FerryRecord;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class FerryRecordsController {

    @FXML private Button viewDetailsButton;
    @FXML private Button backButton;
    @FXML private Label recordsErrorLabel;
    @FXML private TableView<FerryRecord> ferryRecordsTable;
    @FXML private TableColumn<FerryRecord, String> recordFerryIdCol;
    @FXML private TableColumn<FerryRecord, String> recordNameCol;
    @FXML private TableColumn<FerryRecord, String> recordClassCol;
    @FXML private TableColumn<FerryRecord, String> recordStatusCol;
    @FXML private TextArea generalInfoArea;
    @FXML private TextArea statusHistoryArea;
    @FXML private TextArea defectRepairSummaryArea;
    @FXML private TableView<ComponentRecord> ferryComponentsTable;
    @FXML private TableColumn<ComponentRecord, String> detailCompIdCol;
    @FXML private TableColumn<ComponentRecord, String> detailCompNameCol;
    @FXML private TableColumn<ComponentRecord, String> detailCompConditionCol;

    private final ObservableList<FerryRecord> ferryList = FXCollections.observableArrayList();
    private final ObservableList<ComponentRecord> ferryComponents = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        recordFerryIdCol.setCellValueFactory(new PropertyValueFactory<>("ferryId"));
        recordNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        recordClassCol.setCellValueFactory(new PropertyValueFactory<>("vesselClass"));
        recordStatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        detailCompIdCol.setCellValueFactory(new PropertyValueFactory<>("componentId"));
        detailCompNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        detailCompConditionCol.setCellValueFactory(new PropertyValueFactory<>("condition"));

        ferryList.setAll(DataStore.loadList(DataStore.FERRIES_FILE));
        ferryRecordsTable.setItems(ferryList);
    }

    @FXML
    public void handleViewFerryDetails(ActionEvent event) {
        FerryRecord selected = ferryRecordsTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            new Alert(Alert.AlertType.WARNING, "Please select a ferry first").showAndWait();
            return;
        }
        recordsErrorLabel.setText("");
        generalInfoArea.setText(
                "Ferry ID: " + selected.getFerryId() + "\n" +
                "Name: " + selected.getName() + "\n" +
                "Class: " + selected.getVesselClass() + "\n" +
                "Status: " + selected.getStatus() + "\n" +
                "Commissioning Date: " + selected.getCommissioningDate() + "\n" +
                "Certificate Expiry: " + selected.getCertificateExpiry() + "\n" +
                "Tank Capacity: " + selected.getTankCapacity() + " L"
        );
        statusHistoryArea.setText(selected.getStatusHistory());
        defectRepairSummaryArea.setText("Active Defects: " + selected.getActiveDefects() + "\n\n" + selected.getDefectRepairSummary());

        ferryComponents.clear();
        List<ComponentRecord> allComps = DataStore.loadList(DataStore.COMPONENTS_FILE);
        for (ComponentRecord c : allComps) {
            if (selected.getFerryId().equals(c.getFerryId())) {
                ferryComponents.add(c);
            }
        }
        ferryComponentsTable.setItems(ferryComponents);
    }

    @FXML
    public void handleBackToList(ActionEvent event) {
        ferryRecordsTable.getSelectionModel().clearSelection();
        generalInfoArea.clear();
        statusHistoryArea.clear();
        defectRepairSummaryArea.clear();
        ferryComponents.clear();
        recordsErrorLabel.setText("");
    }
}
