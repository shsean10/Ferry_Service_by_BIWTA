package SEAN_2412489.HeadOfMaintenance;

import SEAN_2412489.nonUser.ComponentRecord;
import SEAN_2412489.nonUser.DataStore;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class ComponentLifecycleController {

    @FXML private Button loadForUpdateBtn;
    @FXML private TableView<ComponentRecord> componentTable;
    @FXML private TableColumn<ComponentRecord, String> compIdCol;
    @FXML private TableColumn<ComponentRecord, String> compNameCol;
    @FXML private TableColumn<ComponentRecord, String> compFerryIdCol;
    @FXML private TableColumn<ComponentRecord, LocalDate> installDateCol;
    @FXML private TableColumn<ComponentRecord, Integer> runningHoursCol;
    @FXML private TableColumn<ComponentRecord, Integer> expectedLifeCol;
    @FXML private TableColumn<ComponentRecord, Integer> remainingLifeCol;
    @FXML private TableColumn<ComponentRecord, String> conditionCol;
    @FXML private TextField runningHoursField;
    @FXML private DatePicker lastServiceDatePicker;
    @FXML private DatePicker replacementDatePicker;
    @FXML private ComboBox<String> conditionComboBox;
    @FXML private TextField remarksField;
    @FXML private Button saveChangesButton;
    @FXML private Label lifecycleStatusLabel;

    private final ObservableList<ComponentRecord> components = FXCollections.observableArrayList();
    private ComponentRecord selectedComponent = null;

    @FXML
    public void initialize() {
        compIdCol.setCellValueFactory(new PropertyValueFactory<>("componentId"));
        compNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        compFerryIdCol.setCellValueFactory(new PropertyValueFactory<>("ferryId"));
        installDateCol.setCellValueFactory(new PropertyValueFactory<>("installDate"));
        runningHoursCol.setCellValueFactory(new PropertyValueFactory<>("runningHours"));
        expectedLifeCol.setCellValueFactory(new PropertyValueFactory<>("expectedLife"));
        remainingLifeCol.setCellValueFactory(new PropertyValueFactory<>("remainingLife"));
        conditionCol.setCellValueFactory(new PropertyValueFactory<>("condition"));

        conditionComboBox.setItems(FXCollections.observableArrayList("Good", "Worn", "Replace Soon", "Replaced"));
        components.setAll(DataStore.loadList(DataStore.COMPONENTS_FILE));
        componentTable.setItems(components);
    }

    @FXML
    public void handleLoadSelectedComponent(ActionEvent event) {
        ComponentRecord row = componentTable.getSelectionModel().getSelectedItem();
        if (row == null) {
            new Alert(Alert.AlertType.WARNING, "Please select a component first").showAndWait();
            return;
        }
        selectedComponent = row;
        runningHoursField.setText(String.valueOf(row.getRunningHours()));
        lastServiceDatePicker.setValue(row.getLastServiceDate());
        replacementDatePicker.setValue(row.getReplacementDate());
        conditionComboBox.setValue(row.getCondition());
        remarksField.setText(row.getRemarks() == null ? "" : row.getRemarks());
        lifecycleStatusLabel.setStyle("-fx-text-fill: #1b365d;");
        lifecycleStatusLabel.setText("Loaded " + row.getComponentId() + " for update.");
    }

    @FXML
    public void handleSaveComponentChanges(ActionEvent event) {
        if (selectedComponent == null) {
            new Alert(Alert.AlertType.WARNING, "Please select a component and click Update Lifecycle Data first.").showAndWait();
            return;
        }
        String hrsText = runningHoursField.getText() == null ? "" : runningHoursField.getText().trim();
        LocalDate serviceDate = lastServiceDatePicker.getValue();
        LocalDate replaceDate = replacementDatePicker.getValue();
        String condition = conditionComboBox.getValue();
        String remarks = remarksField.getText() == null ? "" : remarksField.getText().trim();

        if (hrsText.isEmpty() || serviceDate == null || condition == null) {
            showError("Running hours, last service date, and condition are required.");
            return;
        }

        int newHours;
        try {
            newHours = Integer.parseInt(hrsText);
        } catch (NumberFormatException e) {
            showError("Running hours must be a valid integer.");
            return;
        }

        if (newHours < selectedComponent.getRunningHours()) {
            showError("Running hours cannot be less than the previous value (" + selectedComponent.getRunningHours() + ").");
            return;
        }
        if (serviceDate.isAfter(LocalDate.now())) {
            showError("Last service date cannot be in the future.");
            return;
        }
        if (replaceDate != null && replaceDate.isBefore(selectedComponent.getInstallDate())) {
            showError("Replacement date cannot be before install date (" + selectedComponent.getInstallDate() + ").");
            return;
        }

        selectedComponent.setRunningHours(newHours);
        selectedComponent.setLastServiceDate(serviceDate);
        selectedComponent.setReplacementDate(replaceDate);
        selectedComponent.setRemarks(remarks);

        if (selectedComponent.getRemainingLife() <= selectedComponent.getExpectedLife() * 0.10) {
            selectedComponent.setCondition("Replace Soon");
            conditionComboBox.setValue("Replace Soon");
        } else {
            selectedComponent.setCondition(condition);
        }

        DataStore.saveList(DataStore.COMPONENTS_FILE, components);
        componentTable.refresh();
        lifecycleStatusLabel.setStyle("-fx-text-fill: #27ae60;");
        lifecycleStatusLabel.setText("Component Data Updated. Remaining Life: " + selectedComponent.getRemainingLife() + " hrs.");
    }

    private void showError(String msg) {
        lifecycleStatusLabel.setStyle("-fx-text-fill: #c0392b;");
        lifecycleStatusLabel.setText(msg);
    }
}
