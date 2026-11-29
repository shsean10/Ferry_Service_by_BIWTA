package com.example.ferry_service_by_biwta.Sameer2411709;

import java.io.Serializable;
import java.time.LocalDate;

public class IncidentMission implements Serializable {
    private String missionId;
    private String ferryId;
    private String location;
    private String incidentType;
    private int casualtyCount;
    private int rescuedCount;
    private LocalDate incidentDate;
    private String status;

    public IncidentMission(String missionId, String ferryId, String location, String incidentType,
                           int casualtyCount, int rescuedCount, LocalDate incidentDate, String status) {
        this.missionId = missionId;
        this.ferryId = ferryId;
        this.location = location;
        this.incidentType = incidentType;
        this.casualtyCount = casualtyCount;
        this.rescuedCount = rescuedCount;
        this.incidentDate = incidentDate;
        this.status = status;
    }

    public String getMissionId() { return missionId; }
    public void setMissionId(String missionId) { this.missionId = missionId; }

    public String getFerryId() { return ferryId; }
    public void setFerryId(String ferryId) { this.ferryId = ferryId; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getIncidentType() { return incidentType; }
    public void setIncidentType(String incidentType) { this.incidentType = incidentType; }

    public int getCasualtyCount() { return casualtyCount; }
    public void setCasualtyCount(int casualtyCount) { this.casualtyCount = casualtyCount; }

    public int getRescuedCount() { return rescuedCount; }
    public void setRescuedCount(int rescuedCount) { this.rescuedCount = rescuedCount; }

    public LocalDate getIncidentDate() { return incidentDate; }
    public void setIncidentDate(LocalDate incidentDate) { this.incidentDate = incidentDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}