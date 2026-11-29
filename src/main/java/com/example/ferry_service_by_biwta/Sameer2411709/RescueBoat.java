package com.example.ferry_service_by_biwta.Sameer2411709;

import java.io.Serializable;
import java.time.LocalDate;

public class RescueBoat implements Serializable {
    private String boatId;
    private String boatName;
    private String assignedMissionId;
    private int crewCount;
    private LocalDate dispatchDate;
    private String status;

    public RescueBoat(String boatId, String boatName, String assignedMissionId,
                      int crewCount, LocalDate dispatchDate, String status) {
        this.boatId = boatId;
        this.boatName = boatName;
        this.assignedMissionId = assignedMissionId;
        this.crewCount = crewCount;
        this.dispatchDate = dispatchDate;
        this.status = status;
    }

    public String getBoatId() { return boatId; }
    public void setBoatId(String boatId) { this.boatId = boatId; }

    public String getBoatName() { return boatName; }
    public void setBoatName(String boatName) { this.boatName = boatName; }

    public String getAssignedMissionId() { return assignedMissionId; }
    public void setAssignedMissionId(String assignedMissionId) { this.assignedMissionId = assignedMissionId; }

    public int getCrewCount() { return crewCount; }
    public void setCrewCount(int crewCount) { this.crewCount = crewCount; }

    public LocalDate getDispatchDate() { return dispatchDate; }
    public void setDispatchDate(LocalDate dispatchDate) { this.dispatchDate = dispatchDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}