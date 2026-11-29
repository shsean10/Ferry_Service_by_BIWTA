package SEAN_2412489.HeadOfMaintenance;

import SEAN_2412489.nonUser.DataStore;
import SEAN_2412489.nonUser.ScheduledJobRecord;
import SEAN_2412489.nonUser.SparePartRecord;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;
import java.util.Optional;

public class SparePartsInventoryController {

    @FXML private Button addNewPartButton;
    @FXML private Button updateStockButton;
    @FXML private Button removePartButton;
    @FXML private TableView<SparePartRecord> sparePartsTable;
    @FXML private TableColumn<SparePartRecord, String> partCodeCol;
    @FXML private TableColumn<SparePartRecord, String> partNameCol;
    @FXML private TableColumn<SparePartRecord, String> compatibleTargetCol;
    @FXML private TableColumn<SparePartRecord, Integer> qtyInStockCol;
    @FXML private TableColumn<SparePartRecord, Integer> minLevelCol;
    @FXML private TableColumn<SparePartRecord, Double> unitPriceCol;
    @FXML private TextField partCodeField;
    @FXML private TextField partNameField;
    @FXML private TextField quantityField;
    @FXML private TextField minimumLevelField;
    @FXML private TextField unitPriceField;
    @FXML private TextField supplierField;
    @FXML private TextField compatibleTargetField;
    @FXML private Button savePartButton;
    @FXML private Label inventoryStatusLabel;

    private final ObservableList<SparePartRecord> partsList = FXCollections.observableArrayList();
    private boolean updateMode = false;

