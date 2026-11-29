package SEAN_2412489;

import SEAN_2412489.nonUser.*;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class LoginController {

    @FXML private TextField userIdField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;
    @FXML private Button loginButton;

    @FXML
    public void initialize() {
        DataStore.ensureSeeded();
        errorLabel.setText("");
    }

    @FXML
    public void handleLogin(ActionEvent event) {
        errorLabel.setText("");
        String userId = userIdField.getText() == null ? "" : userIdField.getText().trim();
        String password = passwordField.getText() == null ? "" : passwordField.getText();

        // Event-2 & Event-3: Format Validation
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

        // Event-4: Query user database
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

        // Auto-unlock if 15 minutes have passed
        if (matchedUser.getLockedUntil() != null && LocalDateTime.now().isAfter(matchedUser.getLockedUntil())) {
            matchedUser.setLockedUntil(null);
            matchedUser.setFailedAttempts(0);
            DataStore.saveList(DataStore.USERS_FILE, users);
        }

        // Event-6 & Event-7: Check active and not locked before/after verification
        if (!matchedUser.isActive() || matchedUser.getLockedUntil() != null) {
            new Alert(Alert.AlertType.ERROR, "Account Locked or Inactive").showAndWait();
            passwordField.clear();
            return;
        }

        // Event-5: Verify password & handle failed attempts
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

        // Event-8: Reset failed counter, generate session token, store active profile
        matchedUser.setFailedAttempts(0);
        matchedUser.setLockedUntil(null);
        DataStore.saveList(DataStore.USERS_FILE, users);

        DataStore.sessionActive = true;
        DataStore.sessionToken = UUID.randomUUID().toString();
        DataStore.currentUserId = matchedUser.getUserId();
        DataStore.currentDriverName = matchedUser.getName();
        DataStore.currentUserRole = matchedUser.getRole();

        // Event-9: Route to Role Dashboard
        String fxmlPath;
        String windowTitle;
        if ("Head of Maintenance".equalsIgnoreCase(matchedUser.getRole())) {
            fxmlPath = "/SEAN_2412489/HeadOfMaintenance/HeadOfMaintenanceDashboard.fxml";
            windowTitle = "BIWTA Ferry Service - Head of Maintenance";
        } else if ("Vehicle Driver".equalsIgnoreCase(matchedUser.getRole())) {
            fxmlPath = "/SEAN_2412489/VehicleDriver/VehicleDriverDashboard.fxml";
            windowTitle = "BIWTA Ferry Service - Vehicle Driver";
        } else {
            new Alert(Alert.AlertType.INFORMATION,
                    "Logged in as " + matchedUser.getName() + " (" + matchedUser.getRole() + "). Dashboard for this role is handled by another module.").showAndWait();
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();
            Stage stage = (Stage) loginButton.getScene().getWindow();
            stage.setTitle(windowTitle);
            stage.setScene(new Scene(root));
            stage.centerOnScreen();
        } catch (IOException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load dashboard: " + e.getMessage()).showAndWait();
        }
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
