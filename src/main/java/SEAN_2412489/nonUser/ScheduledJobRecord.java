package SEAN_2412489.nonUser;

import java.io.Serializable;
import java.time.LocalDateTime;

public class ScheduledJobRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private String jobId;
    private String ferryId;
    private String jobType;
    private LocalDateTime startDateTime;
    private double durationHours;
    private String assignedTeam;
    private String description;
    private String status;
    private String reservedPartCodes;

    public ScheduledJobRecord(String jobId, String ferryId, String jobType, LocalDateTime startDateTime,
                              double durationHours, String assignedTeam, String description,
                              String status, String reservedPartCodes) {
        this.jobId = jobId;
        this.ferryId = ferryId;
        this.jobType = jobType;
        this.startDateTime = startDateTime;
        this.durationHours = durationHours;
        this.assignedTeam = assignedTeam;
        this.description = description;
        this.status = status;
        this.reservedPartCodes = reservedPartCodes;
    }

    public String getJobId() { return jobId; }
    public String getFerryId() { return ferryId; }
    public String getJobType() { return jobType; }
    public LocalDateTime getStartDateTime() { return startDateTime; }
    public String getStartFormatted() {
        return startDateTime == null ? "" : startDateTime.toString().replace('T', ' ');
    }
    public double getDurationHours() { return durationHours; }
    public String getAssignedTeam() { return assignedTeam; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
    public String getReservedPartCodes() { return reservedPartCodes; }
}
