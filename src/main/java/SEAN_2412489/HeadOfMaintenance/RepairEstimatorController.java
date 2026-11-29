package SEAN_2412489.HeadOfMaintenance;

import SEAN_2412489.nonUser.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDateTime;
import java.util.List;

public class RepairEstimatorController {

    @FXML private ComboBox<String> estFerryIdComboBox;
    @FXML private ComboBox<String> estComponentComboBox;
    @FXML private ComboBox<String> repairTypeComboBox;
    @FXML private TextField technicianCountField;
    @FXML private TextField labourRateField;
    @FXML private ComboBox<SparePartRecord> sparePartComboBox;
    @FXML private TextField partQtyField;
    @FXML private Button addPartToEstButton;
    @FXML private TableView<RepairEstimateItem> selectedPartsTable;
    @FXML private TableColumn<RepairEstimateItem, String> estPartCodeCol;
    @FXML private TableColumn<RepairEstimateItem, String> estPartNameCol;
    @FXML private TableColumn<RepairEstimateItem, Integer> estPartQtyCol;
    @FXML private TableColumn<RepairEstimateItem, Double> estPartUnitPriceCol;
    @FXML private TableColumn<RepairEstimateItem, Double> estPartSubtotalCol;
    @FXML private Button calculateEstimateButton;
    @FXML private Button saveEstimateButton;
    @FXML private Label estimatorErrorLabel;
    @FXML private Label estRepairTimeLabel;
    @FXML private Label estLabourCostLabel;
    @FXML private Label estPartsCostLabel;
    @FXML private Label estTotalCostLabel;

    private final ObservableList<RepairEstimateItem> selectedItems = FXCollections.observableArrayList();
    private double lastRepairHours = 0;
    private double lastLabourCost = 0;
    private double lastPartsCost = 0;
    private double lastTotalCost = 0;
    private String stockNote = "In Stock";

    @FXML
    public void initialize() {
        estPartCodeCol.setCellValueFactory(new PropertyValueFactory<>("partCode"));
        estPartNameCol.setCellValueFactory(new PropertyValueFactory<>("partName"));
        estPartQtyCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        estPartUnitPriceCol.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        estPartSubtotalCol.setCellValueFactory(new PropertyValueFactory<>("subtotal"));

        List<FerryRecord> ferries = DataStore.loadList(DataStore.FERRIES_FILE);
        ObservableList<String> ferryIds = FXCollections.observableArrayList();
        for (FerryRecord f : ferries) ferryIds.add(f.getFerryId());
        estFerryIdComboBox.setItems(ferryIds);

        List<ComponentRecord> comps = DataStore.loadList(DataStore.COMPONENTS_FILE);
        ObservableList<String> compNames = FXCollections.observableArrayList();
        for (ComponentRecord c : comps) {
            if (!compNames.contains(c.getName())) compNames.add(c.getName());
        }
        estComponentComboBox.setItems(compNames);

        repairTypeComboBox.setItems(FXCollections.observableArrayList("Minor Repair", "Major Overhaul", "Replacement"));

        List<SparePartRecord> parts = DataStore.loadList(DataStore.PARTS_FILE);
        sparePartComboBox.setItems(FXCollections.observableArrayList(parts));
        selectedPartsTable.setItems(selectedItems);
    }

    @FXML
    public void handleAddPartToEstimate(ActionEvent event) {
        SparePartRecord part = sparePartComboBox.getValue();
        String qtyText = partQtyField.getText() == null ? "" : partQtyField.getText().trim();
        if (part == null || qtyText.isEmpty()) {
            estimatorErrorLabel.setText("Select a spare part and enter quantity.");
            return;
        }
        int qty;
        try {
            qty = Integer.parseInt(qtyText);
        } catch (NumberFormatException e) {
            estimatorErrorLabel.setText("Part quantity must be a positive integer.");
            return;
        }
        if (qty <= 0) {
            estimatorErrorLabel.setText("Part quantity must be positive.");
            return;
        }
        selectedItems.add(new RepairEstimateItem(part.getPartCode(), part.getPartName(), qty, part.getUnitPrice()));
        partQtyField.clear();
        estimatorErrorLabel.setText("");
    }