    @FXML
    public void initialize() {
        partCodeCol.setCellValueFactory(new PropertyValueFactory<>("partCode"));
        partNameCol.setCellValueFactory(new PropertyValueFactory<>("partName"));
        compatibleTargetCol.setCellValueFactory(new PropertyValueFactory<>("compatibleTarget"));
        qtyInStockCol.setCellValueFactory(new PropertyValueFactory<>("quantityInStock"));
        minLevelCol.setCellValueFactory(new PropertyValueFactory<>("minimumLevel"));
        unitPriceCol.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));

        sparePartsTable.setRowFactory(tv -> new TableRow<>() {
            @Override
            protected void updateItem(SparePartRecord item, boolean empty) {
                super.updateItem(item, empty);
                if (item == null || empty) {
                    setStyle("");
                } else if (item.getQuantityInStock() < item.getMinimumLevel()) {
                    setStyle("-fx-background-color: #fadbd8;");
                } else {
                    setStyle("");
                }
            }
        });

        partsList.setAll(DataStore.loadList(DataStore.PARTS_FILE));
        sparePartsTable.setItems(partsList);
    }

    @FXML
    public void handlePrepareNewPart(ActionEvent event) {
        updateMode = false;
        partCodeField.setDisable(false);
        partCodeField.clear();
        partNameField.clear();
        quantityField.clear();
        minimumLevelField.clear();
        unitPriceField.clear();
        supplierField.clear();
        compatibleTargetField.clear();
        inventoryStatusLabel.setStyle("-fx-text-fill: #1b365d;");
        inventoryStatusLabel.setText("Enter details for new part.");
    }

    @FXML
    public void handlePrepareUpdateStock(ActionEvent event) {
        SparePartRecord selected = sparePartsTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            new Alert(Alert.AlertType.WARNING, "Please select a part row first.").showAndWait();
            return;
        }
        updateMode = true;
        partCodeField.setDisable(true);
        partCodeField.setText(selected.getPartCode());
        partNameField.setText(selected.getPartName());
        quantityField.setText(String.valueOf(selected.getQuantityInStock()));
        minimumLevelField.setText(String.valueOf(selected.getMinimumLevel()));
        unitPriceField.setText(String.valueOf(selected.getUnitPrice()));
        supplierField.setText(selected.getSupplier());
        compatibleTargetField.setText(selected.getCompatibleTarget());
        inventoryStatusLabel.setStyle("-fx-text-fill: #1b365d;");
        inventoryStatusLabel.setText("Updating " + selected.getPartCode());
    }

    @FXML
    public void handleSavePart(ActionEvent event) {
        String code = partCodeField.getText() == null ? "" : partCodeField.getText().trim();
        String name = partNameField.getText() == null ? "" : partNameField.getText().trim();
        String qtyText = quantityField.getText() == null ? "" : quantityField.getText().trim();
        String minText = minimumLevelField.getText() == null ? "" : minimumLevelField.getText().trim();
        String priceText = unitPriceField.getText() == null ? "" : unitPriceField.getText().trim();
        String supplier = supplierField.getText() == null ? "" : supplierField.getText().trim();
        String compat = compatibleTargetField.getText() == null ? "" : compatibleTargetField.getText().trim();

        if (code.isEmpty() || name.isEmpty() || qtyText.isEmpty() || minText.isEmpty() || priceText.isEmpty() || supplier.isEmpty()) {
            showError("All required fields must be filled.");
            return;
        }

        int qty, minLvl;
        double price;
        try {
            qty = Integer.parseInt(qtyText);
            minLvl = Integer.parseInt(minText);
        } catch (NumberFormatException e) {
            showError("Quantity and Minimum Level must be whole numbers.");
            return;
        }
        try {
            price = Double.parseDouble(priceText);
        } catch (NumberFormatException e) {
            showError("Unit Price must be a valid number.");
            return;
        }

        if (qty < 0 || minLvl < 0 || price <= 0) {
            showError("Quantity/Minimum must be >= 0 and Unit Price must be > 0.");
            return;
        }

        SparePartRecord existing = findPartByCode(code);
        if (!updateMode) {
            if (existing != null) {
                new Alert(Alert.AlertType.ERROR, "Part Code Already Exists").showAndWait();
                return;
            }
            partsList.add(new SparePartRecord(code, name, compat.isEmpty() ? "General" : compat, qty, minLvl, price, supplier));
        } else {
            if (existing == null) {
                new Alert(Alert.AlertType.ERROR, "Part Not Found").showAndWait();
                return;
            }
            existing.setPartName(name);
            existing.setQuantityInStock(qty);
            existing.setMinimumLevel(minLvl);
            existing.setUnitPrice(price);
            existing.setSupplier(supplier);
            existing.setCompatibleTarget(compat.isEmpty() ? "General" : compat);
        }

        DataStore.saveList(DataStore.PARTS_FILE, partsList);
        sparePartsTable.refresh();
        inventoryStatusLabel.setStyle("-fx-text-fill: #27ae60;");
        inventoryStatusLabel.setText("Inventory Updated.");
    }

    @FXML
    public void handleRemovePart(ActionEvent event) {
        SparePartRecord selected = sparePartsTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            new Alert(Alert.AlertType.WARNING, "Please select a part to remove.").showAndWait();
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Are you sure you want to remove this part?", ButtonType.OK, ButtonType.CANCEL);
        Optional<ButtonType> res = confirm.showAndWait();
        if (res.isEmpty() || res.get() != ButtonType.OK) {
            return;
        }

        List<ScheduledJobRecord> jobs = DataStore.loadList(DataStore.JOBS_FILE);
        for (ScheduledJobRecord job : jobs) {
            if ("Scheduled".equalsIgnoreCase(job.getStatus())
                    && job.getReservedPartCodes() != null
                    && job.getReservedPartCodes().contains(selected.getPartCode())) {
                new Alert(Alert.AlertType.ERROR, "Part Is Reserved for a Scheduled Job (" + job.getJobId() + ")").showAndWait();
                return;
            }
        }

        partsList.remove(selected);
        DataStore.saveList(DataStore.PARTS_FILE, partsList);
        inventoryStatusLabel.setStyle("-fx-text-fill: #27ae60;");
        inventoryStatusLabel.setText("Part removed from inventory.");
    }

    private SparePartRecord findPartByCode(String code) {
        for (SparePartRecord p : partsList) {
            if (p.getPartCode().equalsIgnoreCase(code)) return p;
        }
        return null;
    }

    private void showError(String msg) {
        inventoryStatusLabel.setStyle("-fx-text-fill: #c0392b;");
        inventoryStatusLabel.setText(msg);
    }
}
