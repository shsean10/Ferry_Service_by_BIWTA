package login;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import nonUser.DataStore;
import nonUser.UserAccount;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class LoginController {

    private static final String COMMON_USER_ID = "2222";

    @FXML private ComboBox<String> userTypeComboBox;
    @FXML private TextField userIdField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;
    @FXML private Button loginButton;

    @FXML
    public void initialize() {
        DataStore.ensureSeeded();
        userTypeComboBox.setItems(FXCollections.observableArrayList(
                "BIWTA Chairman",
                "SAR Head",
                "Terminal Manager",
                "Ferry Captain",
                "Ferry Passenger / Commuter",
                "Marine Safety & Traffic Officer",
                "Head of Maintenance",
                "Vehicle Driver"
        ));
        errorLabel.setText("");
    }

    @FXML
    public void handleLogin(ActionEvent event) {
        errorLabel.setText("");
        String selectedRole = userTypeComboBox.getValue();
        String userId = userIdField.getText() == null ? "" : userIdField.getText().trim();
        String password = passwordField.getText() == null ? "" : passwordField.getText();

        if (selectedRole == null || selectedRole.isEmpty()) {
            errorLabel.setText("Please select a User Type first.");
            return;
        }

        // Format validation (CRA Process-1)
        if (!userId.matches("^\\d{4}$|^\\d{7}$")) {
            errorLabel.setText("ID must be 4 or 7 digits");
            userIdField.clear();
            passwordField.clear();
            return;
        }
        if (!isValidPasswordFormat(password)) {
            errorLabel.setText("Password must be 8-20 characters with uppercase, lowercase, digit and special character, and no spaces");
            userIdField.clear();
            passwordField.clear();
            return;
        }

        // Query user database
        List<UserAccount> users = DataStore.loadList(DataStore.USERS_FILE);
        UserAccount matchedUser = null;
        for (UserAccount u : users) {
            if (u.getUserId().equals(userId)) {
                matchedUser = u;
                break;
            }
        }

        if (matchedUser == null) {
            new Alert(Alert.AlertType.ERROR, "Incorrect ID or Password").showAndWait();
            passwordField.clear();
            return;
        }

        // Auto-unlock after 15 minutes
        if (matchedUser.getLockedUntil() != null && LocalDateTime.now().isAfter(matchedUser.getLockedUntil())) {
            matchedUser.setLockedUntil(null);
            matchedUser.setFailedAttempts(0);
            DataStore.saveList(DataStore.USERS_FILE, users);
        }

        if (!matchedUser.isActive() || matchedUser.getLockedUntil() != null) {
            new Alert(Alert.AlertType.ERROR, "Account Locked or Inactive").showAndWait();
            passwordField.clear();
            return;
        }

        // Verify password & track failed attempts
        if (!matchedUser.getPassword().equals(password)) {
            int attempts = matchedUser.getFailedAttempts() + 1;
            matchedUser.setFailedAttempts(attempts);
            if (attempts >= 5) {
                matchedUser.setLockedUntil(LocalDateTime.now().plusMinutes(15));
                DataStore.saveList(DataStore.USERS_FILE, users);
                passwordField.clear();
                new Alert(Alert.AlertType.ERROR, "Account Locked. Try Again Later").showAndWait();
            } else {
                DataStore.saveList(DataStore.USERS_FILE, users);
                passwordField.clear();
                new Alert(Alert.AlertType.ERROR, "Incorrect ID or Password (Attempt " + attempts + "/5)").showAndWait();
            }
            return;
        }

        // Common User ID (2222) can access whichever User Type is selected;
        // role-specific IDs must match the selected User Type.
        if (!COMMON_USER_ID.equals(matchedUser.getUserId())
                && !selectedRole.equalsIgnoreCase(matchedUser.getRole())) {
            errorLabel.setText("This User ID does not belong to " + selectedRole + ".");
            passwordField.clear();
            return;
        }

        // Reset failed attempts & initialize session
        matchedUser.setFailedAttempts(0);
        matchedUser.setLockedUntil(null);
        DataStore.saveList(DataStore.USERS_FILE, users);

        DataStore.sessionActive = true;
        DataStore.sessionToken = UUID.randomUUID().toString();
        DataStore.currentUserId = matchedUser.getUserId();
        DataStore.currentDriverName = matchedUser.getName();
        DataStore.currentUserRole = selectedRole;

        String fxmlPath = getDashboardPath(selectedRole);
        if (fxmlPath == null) {
            new Alert(Alert.AlertType.ERROR, "No dashboard found for role: " + selectedRole).showAndWait();
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();
            Stage stage = (Stage) loginButton.getScene().getWindow();
            stage.setTitle("BIWTA Ferry Service - " + selectedRole);
            stage.setScene(new Scene(root));
            stage.centerOnScreen();
        } catch (IOException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load dashboard: " + e.getMessage()).showAndWait();
        }
    }

    private String getDashboardPath(String role) {
        return switch (role) {
            case "BIWTA Chairman" -> "/Sameer_2411709/BIWTAChairmanDashboard.fxml";
            case "SAR Head" -> "/Sameer_2411709/SARHeadDashboard.fxml";
            case "Terminal Manager" -> "/Shaykh_2412506/TerminalManager/terminalManagerView.fxml";
            case "Ferry Captain" -> "/Shaykh_2412506/FerryCaptain/ferryCaptainView.fxml";
            case "Ferry Passenger / Commuter" -> "/Noor_2222161/passenger-dashboard.fxml";
            case "Marine Safety & Traffic Officer" -> "/Noor_2222161/officer-dashboard.fxml";
            case "Head of Maintenance" -> "/SEAN_2412489/HeadOfMaintenance/HeadOfMaintenanceDashboard.fxml";
            case "Vehicle Driver" -> "/SEAN_2412489/VehicleDriver/VehicleDriverDashboard.fxml";
            default -> null;
        };
    }

    private boolean isValidPasswordFormat(String password) {
        if (password.length() < 8 || password.length() > 20 || password.contains(" ")) {
            return false;
        }
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else hasSpecial = true;
        }
        return hasUpper && hasLower && hasDigit && hasSpecial;
    }
}
