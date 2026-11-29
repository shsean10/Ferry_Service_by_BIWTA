package SEAN_2412489.HeadOfMaintenance;

import SEAN_2412489.nonUser.DataStore;
import SEAN_2412489.nonUser.FerryRecord;
import SEAN_2412489.nonUser.FerryTripSlot;
import SEAN_2412489.nonUser.ScheduledJobRecord;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public class ScheduleMaintenanceController {

    @FXML private ComboBox<String> schedFerryIdComboBox;
    @FXML private ComboBox<String> jobTypeComboBox;
    @FXML private DatePicker startDatePicker;
    @FXML private TextField startTimeField;
    @FXML private TextField expectedDurationField;
    @FXML private TextField assignedTeamField;
    @FXML private TextArea jobDescriptionArea;
    @FXML private Button scheduleJobButton;
    @FXML private Label scheduleStatusLabel;
    @FXML private TableView<ScheduledJobRecord> scheduledJobsTable;
    @FXML private TableColumn<ScheduledJobRecord, String> jobIdCol;
    @FXML private TableColumn<ScheduledJobRecord, String> jobFerryIdCol;
    @FXML private TableColumn<ScheduledJobRecord, String> jobTypeCol;
    @FXML private TableColumn<ScheduledJobRecord, String> jobStartCol;
    @FXML private TableColumn<ScheduledJobRecord, Double> jobDurationCol;
    @FXML private TableColumn<ScheduledJobRecord, String> jobTeamCol;
    @FXML private TableColumn<ScheduledJobRecord, String> jobStatusCol;

    private final ObservableList<ScheduledJobRecord> jobsList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        jobIdCol.setCellValueFactory(new PropertyValueFactory<>("jobId"));
        jobFerryIdCol.setCellValueFactory(new PropertyValueFactory<>("ferryId"));
        jobTypeCol.setCellValueFactory(new PropertyValueFactory<>("jobType"));
        jobStartCol.setCellValueFactory(new PropertyValueFactory<>("startFormatted"));
        jobDurationCol.setCellValueFactory(new PropertyValueFactory<>("durationHours"));
        jobTeamCol.setCellValueFactory(new PropertyValueFactory<>("assignedTeam"));
        jobStatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        List<FerryRecord> ferries = DataStore.loadList(DataStore.FERRIES_FILE);
        ObservableList<String> ids = FXCollections.observableArrayList();
        for (FerryRecord f : ferries) ids.add(f.getFerryId());
        schedFerryIdComboBox.setItems(ids);

        jobTypeComboBox.setItems(FXCollections.observableArrayList("Scheduled Maintenance", "Repair"));
        startDatePicker.setValue(LocalDate.now());

        jobsList.setAll(DataStore.loadList(DataStore.JOBS_FILE));
        scheduledJobsTable.setItems(jobsList);
    }

    @FXML
    public void handleScheduleJob(ActionEvent event) {
        String ferryId = schedFerryIdComboBox.getValue();
        String jobType = jobTypeComboBox.getValue();
        LocalDate startDate = startDatePicker.getValue();
        String timeText = startTimeField.getText() == null ? "" : startTimeField.getText().trim();
        String durText = expectedDurationField.getText() == null ? "" : expectedDurationField.getText().trim();
        String team = assignedTeamField.getText() == null ? "" : assignedTeamField.getText().trim();
        String desc = jobDescriptionArea.getText() == null ? "" : jobDescriptionArea.getText().trim();

        if (ferryId == null || jobType == null || startDate == null || timeText.isEmpty()
                || durText.isEmpty() || team.isEmpty() || desc.isEmpty()) {
            showError("All fields are required.");
            return;
        }
        if (startDate.isBefore(LocalDate.now())) {
            showError("Start date cannot be in the past.");
            return;
        }

        LocalTime startTime;
        try {
            startTime = LocalTime.parse(timeText);
        } catch (Exception e) {
            showError("Start Time must be in HH:mm format (e.g., 09:30).");
            return;
        }

        double duration;
        try {
            duration = Double.parseDouble(durText);
        } catch (NumberFormatException e) {
            showError("Expected duration must be a number.");
            return;
        }
        if (duration <= 0) {
            showError("Duration must be a positive number.");
            return;
        }

        LocalDateTime newStart = LocalDateTime.of(startDate, startTime);
        LocalDateTime newEnd = newStart.plusMinutes((long) (duration * 60));

        for (ScheduledJobRecord existing : jobsList) {
            if (existing.getFerryId().equals(ferryId) && "Scheduled".equalsIgnoreCase(existing.getStatus())) {
                LocalDateTime exStart = existing.getStartDateTime();
                LocalDateTime exEnd = exStart.plusMinutes((long) (existing.getDurationHours() * 60));
                if (newStart.isBefore(exEnd) && exStart.isBefore(newEnd)) {
                    new Alert(Alert.AlertType.ERROR,
                            "Schedule Conflict with existing job: " + existing.getJobId()).showAndWait();
                    return;
                }
            }
        }

        List<FerryTripSlot> trips = DataStore.loadList(DataStore.TRIPS_FILE);
        for (FerryTripSlot trip : trips) {
            if (trip.getFerryId().equals(ferryId) && trip.getTravelDate().equals(startDate)) {
                LocalTime tripTime = LocalTime.parse(trip.getDepartureTime());
                LocalDateTime tripDT = LocalDateTime.of(trip.getTravelDate(), tripTime);
                if (!tripDT.isBefore(newStart) && !tripDT.isAfter(newEnd)) {
                    new Alert(Alert.AlertType.ERROR,
                            "Schedule Conflict with assigned trip: " + trip.getTripId() + " at " + trip.getDepartureTime()).showAndWait();
                    return;
                }
            }
        }

        String jobId = "JOB-" + (301 + jobsList.size());
        ScheduledJobRecord newJob = new ScheduledJobRecord(jobId, ferryId, jobType, newStart, duration, team, desc, "Scheduled", "");
        jobsList.add(newJob);
        DataStore.saveList(DataStore.JOBS_FILE, jobsList);

        scheduleStatusLabel.setStyle("-fx-text-fill: #27ae60;");
        scheduleStatusLabel.setText("Maintenance Scheduled Successfully (" + jobId + "). Terminal Manager notified.");
        new Alert(Alert.AlertType.INFORMATION, "Maintenance Scheduled Successfully. Job ID: " + jobId).showAndWait();

        startTimeField.clear();
        expectedDurationField.clear();
        assignedTeamField.clear();
        jobDescriptionArea.clear();
    }

    private void showError(String msg) {
        scheduleStatusLabel.setStyle("-fx-text-fill: #c0392b;");
        scheduleStatusLabel.setText(msg);
    }
}
