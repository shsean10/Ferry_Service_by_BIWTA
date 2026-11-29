package Shaykh_2412506.controller;
import Shaykh_2412506.User.trip;
import javafx.scene.control.*;
import javafx.event.ActionEvent;

public class delayedTripsController
{
    @javafx.fxml.FXML
    private Button saveDelayButton;
    @javafx.fxml.FXML
    private Label delayReasonLabel;
    @javafx.fxml.FXML
    private Button backToHomeButton;
    @javafx.fxml.FXML
    private TableColumn<trip, String> tripIdCol;
    @javafx.fxml.FXML
    private TextField departureTimeTF;
    @javafx.fxml.FXML
    private DatePicker departureDateDP;
    @javafx.fxml.FXML
    private TableView<trip, String> delayedTripTableView;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleBackToHomeButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleSaveDelayButton(ActionEvent actionEvent) {
    }
}