    @FXML
    public void handleCalculateEstimate(ActionEvent event) {
        String ferryId = estFerryIdComboBox.getValue();
        String comp = estComponentComboBox.getValue();
        String repairType = repairTypeComboBox.getValue();
        String techText = technicianCountField.getText() == null ? "" : technicianCountField.getText().trim();
        String rateText = labourRateField.getText() == null ? "" : labourRateField.getText().trim();

        if (ferryId == null || comp == null || repairType == null || techText.isEmpty() || rateText.isEmpty()) {
            estimatorErrorLabel.setStyle("-fx-text-fill: #c0392b;");
            estimatorErrorLabel.setText("Please fill all required fields.");
            return;
        }

        int technicians;
        double labourRate;
        try {
            technicians = Integer.parseInt(techText);
            labourRate = Double.parseDouble(rateText);
        } catch (NumberFormatException e) {
            estimatorErrorLabel.setStyle("-fx-text-fill: #c0392b;");
            estimatorErrorLabel.setText("Technicians and Labour Rate must be numeric.");
            return;
        }
        if (technicians < 1) {
            estimatorErrorLabel.setStyle("-fx-text-fill: #c0392b;");
            estimatorErrorLabel.setText("Number of technicians must be at least 1.");
            return;
        }
        if (labourRate <= 0) {
            estimatorErrorLabel.setStyle("-fx-text-fill: #c0392b;");
            estimatorErrorLabel.setText("Labour rate must be positive.");
            return;
        }

        List<SparePartRecord> inventory = DataStore.loadList(DataStore.PARTS_FILE);
        StringBuilder shortParts = new StringBuilder();
        for (RepairEstimateItem item : selectedItems) {
            for (SparePartRecord inv : inventory) {
                if (inv.getPartCode().equals(item.getPartCode()) && inv.getQuantityInStock() < item.getQuantity()) {
                    if (shortParts.length() > 0) shortParts.append(", ");
                    shortParts.append(inv.getPartCode());
                }
            }
        }
        if (shortParts.length() > 0) {
            stockNote = "Parts Procurement Required";
            new Alert(Alert.AlertType.WARNING,
                    "Insufficient Stock for: " + shortParts + "\nMarked as: Parts Procurement Required").showAndWait();
        } else {
            stockNote = "In Stock";
        }

        double standardHours = switch (repairType) {
            case "Major Overhaul" -> 24.0;
            case "Replacement" -> 16.0;
            default -> 6.0;
        };

        lastRepairHours = standardHours / technicians;
        lastLabourCost = standardHours * labourRate;
        lastPartsCost = 0;
        for (RepairEstimateItem item : selectedItems) {
            lastPartsCost += item.getSubtotal();
        }
        lastTotalCost = lastLabourCost + lastPartsCost;

        estRepairTimeLabel.setText(String.format("Estimated Repair Time: %.2f hrs", lastRepairHours));
        estLabourCostLabel.setText(String.format("Labour Cost: BDT %.2f", lastLabourCost));
        estPartsCostLabel.setText(String.format("Parts Cost: BDT %.2f", lastPartsCost));
        estTotalCostLabel.setText(String.format("Total Estimated Cost: BDT %.2f (%s)", lastTotalCost, stockNote));
        estimatorErrorLabel.setText("");
    }

    @FXML
    public void handleSaveEstimate(ActionEvent event) {
        if (lastTotalCost <= 0) {
            estimatorErrorLabel.setStyle("-fx-text-fill: #c0392b;");
            estimatorErrorLabel.setText("Please calculate an estimate before saving.");
            return;
        }
        String line = LocalDateTime.now() + " | " + estFerryIdComboBox.getValue() + " | "
                + estComponentComboBox.getValue() + " | " + repairTypeComboBox.getValue()
                + " | Hours: " + String.format("%.2f", lastRepairHours)
                + " | Total: BDT " + String.format("%.2f", lastTotalCost)
                + " | " + stockNote;
        DataStore.appendTextLine(DataStore.ESTIMATES_TXT, line);
        new Alert(Alert.AlertType.INFORMATION, "Estimate Saved Successfully").showAndWait();
    }
}
