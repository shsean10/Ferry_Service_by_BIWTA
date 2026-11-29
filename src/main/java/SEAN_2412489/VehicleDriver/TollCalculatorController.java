package SEAN_2412489.VehicleDriver;

import SEAN_2412489.nonUser.DataStore;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class TollCalculatorController {

    @FXML private ComboBox<String> calcDepGhatComboBox;
    @FXML private ComboBox<String> calcDestGhatComboBox;
    @FXML private ComboBox<String> calcCategoryComboBox;
    @FXML private TextField vehicleWeightField;
    @FXML private TextField cargoWeightField;
    @FXML private Button calculateTollButton;
    @FXML private Label tollCalcErrorLabel;
    @FXML private Label baseTollLabel;
    @FXML private Label overweightFeeLabel;
    @FXML private Label taxVatLabel;
    @FXML private Label totalEstimateLabel;
    @FXML private Button preBookWithEstimateButton;

    @FXML
    public void initialize() {
        ObservableList<String> ghats = FXCollections.observableArrayList("Paturia", "Daulatdia", "Aricha", "Kazirhat", "Mawa", "Majhikandi");
        calcDepGhatComboBox.setItems(ghats);
        calcDestGhatComboBox.setItems(ghats);
        calcCategoryComboBox.setItems(FXCollections.observableArrayList("Car", "Bus", "Truck"));
    }

    @FXML
    public void handleCalculateToll(ActionEvent event) {
        tollCalcErrorLabel.setText("");
        String dep = calcDepGhatComboBox.getValue();
        String dest = calcDestGhatComboBox.getValue();
        String cat = calcCategoryComboBox.getValue();
        String vehWText = vehicleWeightField.getText() == null ? "" : vehicleWeightField.getText().trim();
        String cargoWText = cargoWeightField.getText() == null ? "" : cargoWeightField.getText().trim();

        if (dep == null || dest == null || cat == null || vehWText.isEmpty() || cargoWText.isEmpty()) {
            tollCalcErrorLabel.setText("All fields are required.");
            return;
        }
        if (dep.equals(dest)) {
            tollCalcErrorLabel.setText("Departure and Destination Ghat must be different.");
            return;
        }

        double vehW, cargoW;
        try {
            vehW = Double.parseDouble(vehWText);
            cargoW = Double.parseDouble(cargoWText);
        } catch (NumberFormatException e) {
            tollCalcErrorLabel.setText("Weights must be valid numbers.");
            return;
        }
        if (vehW <= 0 || cargoW < 0) {
            tollCalcErrorLabel.setText("Vehicle weight must be positive and cargo weight >= 0.");
            return;
        }

        double baseToll = switch (cat) {
            case "Bus" -> 1500.0;
            case "Truck" -> 2200.0;
            default -> 800.0;
        };
        double maxPermittedWeight = switch (cat) {
            case "Bus" -> 12000.0;
            case "Truck" -> 18000.0;
            default -> 2500.0;
        };

        double totalWeight = vehW + cargoW;
        double overweightFee = 0.0;
        if (totalWeight > maxPermittedWeight) {
            double excessKg = totalWeight - maxPermittedWeight;
            overweightFee = excessKg * 0.50; // BDT 0.50 per kg excess
            tollCalcErrorLabel.setText("Overweight Warning: Exceeds " + maxPermittedWeight + " kg limit by " + excessKg + " kg!");
        }

        double taxVat = (baseToll + overweightFee) * 0.15;
        double total = baseToll + overweightFee + taxVat;

        baseTollLabel.setText(String.format("Base Toll: BDT %.2f", baseToll));
        overweightFeeLabel.setText(String.format("Overweight Fee: BDT %.2f", overweightFee));
        taxVatLabel.setText(String.format("Tax / VAT (15%%): BDT %.2f", taxVat));
        totalEstimateLabel.setText(String.format("Total Estimated Amount: BDT %.2f", total));
    }

    @FXML
    public void handlePreBookWithEstimate(ActionEvent event) {
        DataStore.prefillDepGhat = calcDepGhatComboBox.getValue();
        DataStore.prefillDestGhat = calcDestGhatComboBox.getValue();
        DataStore.prefillCategory = calcCategoryComboBox.getValue();
        if (DataStore.openBookSlotCallback != null) {
            DataStore.openBookSlotCallback.run();
        }
    }
}
